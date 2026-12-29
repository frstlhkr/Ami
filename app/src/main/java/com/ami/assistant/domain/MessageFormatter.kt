package com.ami.assistant.domain

import kotlin.random.Random

/** Builds the spoken/notification text for a delivery. */
object MessageFormatter {

    private val frFriendly = listOf(
        "C'est l'heure de %s.",
        "Petit rappel : %s.",
        "N'oubliez pas : %s.",
        "Il est temps de %s."
    )
    private val enFriendly = listOf(
        "It's time to %s.",
        "Friendly reminder: %s.",
        "Don't forget to %s.",
        "Time to %s."
    )
    private val arFriendly = listOf(
        "حان الوقت ل%s.",
        "تذكير صغير: %s.",
        "لا تنسَ: %s."
    )

    fun format(task: String, language: String, style: String = "FRIENDLY", custom: String = ""): String {
        val clean = task.trim().trimEnd('.')
        if (style == "CUSTOM" && custom.contains("{task}")) {
            return custom.replace("{task}", clean)
        }
        if (style == "SHORT") {
            return when (language) {
                "en" -> "Reminder: $clean"
                "ar" -> "تذكير: $clean"
                else -> "Rappel : $clean"
            }
        }
        val templates = when (language) {
            "en" -> enFriendly
            "ar" -> arFriendly
            else -> frFriendly
        }
        val template = templates[Random.nextInt(templates.size)]
        val filled = if (verbLike(clean)) clean else clean
        return withElision(template.format(filled), language)
    }

    private fun verbLike(task: String): Boolean {
        val first = task.split(' ').firstOrNull()?.lowercase() ?: return false
        val verbs = setOf(
            "appeler", "aller", "acheter", "manger", "boire", "partir", "finir", "commencer",
            "call", "go", "buy", "eat", "drink", "leave", "finish", "start", "take", "make"
        )
        return first in verbs
    }

    private fun withElision(text: String, language: String): String {
        if (language == "en") return text
        // « C'est l'heure de appeler » → « C'est l'heure d'appeler »
        return text.replace(Regex(" de ([aeiouhàâéèêëîïôûùAEIOUHÀÂÉÈÊËÎÏÔÛÙ])"), " d'$1")
            .replace(Regex("De ([aeiouhàâéèêëîïôûù])"), "D'$1")
    }
}
