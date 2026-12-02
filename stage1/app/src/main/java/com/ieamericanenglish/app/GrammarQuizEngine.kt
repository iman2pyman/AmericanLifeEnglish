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
    val explanation: String,
    val options: List<String> = words
)

private fun targetsForLesson(title: String): List<GrammarTarget> {
    val t = title.lowercase()
    val targets = mutableListOf<GrammarTarget>()
    fun add(words: List<String>, explanation: String, options: List<String> = words) {
        targets += GrammarTarget(words, explanation, options)
    }

    when {
        "گفتار غیرمستقیم" in t ->
            add(listOf("said", "told", "asked", "had", "was", "were"), "Reported statements commonly use a reporting verb and may shift tense when the reporting context is in the past.")
        "جملات تعجبی" in t ->
            add(listOf("do", "does", "did", "what", "how", "so", "such"), "Use do, does, or did for positive emphasis; what and how introduce exclamative structures.")
        "اسم مفرد، جمع و جمع‌های بی‌قاعده" in t -> {
            add(listOf("children"), "Use the irregular plural form after a plural number or determiner.", listOf("children", "child", "childs", "childes"))
            add(listOf("boxes"), "Most nouns ending in -x form the plural with -es.", listOf("boxes", "box", "boxs", "boxies"))
        }
        "this, that, these, those" in t -> {
            val options = listOf("this/that", "these/those", "this/those", "these/that")
            add(listOf("This"), "This and that are used with singular nouns; these and those are used with plural nouns.", options)
            add(listOf("Those"), "This and that are used with singular nouns; these and those are used with plural nouns.", options)
        }
        "must, have to" in t || ("must" in t && "should" in t) -> {
            add(listOf("must"), "Must expresses a strong obligation in this context; the other choices change the force or meaning of the statement.", listOf("must", "mustn't", "don't have to", "should"))
            add(listOf("don't have to"), "Don't have to expresses absence of necessity; it does not mean prohibition.", listOf("don't have to", "mustn't", "shouldn't", "have to"))
            add(listOf("shouldn't"), "Shouldn't gives advice against an action; mustn't expresses prohibition, while don't have to expresses no necessity.", listOf("shouldn't", "mustn't", "don't have to", "should"))
        }
        "have/get something done" in t || ("سببی" in t && "have" in t) -> {
            add(listOf("had my car repaired"), "Have + object + past participle means someone else performed the service for the subject.", listOf("had my car repaired", "had my car repair", "had repaired my car", "repaired my car"))
            add(listOf("getting her hair cut"), "Get + object + past participle means someone else is performing the service for the subject.", listOf("getting her hair cut", "getting her hair cutting", "getting cut her hair", "cutting her hair"))
        }
        "صفت‌ها و جایگاه آن‌ها" in t ->
            add(listOf("comfortable"), "An adjective normally comes before the noun it modifies.", listOf("comfortable", "comfortably", "comfort", "comforted"))
        "تفاوت زمان‌های اصلی و انتخاب زمان مناسب" in t -> {
            add(listOf("working"), "The present continuous uses be + the -ing form.", listOf("working", "work", "worked", "works"))
            add(listOf("worked"), "The present perfect uses have/has + the past participle.", listOf("worked", "work", "working", "works"))
        }
        "حروف تعریف" in t -> add(listOf("a", "an", "the", "some"), "Choose the article that fits the noun and context.")
        "حال ساده" in t && ("منفی" in t || "سؤال" in t) ->
            add(listOf("do", "does", "don't", "doesn't"), "Use do or does with the correct subject; use the base verb after does.")
        "گذشته ساده" in t && ("منفی" in t || "سؤال" in t) ->
            add(listOf("did", "didn't", "do", "does"), "Use did for questions and didn't for negatives, followed by the base verb.")
        "سؤال‌های wh" in t ->
            add(listOf("what", "where", "when", "who", "why", "which", "whose", "how"), "Choose the question word that asks for the information required by the sentence.")
        "سؤال‌های بله/خیر" in t ->
            add(listOf("do", "does", "did", "am", "is", "are", "was", "were", "will", "can"), "Start a yes/no question with the auxiliary that matches the subject and tense.")
        "فعل be" in t || "کردن be" in t ->
            add(listOf("am", "is", "are", "was", "were", "isn't", "aren't", "wasn't", "weren't"), "Choose the form of be that agrees with the subject and tense.")
        "حال استمراری" in t ->
            add(listOf("am", "is", "are", "was", "were"), "Present continuous uses am, is, or are before the -ing form.")
        "گذشته استمراری" in t ->
            add(listOf("was", "were", "is", "are", "am"), "Past continuous uses was or were before the -ing form.")
        "going to" in t ->
            add(listOf("am", "is", "are", "was", "were"), "Use the form of be that agrees with the subject before going to.")
        "حال کامل استمراری" in t ->
            add(listOf("have", "has", "had", "will"), "Present perfect continuous uses have or has before been + -ing.")
        "حال کامل" in t || "گذشته کامل" in t || "آینده کامل" in t ->
            add(listOf("have", "has", "had", "will"), "Choose the auxiliary required by the perfect tense and subject.")
        "آینده با will" in t || "آینده استمراری" in t ->
            add(listOf("will", "won't", "would", "shall"), "Use will or won't followed by the appropriate verb form.")
        ("modal" in t && "مجهول" !in t) || "وجهی" in t || "وجه‌نمایی" in t ->
            add(listOf("can", "could", "may", "might", "must", "should", "would"), "Choose the modal that expresses the intended meaning and degree of certainty.")
        "مقایسه" in t || "عالی" in t ->
            add(listOf("than", "as", "more", "most", "less", "least", "better", "best", "worse", "worst"), "Choose the comparative or superlative form that fits the sentence.")
        "کمیت" in t || "قابل‌شمارش" in t || "مقدار" in t || "some, any" in t || "much, many" in t || "determiners" in t || "کمیت‌نما" in t ->
            add(listOf("much", "many", "few", "a few", "little", "a little", "some", "any", "no", "enough"), "Choose a quantifier that agrees with the noun and sentence type.")
        "حروف اضافه" in t ->
            add(listOf("in", "on", "at", "by", "for", "since", "from", "to", "with", "of", "about", "into", "over", "under", "between", "among"), "Choose the preposition that expresses the intended relationship.")
        "موصولی" in t ->
            add(listOf("who", "whom", "whose", "which", "that", "where"), "Choose the relative word that matches the role and reference.")
        "شرطی" in t ->
            add(listOf("if", "unless", "will", "would", "had", "were"), "Choose the conditional marker or verb form that matches the conditional pattern.")
        "gerund" in t || "مصدر" in t || "ing به‌عنوان اسم" in t ->
            add(listOf("to", "for", "about", "of"), "Choose the infinitive or preposition pattern required by the verb.")
        "مجهول" in t ->
            add(listOf("is", "are", "was", "were", "been", "being"), "Passive voice uses the appropriate form of be plus a past participle.")
        "there is" in t ->
            add(listOf("there is", "there are", "there was", "there were"), "Match there is/are to the number and tense of the subject.")
        "قید" in t || "ابهام‌زدایی" in t ->
            add(listOf("only", "almost", "even", "just", "usually", "always", "never", "often"), "Place the adverb to express the intended meaning clearly.")
        "گزارش" in t ->
            add(listOf("said", "told", "asked", "whether", "if"), "Choose the reporting verb or clause marker that fits the reported speech.")
        "فاعل و فعل" in t || "تطابق" in t ->
            add(listOf("is", "are", "was", "were", "has", "have", "does", "do"), "Make the verb agree with the grammatical subject.")
        "ضمیر" in t ->
            add(listOf("I", "me", "he", "him", "she", "her", "we", "us", "they", "them", "my", "mine", "their", "theirs"), "Choose the pronoun form required by its grammatical role.")
        "حذف و جانشینی" in t ->
            add(listOf("one", "ones", "do", "so", "not"), "Choose the appropriate substitute to avoid unnecessary repetition.")
        "حروف ربط" in t || "پیوند منطقی" in t ->
            add(listOf("and", "but", "or", "because", "although", "however", "therefore", "whereas", "despite"), "Choose the connector that expresses the intended logical relationship.")
        "ساختار موازی" in t ->
            add(listOf("and", "or", "both", "either", "neither"), "Keep coordinated grammatical forms parallel.")
        "اسمی‌سازی" in t ->
            add(listOf("decision", "analysis", "development", "growth", "failure", "success"), "Choose the noun form required by the sentence structure.")
        "register" in t ->
            add(listOf("could", "would", "can", "gonna", "going to"), "Choose a form appropriate to the level of formality.")
        "امری" in t || "درخواست مؤدبانه" in t ->
            add(listOf("please", "could", "would", "can"), "Choose the imperative or polite request form appropriate to the context.")
        "وارونگی" in t ->
            add(listOf("never", "rarely", "seldom", "only", "not until", "had", "were", "should"), "Inversion places an auxiliary before the subject after certain fronted expressions.")
        "cleft" in t || "تأکید با" in t ->
            add(listOf("what", "it", "that", "who"), "Choose the clause marker used in the cleft construction.")
        "participle" in t || "کوتاه‌سازی موصولی" in t ->
            add(listOf("being", "having", "given", "known", "written"), "Choose the participle form that creates the intended reduced clause.")
        "subjunctive" in t || "التزامی" in t ->
            add(listOf("be", "were", "insist", "suggest", "recommend"), "The subjunctive uses the base form in formal mandative clauses and were in hypothetical clauses.")
        "نشانه‌گذاری" in t ->
            add(listOf(",", ";", ":", "."), "Choose punctuation that correctly separates or introduces the clause.")
        "extraposition" in t || "اسنادی" in t ->
            add(listOf("it", "there", "that", "what"), "Use anticipatory it when a long infinitive or that-clause is placed after the predicate.")
        "افعال عبارتی" in t ->
            add(listOf("up", "out", "off", "on", "over", "away"), "Choose the particle that completes the phrasal verb.")
    }
    return targets
}

