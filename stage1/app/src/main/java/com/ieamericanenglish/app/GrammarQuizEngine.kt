package com.ieamericanenglish.app

import kotlin.random.Random

internal data class GrammarQuizQuestion(
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

internal fun generateGrammarQuiz(
    lessonExamples: List<Pair<String, String>>,
    questionCount: Int = 10,
    random: Random = Random.Default
): List<GrammarQuizQuestion> {
    if (lessonExamples.isEmpty() || questionCount <= 0) return emptyList()

    val lessonPairs = lessonExamples
        .filter { it.first.isNotBlank() && it.second.isNotBlank() }
        .distinct()
        .shuffled(random)
        .take(questionCount)

    val allPairs = grammarExamplesByLesson.values.flatten()
        .filter { it.first.isNotBlank() && it.second.isNotBlank() }
        .distinct()

    return lessonPairs.map { pair ->
        val englishToPersian = random.nextBoolean()
        val prompt = if (englishToPersian) pair.first else pair.second
        val correct = if (englishToPersian) pair.second else pair.first
        val distractors = allPairs.asSequence()
            .filter { it != pair }
            .map { if (englishToPersian) it.second else it.first }
            .filter { it != correct && it != prompt }
            .distinct()
            .shuffled(random)
            .take(3)
            .toList()
        val options = (distractors + correct).shuffled(random)
        GrammarQuizQuestion(
            prompt = prompt,
            options = options,
            correctIndex = options.indexOf(correct),
            explanation = if (englishToPersian) "ترجمهٔ فارسی این مثال در بانک مثال‌های برنامه ثبت شده است."
                else "جملهٔ انگلیسی، مثال اصلی همین درس است."
        )
    }
}
