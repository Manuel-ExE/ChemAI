package com.chemai.learn.chem.content.curriculum

/** A multi-step worked example shown in a lesson. */
data class WorkedExample(
    val title: String,
    val problem: String,
    val steps: List<String>
)

/** A practice question attached to a topic (used by quizzes and diagnostics). */
data class PracticeQuestion(
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String
)

/**
 * The reusable teaching content for one conceptual key. Several syllabus topics
 * can share a template (e.g. all carbon topics), exactly like the original
 * ChemAI note mapping, but every template carries its own real definitions,
 * formulas, worked example, misconceptions, exam tips and practice items.
 */
data class LessonTemplate(
    val subtopics: List<String>,
    val objectives: List<String>,
    val definitions: List<Pair<String, String>>,
    val formulas: List<Pair<String, String>>,
    val workedExamples: List<WorkedExample>,
    val misconceptions: List<String>,
    val examTips: List<String>,
    val practice: List<PracticeQuestion>,
    /**
     * A topic-specific opening paragraph and in-depth explanation. When a
     * template supplies these they are used verbatim by [CurriculumCatalog];
     * the shared conceptual templates leave them blank and fall back to the
     * generic introduction + ported lesson body.
     */
    val introduction: String? = null,
    val detailedExplanation: String? = null
)

/** One syllabus topic: a class (SS1–SS3), a term and a lesson. */
data class ChemTopic(
    val id: String,
    val level: String,
    val term: String,
    val title: String,
    val contentKey: String,
    val subtopics: List<String>,
    val objectives: List<String>,
    val prerequisites: List<String>
)

/** Fully assembled lesson content for a topic, ready for the lesson screen. */
data class LessonView(
    val topic: ChemTopic,
    val subtopics: List<String>,
    val objectives: List<String>,
    val introduction: String,
    val detailedExplanation: String,
    val definitions: List<Pair<String, String>>,
    val formulas: List<Pair<String, String>>,
    val workedExamples: List<WorkedExample>,
    val misconceptions: List<String>,
    val examTips: List<String>,
    val practice: List<PracticeQuestion>,
    val summary: String,
    val prerequisites: List<ChemTopic>
)
