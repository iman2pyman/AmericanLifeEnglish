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
    fun generatesWordOrderQuestionsFromEnglishLessonExamples() {
        val examples = listOf(
            "I work in a hospital.",
            "She is very kind.",
            "We usually eat at home."
        )
        val quiz = generateGrammarQuiz(
            lessonTitle = "ترتیب کلمات در جمله انگلیسی",
            lessonExamples = examples,
            random = Random(5)
        )
        assertEquals(3, quiz.size)
        quiz.forEach { question ->
            assertEquals(4, question.options.size)
            assertTrue(question.correctIndex in question.options.indices)
            assertTrue(question.options.contains(examples.firstOrNull { it == question.options[question.correctIndex] } ?: question.options[question.correctIndex]))
            assertFalse(containsPersian(question.prompt))
            assertTrue(question.options.none(::containsPersian))
            assertFalse(containsPersian(question.explanation))
        }
        assertEquals(examples.toSet(), quiz.map { it.options[it.correctIndex] }.toSet())
    }

    @Test
    fun generatesMeaningBasedMustHaveToShouldQuestionsInEnglishOnly() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "must, have to و should",
            lessonExamples = listOf(
                "You must wear a seat belt.",
                "You don't have to come early.",
                "You shouldn't skip meals."
            ),
            random = Random(67)
        )
        assertEquals(3, quiz.size)
        assertEquals(setOf("must", "don't have to", "shouldn't"), quiz.map { it.options[it.correctIndex] }.toSet())
        quiz.forEach {
            assertEquals(4, it.options.size)
            assertFalse(containsPersian(it.prompt))
            assertTrue(it.options.none(::containsPersian))
            assertFalse(containsPersian(it.explanation))
        }
    }

    @Test
    fun generatesCausativeHaveGetQuestionsFromTheLessonExamples() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "ساختار have/get something done",
            lessonExamples = listOf("I had my car repaired.", "She's getting her hair cut."),
            random = Random(71)
        )
        assertEquals(2, quiz.size)
        assertEquals(
            setOf("had my car repaired", "getting her hair cut"),
            quiz.map { it.options[it.correctIndex].lowercase() }.toSet()
        )
        quiz.forEach {
            assertEquals(4, it.options.size)
            assertFalse(containsPersian(it.prompt))
            assertTrue(it.options.none(::containsPersian))
            assertFalse(containsPersian(it.explanation))
        }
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
    fun createsExclamativeQuestionsFromItsOwnExamples() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "جملات تعجبی و تأکید",
            lessonExamples = listOf("I do appreciate your help.", "What a great idea!"),
            random = Random(41)
        )
        assertEquals(2, quiz.size)
        assertTrue(quiz.all { it.options.size == 4 && it.correctIndex in it.options.indices })
    }

    @Test
    fun doesNotSplitNegativeContractionsIntoPositiveAuxiliaryPrefixes() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "فعل be در زمان حال و شکل کوتاه",
            lessonExamples = listOf("She isn't ready."),
            random = Random(43)
        )
        assertEquals(1, quiz.size)
        assertEquals("She ____ ready.", quiz.single().prompt)
        assertEquals(1, quiz.single().options.count { it == "isn't" })
    }

    @Test
    fun keepsMultiwordQuantifiersTogetherWhenTheyOverlapSingleWordTargets() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "much, many, a lot of, few و little",
            lessonExamples = listOf("I have a few questions."),
            random = Random(47)
        )
        assertEquals(1, quiz.size)
        assertEquals("I have ____ questions.", quiz.single().prompt)
        assertEquals("a few", quiz.single().options[quiz.single().correctIndex])
    }

    @Test
    fun generatesIrregularPluralQuestionsFromTheLessonExamples() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "اسم مفرد، جمع و جمع‌های بی‌قاعده",
            lessonExamples = listOf("I have two children.", "Those boxes are heavy."),
            random = Random(53)
        )
        assertEquals(2, quiz.size)
        assertEquals(setOf("children", "boxes"), quiz.map { it.options[it.correctIndex] }.toSet())
        assertTrue(quiz.all { it.options.size == 4 && !containsPersian(it.prompt) && it.options.none(::containsPersian) })
    }

    @Test
    fun generatesDemonstrativeAgreementQuestionsWithoutPersianText() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "this, that, these, those",
            lessonExamples = listOf("This is my phone.", "Those shoes are expensive."),
            random = Random(57)
        )
        assertEquals(2, quiz.size)
        assertEquals(setOf("this/that", "these/those"), quiz.map { it.options[it.correctIndex] }.toSet())
        assertTrue(quiz.all {
            it.options.size == 4 &&
                !containsPersian(it.prompt) &&
                it.options.none(::containsPersian) &&
                !containsPersian(it.explanation)
        })
    }

    @Test
    fun generatesAdjectivePositionQuestionsFromTheLessonExamples() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "صفت‌ها و جایگاه آن‌ها",
            lessonExamples = listOf("a comfortable chair"),
            random = Random(59)
        )
        assertEquals(1, quiz.size)
        assertEquals("a ____ chair", quiz.single().prompt)
        assertEquals("comfortable", quiz.single().options[quiz.single().correctIndex])
    }

    @Test
    fun generatesTenseFormQuestionsFromAuxiliaryContextInExamples() {
        val quiz = generateGrammarQuiz(
            lessonTitle = "تفاوت زمان‌های اصلی و انتخاب زمان مناسب",
            lessonExamples = listOf("I'm working tonight.", "I've worked here for years."),
            random = Random(61)
        )
        assertEquals(2, quiz.size)
        assertEquals(setOf("working", "worked"), quiz.map { it.options[it.correctIndex] }.toSet())
        assertTrue(quiz.all {
            it.options.size == 4 &&
                it.correctIndex in it.options.indices &&
                !containsPersian(it.prompt) &&
                it.options.none(::containsPersian) &&
                !containsPersian(it.explanation)
        })
    }

    private fun containsPersian(value: String): Boolean =
        value.any { it in '\u0600'..'\u06FF' || it in '\u0750'..'\u077F' || it in '\u08A0'..'\u08FF' }
}
