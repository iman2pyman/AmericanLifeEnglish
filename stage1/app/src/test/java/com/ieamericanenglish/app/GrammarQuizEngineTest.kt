package com.ieamericanenglish.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class GrammarQuizEngineTest {
    @Test
    fun createsEnglishOnlyFillInTheBlankQuestionsFromLessonExamples() {
        val examples = listOf(
            "She is a teacher.",
            "They are ready.",
            "I am at home.",
            "He was tired."
        )
        val quiz = generateGrammarQuiz(examples, questionCount = 4, random = Random(7))
        assertEquals(4, quiz.size)
        quiz.forEach { question ->
            assertTrue(question.prompt.contains("____"))
            assertEquals(4, question.options.size)
            assertEquals(4, question.options.distinct().size)
            assertTrue(question.correctIndex in question.options.indices)
            assertFalse(containsPersian(question.prompt))
            question.options.forEach { assertFalse(containsPersian(it)) }
            assertFalse(containsPersian(question.explanation))
        }
    }

    @Test
    fun ignoresPersianAndNonGrammarExampleRows() {
        val quiz = generateGrammarQuiz(
            listOf("او is ready.", "She likes coffee.", "They are here."),
            random = Random(3)
        )
        assertEquals(1, quiz.size)
        assertTrue(quiz.single().prompt.startsWith("They"))
    }

    @Test
    fun emptyExamplesReturnNoQuestions() {
        assertTrue(generateGrammarQuiz(emptyList()).isEmpty())
    }

    private fun containsPersian(value: String): Boolean =
        value.any { it in '\u0600'..'\u06FF' || it in '\u0750'..'\u077F' || it in '\u08A0'..'\u08FF' }
}
