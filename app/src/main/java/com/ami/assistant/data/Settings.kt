package com.ami.assistant.data

import android.content.Context
import android.content.SharedPreferences

/** Lightweight settings store (SharedPreferences — simple, reliable, no mapping layer). */
class AmiSettings(context: Context) {
    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences("ami_settings", Context.MODE_PRIVATE)

    var wakeEnabled: Boolean
        get() = prefs.getBoolean(KEY_WAKE, false)
        set(v) = prefs.edit().putBoolean(KEY_WAKE, v).apply()

    var wakePhrase: String
        get() = prefs.getString(KEY_PHRASE, "salut ami") ?: "salut ami"
        set(v) = prefs.edit().putString(KEY_PHRASE, v.ifBlank { "salut ami" }).apply()

    var activationSound: Boolean
        get() = prefs.getBoolean(KEY_BEEP, true)
        set(v) = prefs.edit().putBoolean(KEY_BEEP, v).apply()

    /** "SPOKEN" | "CALL" | "NOTIFICATION" */
    var defaultDelivery: String
        get() = Delivery.normalize(prefs.getString(KEY_DELIVERY, Delivery.SPOKEN))
        set(v) = prefs.edit().putString(KEY_DELIVERY, Delivery.normalize(v)).apply()

    var snoozeMinutes: Int
        get() = prefs.getInt(KEY_SNOOZE, 10).coerceIn(1, 240)
        set(v) = prefs.edit().putInt(KEY_SNOOZE, v.coerceIn(1, 240)).apply()

    /** Assistant language for parsing/TTS: "fr" or "en". */
    var language: String
        get() = prefs.getString(KEY_LANG, "fr") ?: "fr"
        set(v) = prefs.edit().putString(KEY_LANG, if (v == "en") "en" else "fr").apply()

    var speechRate: Float
        get() = prefs.getFloat(KEY_RATE, 1.0f).coerceIn(0.5f, 2.0f)
        set(v) = prefs.edit().putFloat(KEY_RATE, v.coerceIn(0.5f, 2.0f)).apply()

    var respectSilent: Boolean
        get() = prefs.getBoolean(KEY_SILENT, true)
        set(v) = prefs.edit().putBoolean(KEY_SILENT, v).apply()

    /** 0 = system, 1 = light, 2 = dark */
    var themeMode: Int
        get() = prefs.getInt(KEY_THEME, 0)
        set(v) = prefs.edit().putInt(KEY_THEME, v).apply()

    var dynamicColor: Boolean
        get() = prefs.getBoolean(KEY_DYNAMIC, true)
        set(v) = prefs.edit().putBoolean(KEY_DYNAMIC, v).apply()

    fun clearAll() = prefs.edit().clear().apply()

    companion object {
        private const val KEY_WAKE = "background_listening"
        private const val KEY_PHRASE = "activation_phrase"
        private const val KEY_BEEP = "activation_sound"
        private const val KEY_DELIVERY = "default_delivery"
        private const val KEY_SNOOZE = "snooze_minutes"
        private const val KEY_LANG = "language"
        private const val KEY_RATE = "speech_rate"
        private const val KEY_SILENT = "respect_silent"
        private const val KEY_THEME = "theme"
        private const val KEY_DYNAMIC = "dynamic_color"
    }
}
