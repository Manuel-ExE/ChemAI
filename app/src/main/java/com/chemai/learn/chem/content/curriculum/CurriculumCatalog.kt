package com.chemai.learn.chem.content.curriculum

import com.chemai.learn.chem.content.ChemistryContent
import com.chemai.learn.chem.content.CurriculumData
import com.chemai.learn.chem.content.CurriculumNotes
import com.chemai.learn.chem.content.exam.ExamQuestionBank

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
        "industry" to listOf("equilibrium", "mole"),
        "redox" to listOf("atom", "bonding"),
        "energetics" to listOf("acid", "base"),
        "qualitative" to listOf("acid", "base"),
        "practical" to listOf("titration"),
        "environment" to emptyList(),
        "revision" to emptyList()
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
        "industry" to "Chemical Industries",
        "redox" to "Redox Reactions",
        "energetics" to "Energy Changes in Reactions",
        "qualitative" to "Qualitative Analysis",
        "practical" to "Practical Chemistry",
        "environment" to "Environmental Chemistry",
        "revision" to "Revision and Examination"
    )

    val levels: List<String> = ChemistryContent.curriculum.map { it.level }

    fun termsFor(level: String): List<String> =
        ChemistryContent.curriculum.firstOrNull { it.level == level }?.terms?.map { it.first }.orEmpty()

    private fun keyTitle(key: String): String = keyTitles[key] ?: key.replaceFirstChar { it.uppercase() }

    private fun slug(text: String): String =
        text.lowercase().replace(Regex("[^a-z0-9]+"), "-").trim('-')

    private fun topicId(level: String, term: String, title: String): String =
        "${slug(title)}|${level.lowercase()}|${slug(term)}"

    /**
     * Topics built first with empty prerequisites, so a topic can be indexed by
     * title before the topic-level prerequisites are attached.
     */
    private val draftTopics: List<ChemTopic> = buildList {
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
                            prerequisites = emptyList()
                        )
                    )
                }
            }
        }
    }

    /**
     * Earliest topic id for each syllabus title. A prerequisite referenced by
     * title always resolves to the earliest (foundational) occurrence.
     */
    private val topicIdByTitle: Map<String, String> = buildMap {
        draftTopics.forEach { topic -> if (!containsKey(topic.title)) put(topic.title, topic.id) }
    }

    /**
     * Earliest topic id for each conceptual content key, used only when a
     * synthesised prerequisite topic (a "key:" id) has to be rebuilt with its
     * own prerequisites expressed as real topic ids.
     */
    private val topicIdByKey: Map<String, String> = buildMap {
        draftTopics.forEach { topic -> if (!containsKey(topic.contentKey)) put(topic.contentKey, topic.id) }
    }

    /**
     * All syllabus topics, in syllabus order (class → term → topic), each
     * carrying its own topic-level prerequisites as real topic ids. Prerequisites
     * are declared per topic in [TopicPrerequisites] rather than inherited from a
     * shared content key, so no topic can silently inherit an empty set.
     */
    val topics: List<ChemTopic> = draftTopics.map { topic ->
        topic.copy(
            prerequisites = TopicPrerequisites.forTitle(topic.title).mapNotNull { topicIdByTitle[it] }
        )
    }

    private val topicsById: Map<String, ChemTopic> = topics.associateBy { it.id }
    private val topicsByKey: Map<String, List<ChemTopic>> = topics.groupBy { it.contentKey }

    /**
     * The number of distinct conceptual content keys reachable across the 120
     * syllabus topics. This is the correct denominator for coverage-based
     * metrics (e.g. exam readiness): because several topics legitimately share a
     * key, a fixed constant over-states the target and structurally caps the
     * score below 100% even for a student who has covered everything.
     */
    val contentKeyCount: Int get() = topicsByKey.size

    /** Topic-identity prerequisite graph (topic id → prerequisite topic ids). */
    private val topicPrerequisiteGraph: Map<String, List<String>> =
        topics.associate { it.id to it.prerequisites }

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

    /**
     * The prerequisite graph the resolver walks: a directed graph over topic
     * identities (topic id → prerequisite topic ids). Prerequisites are declared
     * per topic, so the graph is acyclic and every referenced id is a real topic.
     */
    fun prerequisiteGraphForResolver(): Map<String, List<String>> = topicPrerequisiteGraph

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
            prerequisites = prerequisiteGraph[key].orEmpty().mapNotNull { topicIdByKey[it] }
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
     * The valid conceptual content keys. A content key names a shared idea
     * (e.g. "mole", "redox") that several topics may reuse; the authoritative
     * set is the keys of the shared [LessonTemplates].
     */
    private val validContentKeys: Set<String> = LessonTemplates.all.keys

    /**
     * Normalises a stored id to its conceptual content key, so progress from a
     * lesson, its quiz and its flashcards can be combined for mastery. Accepts,
     * in order of precedence:
     *  - a "key:<key>" seed id (flashcards / synthesised prerequisite topics);
     *  - a bare content key (e.g. "atom"), the form quiz attempts are stored in;
     *  - a real syllabus topic id (e.g. "gas-laws|ss2|first-term").
     * Anything that is neither a known key nor a known real topic returns null,
     * so a stray or legacy id can never be attributed to a concept it does not
     * belong to.
     */
    fun contentKeyOf(rawTopicId: String): String? = when {
        rawTopicId.startsWith(SYNTHETIC_PREFIX) ->
            rawTopicId.removePrefix(SYNTHETIC_PREFIX).takeIf { it in validContentKeys }
        rawTopicId in validContentKeys -> rawTopicId
        else -> topicById(rawTopicId)?.contentKey
    }

    /**
     * Topics the student must understand before [topic]. The prerequisite
     * references carried by a topic are topic *identities*, so they resolve
     * through [topicById] to the actual prerequisite topics.
     */
    fun prerequisitesOf(topic: ChemTopic): List<ChemTopic> =
        topic.prerequisites.mapNotNull { topicById(it) }

    /** Diagnostic questions drawn from the direct prerequisite lessons. */
    fun diagnosticFor(topic: ChemTopic): List<PracticeQuestion> =
        prerequisitesOf(topic).flatMap { currentPracticeFor(it) }

    /**
     * The general practice bank: every topic's own practice questions,
     * exactly as declared in the templates (frozen revision 1). NOTE:
     * this property must NOT call [currentPracticeFor] — `practiceBank`
     * is initialised while [ExamQuestionBank] is itself initialising
     * from [practiceFor], and touching `ExamQuestionBank.current` here
     * would create a circular-initialisation failure. It currently has
     * no consumers; current-revision selection goes through
     * [currentPracticeFor] / [ExamQuestionBank.current] instead.
     */
    val practiceBank: List<Pair<ChemTopic, PracticeQuestion>> = buildList {
        topics.forEach { topic ->
            practiceFor(topic).forEach { add(topic to it) }
        }
    }

    /**
     * Questions attached to a specific topic, exactly as declared in the
     * lesson templates. This is the frozen revision-1 source from which
     * [ExamQuestionBank] builds the historical bank; current-question
     * selection must use [currentPracticeFor] instead.
     */
    fun practiceFor(topic: ChemTopic): List<PracticeQuestion> = templateFor(topic).practice

    /**
     * Current-revision practice questions for [topic] (Stage 6.2-D.3C): the
     * same questions in the same order, but each one resolved through the
     * revision registry, so a question with a newer published revision
     * presents its current content. Topic quizzes and diagnostics draw
     * from here; the frozen revision-1 record stays available through
     * [ExamQuestionBank.byIdAndRevision] for historical student records.
     */
    fun currentPracticeFor(topic: ChemTopic): List<PracticeQuestion> {
        val currentById = ExamQuestionBank.current
            .filter { it.topicId == topic.id }
            .associateBy { it.id }
        return templateFor(topic).practice.mapIndexed { index, question ->
            val current = currentById["${topic.id}#$index"]
            if (current == null) {
                question
            } else {
                PracticeQuestion(
                    prompt = current.prompt,
                    options = current.options,
                    correctIndex = current.correctIndex,
                    explanation = current.explanation
                )
            }
        }
    }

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
