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

    /** Assistant language for parsing/TTS: "fr", "en" or "ar". */
    var language: String
        get() = prefs.getString(KEY_LANG, null) ?: defaultLanguage()
        set(v) = prefs.edit().putString(KEY_LANG, when (v) { "en" -> "en"; "ar" -> "ar"; else -> "fr" }).apply()

    /** Message template style: "FRIENDLY" | "SHORT" | "CUSTOM". */
    var templateStyle: String
        get() = prefs.getString(KEY_STYLE, "FRIENDLY") ?: "FRIENDLY"
        set(v) = prefs.edit().putString(KEY_STYLE, when (v) { "SHORT" -> "SHORT"; "CUSTOM" -> "CUSTOM"; else -> "FRIENDLY" }).apply()

    var customTemplate: String
        get() = prefs.getString(KEY_CUSTOM, "") ?: ""
        set(v) = prefs.edit().putString(KEY_CUSTOM, v).apply()

    /** How many times a spoken reminder is repeated (1..3). */
    var spokenRepeat: Int
        get() = prefs.getInt(KEY_REPEAT, 1).coerceIn(1, 3)
        set(v) = prefs.edit().putInt(KEY_REPEAT, v.coerceIn(1, 3)).apply()

    var alwaysConfirm: Boolean
        get() = prefs.getBoolean(KEY_CONFIRM, false)
        set(v) = prefs.edit().putBoolean(KEY_CONFIRM, v).apply()

    var useDefaultPeriodTimes: Boolean
        get() = prefs.getBoolean(KEY_PERIODS, true)
        set(v) = prefs.edit().putBoolean(KEY_PERIODS, v).apply()

    var morningTime: String
        get() = prefs.getString(KEY_MORNING, "08:00") ?: "08:00"
        set(v) = prefs.edit().putString(KEY_MORNING, v).apply()
    var afternoonTime: String
        get() = prefs.getString(KEY_AFTERNOON, "14:00") ?: "14:00"
        set(v) = prefs.edit().putString(KEY_AFTERNOON, v).apply()
    var eveningTime: String
        get() = prefs.getString(KEY_EVENING, "20:00") ?: "20:00"
        set(v) = prefs.edit().putString(KEY_EVENING, v).apply()
    var nightTime: String
        get() = prefs.getString(KEY_NIGHT, "22:00") ?: "22:00"
        set(v) = prefs.edit().putString(KEY_NIGHT, v).apply()

    var followTz: Boolean
        get() = prefs.getBoolean(KEY_FOLLOW_TZ, true)
        set(v) = prefs.edit().putBoolean(KEY_FOLLOW_TZ, v).apply()

    var notificationSound: Boolean
        get() = prefs.getBoolean(KEY_NOTIF_SOUND, true)
        set(v) = prefs.edit().putBoolean(KEY_NOTIF_SOUND, v).apply()

    var onboardingDone: Boolean
        get() = prefs.getBoolean(KEY_ONBOARDING, false)
        set(v) = prefs.edit().putBoolean(KEY_ONBOARDING, v).apply()

    var memoIntro: Boolean
        get() = prefs.getBoolean(KEY_MEMO_INTRO, true)
        set(v) = prefs.edit().putBoolean(KEY_MEMO_INTRO, v).apply()

    var memoAutoStop: Boolean
        get() = prefs.getBoolean(KEY_MEMO_AUTO, true)
        set(v) = prefs.edit().putBoolean(KEY_MEMO_AUTO, v).apply()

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
        get() = prefs.getBoolean(KEY_DYNAMIC, false)
        set(v) = prefs.edit().putBoolean(KEY_DYNAMIC, v).apply()

    fun clearAll() = prefs.edit().clear().apply()

    /** First-launch language follows the device when it is one Ami speaks. */
    private fun defaultLanguage(): String {
        val code = java.util.Locale.getDefault().language
        return if (code == "en" || code == "ar") code else "fr"
    }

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
        private const val KEY_STYLE = "template_style"
        private const val KEY_CUSTOM = "custom_template"
        private const val KEY_REPEAT = "spoken_repeat"
        private const val KEY_CONFIRM = "always_confirm"
        private const val KEY_PERIODS = "use_default_period_times"
        private const val KEY_MORNING = "morning_time"
        private const val KEY_AFTERNOON = "afternoon_time"
        private const val KEY_EVENING = "evening_time"
        private const val KEY_NIGHT = "night_time"
        private const val KEY_FOLLOW_TZ = "follow_tz"
        private const val KEY_NOTIF_SOUND = "notification_sound"
        private const val KEY_ONBOARDING = "onboarding_done"
        private const val KEY_MEMO_INTRO = "memo_intro"
        private const val KEY_MEMO_AUTO = "memo_auto_stop"
    }
}
