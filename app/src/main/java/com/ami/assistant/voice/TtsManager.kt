package com.ami.assistant.voice

import android.content.Context
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.util.Log
import java.util.Locale

/** Minimal TTS wrapper: init once, speak, stop, release. */
class TtsManager(context: Context) {

    private var tts: TextToSpeech? = null
    private var ready = false
    @Volatile var pendingText: String? = null
    @Volatile var pendingLang: String = "fr"
    @Volatile var pendingRate: Float = 1.0f
    /** Invoked on the TTS thread when the engine finishes (or fails) speaking. */
    @Volatile var onDone: (() -> Unit)? = null

    private val progressListener = object : android.speech.tts.UtteranceProgressListener() {
        override fun onStart(utteranceId: String?) = Unit
        override fun onDone(utteranceId: String?) { onDone?.invoke() }
        @Deprecated("Deprecated in Java")
        override fun onError(utteranceId: String?) { onDone?.invoke() }
    }

    private val listener = TextToSpeech.OnInitListener { status ->
        ready = status == TextToSpeech.SUCCESS
        if (ready) {
            val p = pendingText
            if (!p.isNullOrBlank()) {
                pendingText = null
                speakInternal(p, pendingLang, pendingRate)
            }
        } else {
            Log.w(TAG, "TTS init failed ($status)")
        }
    }

    init {
        tts = TextToSpeech(context.applicationContext, listener).also {
            runCatching { it.setOnUtteranceProgressListener(progressListener) }
        }
    }

    fun speak(text: String, lang: String, rate: Float = 1.0f, queueAdd: Boolean = false) {
        if (!ready) {
            pendingText = text; pendingLang = lang; pendingRate = rate
            return
        }
        speakInternal(text, lang, rate, queueAdd)
    }

    private fun speakInternal(text: String, lang: String, rate: Float, queueAdd: Boolean = false) {
        val engine = tts ?: return
        val locale = when (lang) { "en" -> Locale.US; "ar" -> Locale("ar"); else -> Locale.FRENCH }
        engine.setLanguage(locale)
        engine.setSpeechRate(rate.coerceIn(0.5f, 2.0f))
        engine.speak(text, if (queueAdd) TextToSpeech.QUEUE_ADD else TextToSpeech.QUEUE_FLUSH, Bundle(), "ami-tts")
    }

    fun stop() {
        runCatching { tts?.stop() }
    }

    fun release() {
        runCatching { tts?.stop(); tts?.shutdown() }
        tts = null
        ready = false
    }

    fun isReady(): Boolean = ready
    fun languageAvailable(lang: String): Boolean {
        val engine = tts ?: return false
        val locale = when (lang) { "en" -> Locale.US; "ar" -> Locale("ar"); else -> Locale.FRENCH }
        val r = engine.isLanguageAvailable(locale)
        return r >= TextToSpeech.LANG_AVAILABLE
    }

    companion object { const val TAG = "AmiTTS" }
}
