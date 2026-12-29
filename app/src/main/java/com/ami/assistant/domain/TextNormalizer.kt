package com.ami.assistant.domain

import java.text.Normalizer
import java.util.Locale

object TextNormalizer {

    private val arabicIndicDigits = mapOf(
        '٠' to '0', '١' to '1', '٢' to '2', '٣' to '3', '٤' to '4',
        '٥' to '5', '٦' to '6', '٧' to '7', '٨' to '8', '٩' to '9',
        '۰' to '0', '۱' to '1', '۲' to '2', '۳' to '3', '۴' to '4',
        '۵' to '5', '۶' to '6', '۷' to '7', '۸' to '8', '۹' to '9'
    )

    /** Lowercase, strip accents & punctuation, collapse spaces. Pure Kotlin/JVM. */
    fun normalize(raw: String): String {
        // Arabic-Indic digits → ASCII so times/numbers parse uniformly.
        val digitsMapped = raw.map { arabicIndicDigits[it] ?: it }.joinToString("")
        // Arabic letter normalisation for matching (أإآ→ا, ة→ه, ى→ي, ؤ→و, ئ→ي).
        val arabicNorm = digitsMapped
            .replace(Regex("[أإآ]"), "ا").replace('ة', 'ه').replace('ى', 'ي')
            .replace('ؤ', 'و').replace('ئ', 'ي')
        val lower = arabicNorm.lowercase(Locale.ROOT)
        val noAccents = Normalizer.normalize(lower, Normalizer.Form.NFD)
            .replace(Regex("\\p{Mn}+"), "")
        val cleaned = noAccents.replace(Regex("[^\\p{L}\\p{N}\\s]"), " ")
        return cleaned.trim().replace(Regex("\\s+"), " ")
    }

    fun tokens(raw: String): List<String> =
        normalize(raw).split(' ').filter { it.isNotEmpty() }

    /** Classic Levenshtein distance (small strings only). */
    fun levenshtein(a: String, b: String): Int {
        if (a == b) return 0
        if (a.isEmpty()) return b.length
        if (b.isEmpty()) return a.length
        var prev = IntArray(b.length + 1) { it }
        var curr = IntArray(b.length + 1)
        for (i in 1..a.length) {
            curr[0] = i
            for (j in 1..b.length) {
                val cost = if (a[i - 1] == b[j - 1]) 0 else 1
                curr[j] = minOf(curr[j - 1] + 1, prev[j] + 1, prev[j - 1] + cost)
            }
            val tmp = prev; prev = curr; curr = tmp
        }
        return prev[b.length]
    }

    /** Token similarity: true when the edit distance is small relative to length. */
    fun tokenClose(a: String, b: String): Boolean {
        if (a == b) return true
        val maxLen = maxOf(a.length, b.length)
        if (maxLen <= 3) return levenshtein(a, b) <= 1
        return levenshtein(a, b) <= 2
    }
}
