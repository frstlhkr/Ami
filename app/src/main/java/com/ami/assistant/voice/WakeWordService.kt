package com.ami.assistant.voice

import android.Manifest
import android.app.Notification
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.SystemClock
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.ami.assistant.AmiApp
import com.ami.assistant.R
import com.ami.assistant.domain.WakeMatcher
import com.ami.assistant.system.NotificationHelper
import com.ami.assistant.ui.MainActivity

/**
 * Hands-free wake service — rewritten to fix « Salut Ami » doing nothing.
 *
 * Fixes vs 1.x:
 *  1. NO model download required: uses the on-device Android recogniser
 *     when available (API 31+), so listening works out of the box.
 *  2. The recogniser is RESTARTED after every result/error/end-of-speech
 *     (1.x stopped after the first silence).
 *  3. Fuzzy phrase matching (see [WakeMatcher]) — one misheard word no
 *     longer kills the wake.
 *  4. The microphone is RELEASED (recogniser destroyed, service stopped)
 *     BEFORE the command recogniser starts in the activity — previously
 *     both fought over the mic and the command was lost.
 *  5. The remainder of the sentence (« … rappelle-moi à 8 h ») is passed
 *     to the activity and handled immediately.
 *  6. START_STICKY + boot restart (see BootReceiver) + a visible health
 *     notification, so a killed service is obvious instead of silent.
 */
class WakeWordService : Service(), RecognitionListener {

