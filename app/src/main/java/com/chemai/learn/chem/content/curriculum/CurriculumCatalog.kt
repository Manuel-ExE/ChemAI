package com.chemai.learn.chem.content.curriculum

import com.chemai.learn.chem.content.ChemistryContent
import com.chemai.learn.chem.content.CurriculumData
import com.chemai.learn.chem.content.CurriculumNotes

/**
 * The structured SS1–SS3 curriculum: every syllabus topic resolved to a
 * conceptual content key, arranged by class and term, with a prerequisite
 * graph and fully assembled lesson views. All of it is offline static data.
 */
object CurriculumCatalog {

    /** Id prefix for synthesised prerequisite-only topics that are not syllabus rows. */
    private const val SYNTHETIC_PREFIX = "key:"

    /** Conceptual prerequisite graph (key → keys that should come first). */
    private val prerequisiteGraph: Map<String, List<String>> = mapOf(
        "intro" to emptyList(),
        "particulate" to emptyList(),
        "symbols" to listOf("intro"),
        "combination" to listOf("particulate"),
        "states" to listOf("particulate"),
        "atom" to listOf("particulate"),
        "periodic" to listOf("atom"),
        "bonding" to listOf("atom", "periodic"),
        "bonding2" to listOf("bonding"),
        "nomenclature" to listOf("symbols"),
        "gas" to listOf("states"),
        "mole" to listOf("symbols", "atom"),
        "separation" to listOf("states"),
        "acid" to listOf("symbols"),
        "base" to listOf("acid"),
        "ph" to listOf("acid", "base"),
        "water" to listOf("base", "separation"),
        "carbon" to listOf("combination"),
        "organic" to listOf("carbon", "bonding"),
        "rate" to listOf("gas", "mole"),
        "equilibrium" to listOf("rate"),
        "electrolysis" to listOf("base", "bonding"),
        "nuclear" to listOf("atom"),
        "titration" to listOf("mole", "acid", "base"),
        "industry" to listOf("equilibrium", "mole")
    )

    /** Friendly titles for keys that do not correspond to a syllabus row by name. */
    private val keyTitles: Map<String, String> = mapOf(
        "intro" to "Introduction to Chemistry",
        "particulate" to "Particulate Nature of Matter",
        "symbols" to "Symbols, Formulae and Equations",
        "combination" to "Chemical Combination",
        "states" to "States of Matter",
        "atom" to "Atomic Structure",
        "periodic" to "The Periodic Table",
        "bonding" to "Chemical Bonding",
        "bonding2" to "Bonding and Structure",
        "nomenclature" to "IUPAC Nomenclature",
        "gas" to "Gas Laws",
        "mole" to "The Mole Concept",
        "separation" to "Separation Techniques",
        "acid" to "Acids",
        "base" to "Bases and Alkalis",
        "ph" to "pH and Indicators",
        "water" to "Water and Hardness",
        "carbon" to "Carbon and its Compounds",
        "organic" to "Organic Chemistry",
        "rate" to "Rates of Reaction",
        "equilibrium" to "Chemical Equilibrium",
        "electrolysis" to "Electrolysis",
        "nuclear" to "Nuclear Chemistry",
        "titration" to "Volumetric Analysis",
        "industry" to "Chemical Industries"
    )

    val levels: List<String> = ChemistryContent.curriculum.map { it.level }

    fun termsFor(level: String): List<String> =
        ChemistryContent.curriculum.firstOrNull { it.level == level }?.terms?.map { it.first }.orEmpty()

    private fun keyTitle(key: String): String = keyTitles[key] ?: key.replaceFirstChar { it.uppercase() }

    private fun slug(text: String): String =
        text.lowercase().replace(Regex("[^a-z0-9]+"), "-").trim('-')

    private fun topicId(level: String, term: String, title: String): String =
        "${slug(title)}|${level.lowercase()}|${slug(term)}"

    /** All syllabus topics, in syllabus order (class → term → topic). */
    val topics: List<ChemTopic> = buildList {
        levels.forEach { level ->
            termsFor(level).forEach { term ->
                CurriculumNotes.topicsFor(level, term).forEach { title ->
                    val key = CurriculumMapper.contentKeyFor(title)
                    val template = templateFor(key)
                    add(
                        ChemTopic(
                            id = topicId(level, term, title),
                            level = level,
                            term = term,
                            title = title,
                            contentKey = key,
                            subtopics = template.subtopics,
                            objectives = template.objectives,
                            prerequisites = prerequisiteGraph[key].orEmpty()
                        )
                    )
                }
            }
        }
    }

    private val topicsById: Map<String, ChemTopic> = topics.associateBy { it.id }
    private val topicsByKey: Map<String, List<ChemTopic>> = topics.groupBy { it.contentKey }

    fun topicById(id: String): ChemTopic? = topicsById[id]