/**
 * Builds English-only, lesson-specific questions from the lesson's own examples.
 * A question is emitted only when its target form occurs in an English example.
 * Unsupported or ambiguous lessons safely produce no questions instead of unrelated ones.
 */
internal fun generateGrammarQuiz(
    lessonTitle: String,
    lessonExamples: List<String>,
    questionCount: Int = 10,
    random: Random = Random.Default
): List<GrammarQuizQuestion> {
    if (lessonExamples.isEmpty() || questionCount <= 0) return emptyList()
    if ("ترتیب کلمات" in lessonTitle) {
        return generateWordOrderQuiz(lessonExamples, questionCount, random)
    }
    val targets = targetsForLesson(lessonTitle)
    if (targets.isEmpty()) return emptyList()

    val candidates = lessonExamples
        .filter { it.isNotBlank() && !containsPersian(it) && it.any(Char::isLetter) }
        .distinct()
        .flatMap { sentence ->
            targets.flatMap { target ->
                val matches = target.words.flatMap { word ->
                    val regex = Regex("(?<![A-Za-z'])${Regex.escape(word)}(?![A-Za-z'])", RegexOption.IGNORE_CASE)
                    regex.findAll(sentence).map { match -> match to word }.toList()
                }
                matches
                    .filter { (match, word) ->
                        matches.none { (otherMatch, otherWord) ->
                            otherWord.length > word.length &&
                                otherMatch.range.first <= match.range.first &&
                                otherMatch.range.last >= match.range.last
                        }
                    }
                    .map { (match, word) ->
                        Triple(sentence.replaceRange(match.range, "____"), word, target)
                    }
            }
        }
        .distinctBy { Triple(it.first.lowercase(), it.second.lowercase(), it.third.words) }
        .shuffled(random)

    return candidates.take(questionCount).map { (prompt, correct, target) ->
        val alternatives = target.options
            .filterNot { it.equals(correct, ignoreCase = true) }
            .distinctBy { it.lowercase() }
            .shuffled(random)
            .take(3)
        val options = (alternatives + correct).shuffled(random)
        GrammarQuizQuestion(
            prompt = prompt,
            options = options,
            correctIndex = options.indexOfFirst { it.equals(correct, ignoreCase = true) },
            explanation = target.explanation
        )
    }.filter { it.options.size == 4 && it.correctIndex >= 0 }
}

