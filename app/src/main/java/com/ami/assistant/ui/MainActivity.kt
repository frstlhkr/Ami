package com.ami.assistant.ui

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.core.content.ContextCompat
import androidx.core.content.pm.ShortcutInfoCompat
import androidx.core.content.pm.ShortcutManagerCompat
import androidx.core.graphics.drawable.IconCompat
import com.ami.assistant.AmiApp
import com.ami.assistant.system.NotificationHelper
import com.ami.assistant.ui.components.UiLang
import com.ami.assistant.ui.screens.AmiAppRoot
import com.ami.assistant.ui.theme.AmiTheme
import com.ami.assistant.voice.WakeWordService

class MainActivity : ComponentActivity() {

    private val vm: MainViewModel by viewModels()
    private var recognizer: SpeechRecognizer? = null
    private var pendingRoute by mutableStateOf<String?>(null)
    private var greetingShown = false

    private val voiceDialogLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        vm.setListening(false)
        val texts = result.data?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
        val text = texts?.firstOrNull()
        if (!text.isNullOrBlank()) vm.handleUserText(text)
        else if (result.resultCode != RESULT_CANCELED) {
            Toast.makeText(this, "Je n'ai pas compris. Réessayez ou tapez votre demande.", Toast.LENGTH_SHORT).show()
        }
    }

    private val micPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            if (vm.settings.wakeEnabled) WakeWordService.start(this)
            maybeAutoListen()
        } else {
            Toast.makeText(this, "Microphone refusé : la voix ne fonctionnera pas. Vous pouvez taper vos demandes.", Toast.LENGTH_LONG).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        NotificationHelper.ensureChannels(this)
        registerShortcuts()
        NotificationHelper.cancelStatus(this)
        pendingRoute = intent.getStringExtra("route")
        handleIntent(intent, first = true)

        setContent {
            val themeMode by vm.themeState.collectAsState()
            val dynamic by vm.dynamicState.collectAsState()
            val language by vm.languageState.collectAsState()
            UiLang.code = language
            val direction = if (language == "ar") LayoutDirection.Rtl else LayoutDirection.Ltr
            CompositionLocalProvider(LocalLayoutDirection provides direction) {
                AmiTheme(themeMode = themeMode, dynamicColor = dynamic) {
                    AmiAppRoot(
                        vm = vm,
                        initialRoute = pendingRoute,
                        onMicClick = { startVoiceInput() },
                        onRequestMic = { requestMicIfNeeded() }
                    )
                }
            }
        }
        // Hands-free listening: (re)start while we are in the foreground.
        // This is the reliable path — Android may refuse a background mic-FGS
        // start, but starting it from the visible app always works (if permitted).
        if (vm.settings.wakeEnabled && WakeWordService.hasMicPermission(this)) {
            WakeWordService.start(this)
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        pendingRoute = intent.getStringExtra("route")
        handleIntent(intent, first = false)
    }

    private fun handleIntent(intent: Intent, first: Boolean) {
        val commandText = intent.getStringExtra(EXTRA_COMMAND_TEXT)
        val autoListen = intent.getBooleanExtra(EXTRA_AUTO_LISTEN, false) ||
            intent.action == "com.ami.assistant.action.TALK" ||
            intent.action == Intent.ACTION_VOICE_COMMAND ||
            intent.action == Intent.ACTION_ASSIST
        val resume = intent.getBooleanExtra("resume_listening", false)

        if (!commandText.isNullOrBlank()) {
            // « Salut Ami, rappelle-moi… » — remainder of the wake sentence.
            pendingRoute = "home"
            vm.handleUserText(commandText)
            intent.removeExtra(EXTRA_COMMAND_TEXT)
            return
        }
        if (resume && vm.settings.wakeEnabled) {
            if (WakeWordService.hasMicPermission(this)) WakeWordService.start(this)
        }
        val memo = intent.action == "com.ami.assistant.action.MEMO" || intent.getBooleanExtra("memo", false)
        if (memo) {
            pendingRoute = "home"
            Handler(Looper.getMainLooper()).postDelayed({
                if (WakeWordService.hasMicPermission(this)) vm.startMemo()
                else micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            }, 500)
        }
        if (autoListen) {
            pendingRoute = "home"
            // Slight delay so the activity/window is ready and any wake
            // recogniser has released the microphone.
            Handler(Looper.getMainLooper()).postDelayed({ maybeAutoListen() }, 450)
        }
        @Suppress("UNUSED_EXPRESSION") first
    }

    private fun maybeAutoListen() {
        if (isDestroyed || isFinishing) return
        if (!WakeWordService.hasMicPermission(this)) {
            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            return
        }
        startVoiceInput()
    }

    private fun requestMicIfNeeded(): Boolean {
        return if (WakeWordService.hasMicPermission(this)) true else {
            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            false
        }
    }

    /** One-shot voice input: on-device/system recogniser, system dialog as fallback. */
    fun startVoiceInput() {
        if (!WakeWordService.hasMicPermission(this)) {
            micPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            return
        }
        vm.stopSpeaking()
        destroyRecognizer()
        val useOnDevice = android.os.Build.VERSION.SDK_INT >= 31 &&
            SpeechRecognizer.isOnDeviceRecognitionAvailable(this)
        val available = if (useOnDevice) true else SpeechRecognizer.isRecognitionAvailable(this)
        if (!available) {
            launchVoiceDialog()
            return
        }
        vm.setListening(true)
        recognizer = try {
            if (useOnDevice) SpeechRecognizer.createOnDeviceSpeechRecognizer(this)
            else SpeechRecognizer.createSpeechRecognizer(this)
        } catch (t: Throwable) {
            Log.w(TAG, "recognizer create failed: ${t.message}")
            vm.setListening(false)
            launchVoiceDialog()
            return
        }
        recognizer?.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {}
            override fun onBeginningOfSpeech() {}
            override fun onRmsChanged(rmsdB: Float) {}
            override fun onBufferReceived(buffer: ByteArray?) {}
            override fun onEndOfSpeech() {}
            override fun onPartialResults(partialResults: Bundle?) {
                val t = partialResults?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()
                if (!t.isNullOrBlank()) { /* could show live text; keep simple */ }
            }
            override fun onEvent(eventType: Int, params: Bundle?) {}
            override fun onError(error: Int) {
                vm.setListening(false)
                destroyRecognizer()
                if (error == SpeechRecognizer.ERROR_RECOGNIZER_BUSY ||
                    error == SpeechRecognizer.ERROR_NETWORK || error == SpeechRecognizer.ERROR_NETWORK_TIMEOUT ||
                    error == SpeechRecognizer.ERROR_SERVER
                ) launchVoiceDialog()
                else if (error != SpeechRecognizer.ERROR_NO_MATCH && error != SpeechRecognizer.ERROR_SPEECH_TIMEOUT) {
                    Toast.makeText(this@MainActivity, "Reconnaissance interrompue. Réessayez ou tapez votre demande.", Toast.LENGTH_SHORT).show()
                }
            }
            override fun onResults(results: Bundle?) {
                vm.setListening(false)
                destroyRecognizer()
                val text = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull()
                if (!text.isNullOrBlank()) vm.handleUserText(text)
            }
        })
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 3)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, when (vm.settings.language) { "en" -> "en-US"; "ar" -> "ar-SA"; else -> "fr-FR" })
            if (android.os.Build.VERSION.SDK_INT >= 31) putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true)
        }
        try {
            recognizer?.startListening(intent)
        } catch (t: Throwable) {
            vm.setListening(false)
            destroyRecognizer()
            launchVoiceDialog()
        }
    }

    private fun launchVoiceDialog() {
        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, when (vm.settings.language) { "en" -> "en-US"; "ar" -> "ar-SA"; else -> "fr-FR" })
            putExtra(RecognizerIntent.EXTRA_PROMPT, "Parlez à Ami…")
        }
        runCatching { voiceDialogLauncher.launch(intent) }
            .onFailure { Toast.makeText(this, "Aucune saisie vocale disponible. Tapez votre demande.", Toast.LENGTH_LONG).show() }
    }

    private fun destroyRecognizer() {
        runCatching { recognizer?.cancel() }
        runCatching { recognizer?.destroy() }
        recognizer = null
    }

    override fun onDestroy() {
        destroyRecognizer()
        super.onDestroy()
    }

    /** Dynamic shortcuts (1.x parity): « Parler à Ami » and « Mémo vocal ». */
    private fun registerShortcuts() {
        runCatching {
            val talkIntent = Intent(this, MainActivity::class.java).apply {
                action = "com.ami.assistant.action.TALK"
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            }
            val memoIntent = Intent(this, MainActivity::class.java).apply {
                action = "com.ami.assistant.action.MEMO"
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
                putExtra("memo", true)
            }
            val talk = ShortcutInfoCompat.Builder(this, "talk")
                .setShortLabel("Parler à Ami")
                .setLongLabel("Parler à Ami")
                .setIcon(IconCompat.createWithResource(this, com.ami.assistant.R.drawable.ic_stat_ami))
                .setIntent(talkIntent)
                .build()
            val memo = ShortcutInfoCompat.Builder(this, "memo")
                .setShortLabel("Mémo vocal")
                .setLongLabel("Enregistrer un mémo vocal")
                .setIcon(IconCompat.createWithResource(this, com.ami.assistant.R.drawable.ic_stat_ami))
                .setIntent(memoIntent)
                .build()
            ShortcutManagerCompat.setDynamicShortcuts(this, listOf(talk, memo))
        }
    }

    companion object {
        const val TAG = "AmiMain"
        const val EXTRA_AUTO_LISTEN = "auto_listen"
        const val EXTRA_COMMAND_TEXT = "command_text"
    }
}