    fun topicsFor(level: String, term: String): List<ChemTopic> =
        topics.filter { it.level == level && it.term == term }

    fun templateFor(key: String): LessonTemplate =
        LessonTemplates.all[key] ?: LessonTemplates.all.getValue("intro")

    /**
     * Resolves a topic to its teaching content, preferring the topic-specific
     * lesson (one of the 120) and falling back to the shared conceptual
     * template for any synthesised or unknown topic.
     */
    fun templateFor(topic: ChemTopic): LessonTemplate =
        TopicLessons.forTopic(topic) ?: templateFor(topic.contentKey)

    fun bodyFor(key: String): String =
        CurriculumData.lessonBodies[key] ?: CurriculumData.lessonBodies.getValue("intro")

    fun prerequisiteKeysFor(key: String): List<String> = prerequisiteGraph[key].orEmpty()

    fun prerequisiteGraphForResolver(): Map<String, List<String>> = prerequisiteGraph

    /** Resolves a conceptual key to a real syllabus topic (synthesised if absent). */
    fun topicForKey(key: String): ChemTopic =
        topicsByKey[key]?.firstOrNull() ?: ChemTopic(
            id = "key:$key",
            level = "",
            term = "",
            title = keyTitle(key),
            contentKey = key,
            subtopics = templateFor(key).subtopics,
            objectives = templateFor(key).objectives,
            prerequisites = prerequisiteGraph[key].orEmpty()
        )

    /** Rebuilds a synthesised (prerequisite-only) topic from its "key:" id. */
    private fun syntheticTopicFor(topicId: String): ChemTopic? {
        if (!topicId.startsWith(SYNTHETIC_PREFIX)) return null
        val key = topicId.removePrefix(SYNTHETIC_PREFIX)
        return if (LessonTemplates.all.containsKey(key)) topicForKey(key) else null
    }

    /**
     * Resolves any topic id used in the app — a real syllabus topic id or a
     * synthesised "key:" id used for prerequisite links and flashcards.
     */
    fun resolveTopic(topicId: String): ChemTopic? = topicById(topicId) ?: syntheticTopicFor(topicId)

    /**
     * Normalises a stored id (a real topic id like "gas-laws|ss2|first-term" or
     * a "key:gas" seed id) to its conceptual content key, so progress from a
     * lesson, its quiz and its flashcards can be combined for mastery.
     */
    fun contentKeyOf(rawTopicId: String): String? = when {
        rawTopicId.startsWith(SYNTHETIC_PREFIX) -> rawTopicId.removePrefix(SYNTHETIC_PREFIX)
        else -> topicById(rawTopicId)?.contentKey
    }

    /** Topics the student must understand before [topic]. */
    fun prerequisitesOf(topic: ChemTopic): List<ChemTopic> =
        topic.prerequisites.map { topicForKey(it) }

    /** Diagnostic questions drawn from the direct prerequisite lessons. */
    fun diagnosticFor(topic: ChemTopic): List<PracticeQuestion> =
        topic.prerequisites.flatMap { key -> templateFor(key).practice }

    /** The general practice bank: every topic's own practice questions. */
    val practiceBank: List<Pair<ChemTopic, PracticeQuestion>> = buildList {
        topics.forEach { topic ->
            practiceFor(topic).forEach { add(topic to it) }
        }
    }

    /** Questions attached to a specific topic. */
    fun practiceFor(topic: ChemTopic): List<PracticeQuestion> = templateFor(topic).practice

    /** Builds the fully populated lesson for [topicId], or null if unknown. */
    fun lesson(topicId: String): LessonView? {
        val topic = resolveTopic(topicId) ?: return null
        val template = templateFor(topic)
        val body = template.detailedExplanation ?: bodyFor(topic.contentKey)
        val introduction = template.introduction
            ?: "This lesson introduces ${topic.title}. By the end you should be able to " +
            template.objectives.firstOrNull().orEmpty().replaceFirstChar { it.lowercase() } + "."
        val summary = "You have studied ${topic.title}. Key ideas: " +
            template.definitions.joinToString("; ") { "${it.first} — ${it.second}" } +
            ". Revisit the prerequisites if any idea still feels unclear, then check your understanding " +
            "with the topic quiz and flashcards."
        return LessonView(
            topic = topic,
            subtopics = topic.subtopics,
            objectives = topic.objectives,
            introduction = introduction,
            detailedExplanation = body,
            definitions = template.definitions,
            formulas = template.formulas,
            workedExamples = template.workedExamples,
            misconceptions = template.misconceptions,
            examTips = template.examTips,
            practice = template.practice,
            summary = summary,
            prerequisites = prerequisitesOf(topic)
        )
    }

    /** Number of syllabus topics, used by the dashboard progress figure. */
    val topicCount: Int get() = topics.size
}
