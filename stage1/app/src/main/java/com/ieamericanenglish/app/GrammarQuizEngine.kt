package com.ieamericanenglish.app

import kotlin.random.Random

internal data class GrammarQuizQuestion(
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

private data class GrammarTarget(
    val words: List<String>,
    val explanation: String
)

private val grammarTargets = listOf(
    GrammarTarget(listOf("am", "is", "are", "was", "were"), "Choose the form of 'be' that agrees with the subject and tense."),
    GrammarTarget(listOf("do", "does", "did", "don't", "doesn't", "didn't"), "Use the auxiliary that matches the subject and tense."),
    GrammarTarget(listOf("a", "an", "the", "some"), "Choose the determiner that fits the noun and context."),
    GrammarTarget(listOf("have", "has", "had", "having"), "Choose the correct form of 'have' for this sentence.")
)

/**
 * Builds English-only, example-based grammar questions.
 * Each correct answer is a word taken from an example in the selected lesson.
 * Distractors come from the same grammatical word group.
 */
internal fun generateGrammarQuiz(
    lessonExamples: List<String>,
    questionCount: Int = 10,
    random: Random = Random.Default
): List<GrammarQuizQuestion> {
    if (lessonExamples.isEmpty() || questionCount <= 0) return emptyList()

    val candidates = lessonExamples
        .filter { it.isNotBlank() && containsEnglishLettersOnly(it) }
        .distinct()
        .flatMap { sentence ->
            grammarTargets.flatMap { target ->
                target.words.mapNotNull { word ->
                    val regex = Regex("\\b${Regex.escape(word)}\\b", RegexOption.IGNORE_CASE)
                    val match = regex.find(sentence) ?: return@mapNotNull null
                    val prompt = sentence.replaceRange(match.range, "____")
                    Triple(prompt, word, target)
                }
            }
        }
        .distinctBy { Triple(it.first.lowercase(), it.second.lowercase(), it.third.words) }
        .shuffled(random)

    return candidates.take(questionCount).map { (prompt, correct, target) ->
        val options = (target.words.filterNot { it.equals(correct, ignoreCase = true) }.shuffled(random).take(3) + correct)
            .distinct()
            .shuffled(random)
        GrammarQuizQuestion(
            prompt = prompt,
            options = options,
            correctIndex = options.indexOfFirst { it.equals(correct, ignoreCase = true) },
            explanation = target.explanation
        )
    }.filter { it.options.size == 4 && it.correctIndex >= 0 }
}

private fun containsEnglishLettersOnly(text: String): Boolean =
    text.none { it in '\u0600'..'\u06FF' || it in '\u0750'..'\u077F' || it in '\u08A0'..'\u08FF' }