    private val handler = Handler(Looper.getMainLooper())
    private var recognizer: SpeechRecognizer? = null
    @Volatile private var running = false
    @Volatile private var triggered = false
    private var restartRunnable: Runnable? = null
    private var lastStartMs = 0L

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        NotificationHelper.ensureChannels(this)
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == ACTION_STOP) {
            stopSelf()
            return START_NOT_STICKY
        }
        startForegroundWithNotification()
        running = true
        triggered = false
        scheduleRestart(0)
        return START_STICKY
    }

    override fun onDestroy() {
        running = false
        restartRunnable?.let { handler.removeCallbacks(it) }
        recognizer?.destroy()
        recognizer = null
        super.onDestroy()
    }

    // ------------------------------------------------------------------ setup

    private fun startForegroundWithNotification() {
        val openIntent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra("route", "home")
        }
        val openPi = PendingIntent.getActivity(
            this, NotificationHelper.ID_WAKE_SERVICE, openIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        val settings = runCatching { AmiApp.of(application as AmiApp).settings }.getOrNull()
        val phrase = settings?.wakePhrase ?: "salut ami"
        val notif: Notification = NotificationCompat.Builder(this, NotificationHelper.CHANNEL_LISTENING)
            .setSmallIcon(R.drawable.ic_stat_ami)
            .setContentTitle("Ami écoute")
            .setContentText("Dites « $phrase » pour commencer")
            .setContentIntent(openPi)
            .setOngoing(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .addAction(
                0, "Arrêter l'écoute",
                PendingIntent.getService(
                    this, 77,
                    Intent(this, WakeWordService::class.java).setAction(ACTION_STOP),
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
            )
            .build()
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                startForeground(
                    NotificationHelper.ID_WAKE_SERVICE, notif,
                    android.content.pm.ServiceInfo.FOREGROUND_SERVICE_TYPE_MICROPHONE
                )
            } else {
                startForeground(NotificationHelper.ID_WAKE_SERVICE, notif)
            }
        } catch (t: Throwable) {
            Log.w(TAG, "startForeground(microphone) refused: ${t.message}")
            runCatching { startForeground(NotificationHelper.ID_WAKE_SERVICE, notif) }
        }
    }

    private fun createRecognizer(): SpeechRecognizer? {
        return try {
            if (Build.VERSION.SDK_INT >= 31 && SpeechRecognizer.isOnDeviceRecognitionAvailable(this)) {
                SpeechRecognizer.createOnDeviceSpeechRecognizer(this)
            } else if (SpeechRecognizer.isRecognitionAvailable(this)) {
                SpeechRecognizer.createSpeechRecognizer(this)
            } else null
        } catch (t: Throwable) {
            Log.w(TAG, "recognizer unavailable: ${t.message}"); null
        }
    }

    private fun scheduleRestart(delayMs: Long) {
        if (!running || triggered) return
        restartRunnable?.let { handler.removeCallbacks(it) }
        val r = Runnable { startListeningOnce() }
        restartRunnable = r
        handler.postDelayed(r, delayMs)
    }

    private fun startListeningOnce() {
        if (!running || triggered) return
        // Throttle: never restart more than ~every 800ms (avoids error spin).
        val now = SystemClock.elapsedRealtime()
        val wait = 800L - (now - lastStartMs)
        if (wait > 0 && lastStartMs != 0L) {
            scheduleRestart(wait)
            return
        }
        lastStartMs = now
        try {
            if (recognizer == null) {
                recognizer = createRecognizer()?.also { it.setRecognitionListener(this) }
            }
            val rec = recognizer
            if (rec == null) {
                // No recogniser on this device: keep the service alive (so the
                // notification/tile still work) and retry later.
                Log.w(TAG, "No speech recogniser available; retrying in 5s")
                scheduleRestart(5000)
                return
            }
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
                val lang = runCatching { AmiApp.of(application as AmiApp).settings.language }.getOrNull() ?: "fr"
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, when (lang) { "en" -> "en-US"; "ar" -> "ar-SA"; else -> "fr-FR" })
                if (Build.VERSION.SDK_INT >= 31) {
                    putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true)
                }
            }
            rec.startListening(intent)
        } catch (t: Throwable) {
            Log.w(TAG, "startListening failed: ${t.message}")
            scheduleRestart(1500)
        }
    }

    private fun destroyRecognizer() {
        try { recognizer?.cancel() } catch (_: Throwable) {}
        try { recognizer?.destroy() } catch (_: Throwable) {}
        recognizer = null
    }

    // ------------------------------------------------------------------ wake!

    private fun onWakeHeard(remainder: String) {
        if (triggered) return
        triggered = true
        running = false
        restartRunnable?.let { handler.removeCallbacks(it) }

        // 1) Beep + short vibration (if enabled)
        val settings = runCatching { AmiApp.of(application as AmiApp).settings }.getOrNull()
        if (settings?.activationSound != false) {
            runCatching {
                ToneGenerator(AudioManager.STREAM_MUSIC, 80).startTone(ToneGenerator.TONE_PROP_BEEP, 180)
            }
            runCatching {
                val vibrator: Vibrator? = if (Build.VERSION.SDK_INT >= 31) {
                    (getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager)?.defaultVibrator
                } else {
                    @Suppress("DEPRECATION") getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
                }
                vibrator?.vibrate(VibrationEffect.createOneShot(60, VibrationEffect.DEFAULT_AMPLITUDE))
            }
        }

        // 2) RELEASE the microphone before the activity listens for the command.
        destroyRecognizer()

        // 3) Open the app (auto-listen, with the rest of the sentence if any).
        val intent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            putExtra(MainActivity.EXTRA_AUTO_LISTEN, true)
            if (remainder.isNotBlank()) putExtra(MainActivity.EXTRA_COMMAND_TEXT, remainder)
            putExtra("route", "home")
        }
        runCatching { startActivity(intent) }

        // 4) Stop the service; it can be restarted from the app/boot.
        try { stopForeground(STOP_FOREGROUND_REMOVE) } catch (_: Throwable) {}
        stopSelf()
    }

    // ------------------------------------------------------------------ RecognitionListener

    override fun onReadyForSpeech(params: Bundle?) {}
    override fun onBeginningOfSpeech() {}
    override fun onRmsChanged(rmsdB: Float) {}
    override fun onBufferReceived(buffer: ByteArray?) {}
    override fun onEndOfSpeech() {
        if (running && !triggered) scheduleRestart(300)
    }
    override fun onError(error: Int) {
        // ERROR_RECOGNIZER_BUSY / NETWORK / NO_MATCH … : always restart the loop.
        if (running && !triggered) scheduleRestart(if (error == SpeechRecognizer.ERROR_RECOGNIZER_BUSY) 1200 else 600)
    }
    override fun onResults(results: Bundle?) {
        val texts = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION).orEmpty()
        if (check(texts)) return
        if (running && !triggered) scheduleRestart(300)
    }
    override fun onPartialResults(partialResults: Bundle?) {
        val texts = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION).orEmpty()
        check(texts) // partial wake: react as soon as the phrase is clear
    }
    override fun onEvent(eventType: Int, params: Bundle?) {}

    private fun check(texts: List<String>): Boolean {
        if (texts.isEmpty() || triggered) return false
        val phrase = runCatching { AmiApp.of(application as AmiApp).settings.wakePhrase }.getOrNull() ?: "salut ami"
        for (text in texts) {
            val remainder = WakeMatcher.remainder(text, phrase)
            if (remainder != null) {
                onWakeHeard(remainder)
                return true
            }
        }
        return false
    }

    companion object {
        const val TAG = "AmiWake"
        const val ACTION_STOP = "com.ami.assistant.action.STOP_WAKE"

        /** True when the mic permission is granted (prerequisite for the FGS). */
        fun hasMicPermission(context: Context): Boolean =
            ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
                PackageManager.PERMISSION_GRANTED

        fun isOnDeviceRecognitionAvailable(context: Context): Boolean =
            Build.VERSION.SDK_INT >= 31 && SpeechRecognizer.isOnDeviceRecognitionAvailable(context)

        /** Starts the service; false when Android refuses a background mic FGS. */
        fun start(context: Context): Boolean {
            if (!hasMicPermission(context)) return false
            return try {
                val intent = Intent(context, WakeWordService::class.java)
                if (Build.VERSION.SDK_INT >= 26) context.startForegroundService(intent) else context.startService(intent)
                true
            } catch (t: Throwable) {
                Log.w(TAG, "WakeWordService start refused: ${t.message}")
                false
            }
        }

        fun stop(context: Context) {
            runCatching { context.stopService(Intent(context, WakeWordService::class.java)) }
        }
    }
}
