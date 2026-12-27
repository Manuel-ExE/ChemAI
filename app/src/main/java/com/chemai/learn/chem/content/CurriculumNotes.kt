package com.chemai.learn.chem.content

/**
 * Curriculum-aligned study notes. Port of the original ChemAI `noteBody()`
 * topic-to-lesson mapping plus the `extra` study topics that are appended to
 * each term in the syllabus.
 */
object CurriculumNotes {

    data class NoteLesson(
        val title: String,
        val specific: String,
        val howItWorks: String,
        val workedExample: String,
        val applications: String,
        val commonMistakes: String,
        val quickRecap: String
    )

    private const val WORKED_EXAMPLE =
        "For example, if this topic involves a chemical calculation, first write the balanced " +
            "equation or relevant law, identify the known quantities, convert units where necessary, " +
            "substitute the values and check the final unit. If it is a descriptive topic, connect the " +
            "definition to a particle-level explanation and then to an observable laboratory or " +
            "everyday example."

    private const val COMMON_MISTAKES =
        "Common mistakes include confusing similar terms, skipping units in calculations, using an " +
            "unbalanced equation, memorising a rule without understanding why it works, or mixing up " +
            "reactants and products. Always check the chemical meaning of your answer."

    private const val APPLICATIONS =
        "This chemistry appears in laboratory work and in areas such as medicine, agriculture, food, " +
            "energy, manufacturing and environmental science. Understanding the principle helps you " +
            "explain unfamiliar examination questions instead of relying only on memorised answers."

    /** Builds the full lesson for [topic], mirroring the original keyword mapping. */
    fun lessonFor(topic: String): NoteLesson {
        val t = topic.lowercase()
        val body = CurriculumData.lessonBodies
        val specific = when {
            t.contains("gas law") -> body.getValue("gas")
            t.contains("mole") || t.contains("stoichiometry") -> body.getValue("mole")
            t.contains("acid") -> body.getValue("acid")
            t.contains("base") || t.contains("alkali") -> body.getValue("base")
            t.contains("equilibrium") -> body.getValue("equilibrium")
            t.contains("rate") || t.contains("collision") || t.contains("activation") -> body.getValue("rate")
            t.contains("electrolysis") || t.contains("electrochemical") -> body.getValue("electrolysis")
            t.contains("organic") || t.contains("alkane") || t.contains("alkene") || t.contains("alkyne") ||
                t.contains("hydrocarbon") || t.contains("ester") || t.contains("amine") ||
                t.contains("amide") || t.contains("polymer") || t.contains("petrochemical") -> body.getValue("organic")
            t.contains("water") || t.contains("hardness") || t.contains("treatment") -> body.getValue("water")
            t.contains("titration") || t.contains("volumetric") -> body.getValue("titration")
            t.contains("nuclear") || t.contains("radio") || t.contains("fission") || t.contains("fusion") -> body.getValue("nuclear")
            t.contains("periodic") -> body.getValue("periodic")
            t.contains("bond") -> body.getValue("bonding")
            t.contains("separation") || t.contains("chromatography") || t.contains("distillation") -> body.getValue("separation")
            t.contains("carbon") || t.contains("coal") || t.contains("coke") -> body.getValue("carbon")
            t.contains("atomic structure") -> body.getValue("atom")
            t.contains("particulate") -> body.getValue("particulate")
            t.contains("state") -> body.getValue("states")
            t.contains("symbol") || t.contains("formula") || t.contains("equation") -> body.getValue("symbols")
            t.contains("chemical combination") -> body.getValue("combination")
            t.contains("iupac") || t.contains("nomenclature") -> body.getValue("nomenclature")
            t.contains("ph") || t.contains("indicator") -> body.getValue("ph")
            t.contains("chemical industr") -> body.getValue("industry")
            t.contains("introduction") -> body.getValue("intro")
            else -> "This lesson introduces $topic. The main idea is to understand what the topic means, " +
                "how chemists describe it, what happens at particle level and how the idea is used in " +
                "real chemistry. " + body.getValue("intro")
        }

        return NoteLesson(
            title = topic,
            specific = specific,
            howItWorks = "Chemistry becomes easier when you connect three levels: what you observe, " +
                "what particles are doing, and how chemists represent the change with symbols, " +
                "formulae, equations or measurements. $specific",
            workedExample = WORKED_EXAMPLE,
            applications = APPLICATIONS,
            commonMistakes = COMMON_MISTAKES,
            quickRecap = "After reading this lesson, you should be able to define ${topic.lowercase()}, " +
                "explain the main idea in your own words, identify an example, use any important " +
                "equation correctly and answer a simple application question."
        )
    }

    /** The syllabus topics for a class [level] (SS1/SS2/SS3) and [term]. */
    fun topicsFor(level: String, term: String): List<String> {
        val base = ChemistryContent.curriculum
            .firstOrNull { it.level == level }
            ?.terms?.firstOrNull { it.first == term }
            ?.second
            .orEmpty()
        val extra = CurriculumData.extraTopics[level]?.get(term).orEmpty()
        return base + extra
    }

    val levels: List<String> = ChemistryContent.curriculum.map { it.level }

    fun termsFor(level: String): List<String> =
        ChemistryContent.curriculum.firstOrNull { it.level == level }?.terms?.map { it.first }.orEmpty()
}
