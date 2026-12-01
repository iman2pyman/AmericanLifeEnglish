package com.ieamericanenglish.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class GrammarQuizEngineTest {
    @Test
    fun createsQuestionsOnlyFromSelectedLessonExamples() {
        val examples = listOf(
            "She works every day." to "او هر روز کار می‌کند.",
            "They are ready." to "آن‌ها آماده‌اند.",
            "I bought a book." to "من یک کتاب خریدم.",
            "We live here." to "ما اینجا زندگی می‌کنیم."
        )
        val quiz = generateGrammarQuiz(examples, questionCount = 3, random = Random(7))
        assertEquals(3, quiz.size)
        quiz.forEach { question ->
            assertEquals(4, question.options.size)
            assertEquals(4, question.options.distinct().size)
            assertTrue(question.correctIndex in question.options.indices)
            assertTrue(question.options[question.correctIndex] in examples.flatMap { listOf(it.first, it.second) })
        }
    }

    @Test
    fun handlesSmallLessonsWithoutRepeatingQuestions() {
        val quiz = generateGrammarQuiz(
            listOf("I am ready." to "من آماده‌ام."),
            questionCount = 10,
            random = Random(3)
        )
        assertEquals(1, quiz.size)
        assertEquals(4, quiz.single().options.size)
    }

    @Test
    fun emptyExamplesReturnNoQuestions() {
        assertTrue(generateGrammarQuiz(emptyList()).isEmpty())
    }
}
