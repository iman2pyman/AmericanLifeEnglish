package com.ieamericanenglish.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.random.Random

class GrammarQuizEngineTest {
    @Test
    fun createsEnglishOnlyQuestionsForTheLessonGrammarTarget() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "فعل be در زمان حال و شکل کوتاه",
            lessonExamples = listOf("She is a teacher.", "They are ready.", "I am at home."),
            questionCount = 10,
            random = Random(7)
        )

        assertEquals(3, quiz.size)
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
    fun selectsPresentSimpleAuxiliariesOnlyForTheRelevantLesson() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "منفی و سؤال در حال ساده",
            lessonExamples = listOf("Does she work here?", "They don't live nearby."),
            random = Random(3)
        )
        assertEquals(2, quiz.size)
        assertTrue(quiz.all { it.options.size == 4 })
    }

    @Test
    fun createsQuestionWordItemsFromWhLessonExamples() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "سؤال‌های Wh-",
            lessonExamples = listOf("Where do you live?", "Why did she leave?", "Who called you?"),
            random = Random(17)
        )
        assertEquals(3, quiz.size)
        assertTrue(quiz.all { it.options.size == 4 && it.correctIndex in it.options.indices })
    }

    @Test
    fun supportsPassiveVoiceQuestionsFromPassiveExamples() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "مجهول: حال و گذشته",
            lessonExamples = listOf("The room is cleaned every day.", "The bridge was built in 1990."),
            random = Random(11)
        )
        assertEquals(2, quiz.size)
        assertTrue(quiz.all { it.prompt.contains("____") })
    }

    @Test
    fun doesNotGenerateUnrelatedQuestionsForUnsupportedLessonTopics() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "ترتیب کلمات در جمله انگلیسی",
            lessonExamples = listOf("She likes reading, writing, and hiking."),
            random = Random(5)
        )
        assertTrue(quiz.isEmpty())
    }

    @Test
    fun ignoresPersianAndNonMatchingExamples() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "فعل be در زمان حال و شکل کوتاه",
            lessonExamples = listOf("او is ready.", "She likes coffee.", "They are here."),
            random = Random(13)
        )
        assertEquals(1, quiz.size)
        assertTrue(quiz.single().prompt.startsWith("They"))
    }

    @Test
    fun emptyExamplesAndNonPositiveQuestionCountsReturnNoQuestions() {
        assertTrue(generateGrammarQuiz("فعل be", emptyList()).isEmpty())
        assertTrue(generateGrammarQuiz("فعل be", listOf("She is ready."), 0).isEmpty())
    }

    @Test
    fun createsDemonstrativeQuestionsFromLessonExamples() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "this, that, these, those",
            lessonExamples = listOf("This book is mine.", "Those shoes are new."),
            random = Random(23)
        )
        assertEquals(2, quiz.size)
        assertTrue(quiz.all { it.options.size == 4 && it.correctIndex in it.options.indices })
    }

    @Test
    fun createsObligationQuestionsFromMustHaveToLessonExamples() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "must, have to و should",
            lessonExamples = listOf("You must wear a seat belt.", "You don't have to come early.", "You shouldn't skip meals."),
            random = Random(29)
        )
        assertEquals("Generated prompts: ${quiz.map { it.prompt }}", 3, quiz.size)
        assertTrue(quiz.all { it.options.size == 4 && it.correctIndex in it.options.indices })
    }

    @Test
    fun createsReportedSpeechQuestionsFromItsOwnExamples() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "گفتار غیرمستقیم: جمله خبری",
            lessonExamples = listOf("She said (that) she was tired.", "He told me he needed help."),
            random = Random(31)
        )
        assertEquals(3, quiz.size)
        assertTrue(quiz.all { it.options.size == 4 && it.correctIndex in it.options.indices })
    }

    @Test
    fun createsCausativeQuestionsFromHaveGetExamples() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "ساختار have/get something done",
            lessonExamples = listOf("I had my car repaired.", "She's getting her hair cut."),
            random = Random(37)
        )
        assertEquals(2, quiz.size)
        assertTrue(quiz.all { it.options.size == 4 && it.correctIndex in it.options.indices })
    }

    @Test
    fun createsExclamativeQuestionsFromItsOwnExamples() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "جملات تعجبی و تأکید",
            lessonExamples = listOf("I do appreciate your help.", "What a great idea!"),
            random = Random(41)
        )
        assertEquals(2, quiz.size)
        assertTrue(quiz.all { it.options.size == 4 && it.correctIndex in it.options.indices })
    }

    private fun containsPersian(value: String): Boolean =
        value.any { it in '\u0600'..'\u06FF' || it in '\u0750'..'\u077F' || it in '\u08A0'..'\u08FF' }
}