private fun generateWordOrderQuiz(
    lessonExamples: List<String>,
    questionCount: Int,
    random: Random
): List<GrammarQuizQuestion> {
    val explanation = "In a basic English statement, the subject normally comes before the verb; the remaining elements follow the verb."
    return lessonExamples
        .filter { it.isNotBlank() && !containsPersian(it) && it.any(Char::isLetter) }
        .distinct()
        .mapNotNull { sentence ->
            val trimmed = sentence.trim()
            val punctuation = trimmed.lastOrNull()?.takeIf { it in ".!?;" }?.toString().orEmpty()
            val body = if (punctuation.isNotEmpty()) trimmed.dropLast(1) else trimmed
            val words = body.split(Regex("\\s+")).filter { it.isNotBlank() }
            if (words.size < 4) return@mapNotNull null
            val variants = listOf(
                words.drop(1) + words.first(),
                words.drop(2) + words.take(2),
                words.reversed()
            ).map { order ->
                val reordered = order.joinToString(" ").replaceFirstChar { it.uppercase() } + punctuation
                reordered
            }.filterNot { it.equals(trimmed, ignoreCase = true) }.distinct()
            if (variants.size < 3) return@mapNotNull null
            val options = (variants.take(3) + trimmed).shuffled(random)
            GrammarQuizQuestion(
                prompt = "Choose the sentence with the correct basic English word order.",
                options = options,
                correctIndex = options.indexOf(trimmed),
                explanation = explanation
            )
        }
        .shuffled(random)
        .take(questionCount)
}

private fun containsPersian(text: String): Boolean =
    text.any { it in '\u0600'..'\u06FF' || it in '\u0750'..'\u077F' || it in '\u08A0'..'\u08FF' }
