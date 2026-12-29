package com.ami.assistant.domain

/**
 * Wake-phrase matching — the fix for « Salut Ami » doing nothing.
 *
 * 1.x required an (almost) exact phrase match on Vosk output, which fails
 * as soon as the recogniser mishears one word (« salut » → « salue »,
 * « ami » → « amie »). This matcher is deliberately forgiving:
 *
 *  - normalised containment of the configured phrase;
 *  - fuzzy window match (each token within a small edit distance);
 *  - the bare brand word « ami » counts as a wake (hands-free first),
 *    with the remainder of the sentence kept as the command.
 */
object WakeMatcher {

    private val BRAND = listOf("ami", "amie")

    /** True when [heard] should wake the assistant for [phrase]. */
    fun matches(heard: String, phrase: String): Boolean =
        remainder(heard, phrase) != null

    /**
     * Returns the command spoken after the wake phrase ("" when the user
     * only said the wake phrase), or null when this is not a wake phrase.
     */
    fun remainder(heard: String, phrase: String): String? {
        val heardTokens = TextNormalizer.tokens(heard)
        if (heardTokens.isEmpty()) return null
        val phraseTokens = TextNormalizer.tokens(phrase)
            .ifEmpty { listOf("salut", "ami") }

        val heardNorm = heardTokens.joinToString(" ")
        val phraseNorm = phraseTokens.joinToString(" ")

        // 1) Exact normalised phrase anywhere in the sentence.
        val exactIdx = heardNorm.indexOf(phraseNorm)
        if (exactIdx >= 0) {
            val afterStart = exactIdx + phraseNorm.length
            return heardNorm.substring(afterStart).trim()
        }

        // 2) Fuzzy window: same number of tokens, each one close.
        if (phraseTokens.size <= heardTokens.size) {
            for (start in 0..heardTokens.size - phraseTokens.size) {
                var ok = true
                for (i in phraseTokens.indices) {
                    if (!TextNormalizer.tokenClose(heardTokens[start + i], phraseTokens[i])) {
                        ok = false; break
                    }
                }
                if (ok) {
                    return heardTokens.drop(start + phraseTokens.size).joinToString(" ")
                }
            }
        }

        // 3) Bare brand word (« ami », « amie ») — remainder is the command.
        val brandIdx = heardTokens.indexOfFirst { it in BRAND || TextNormalizer.tokenClose(it, "ami") && it.length <= 5 }
        if (brandIdx >= 0) {
            return heardTokens.drop(brandIdx + 1).joinToString(" ")
        }
        return null
    }
}
