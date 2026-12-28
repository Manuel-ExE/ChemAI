package com.chemai.learn.chem.content.curriculum

/**
 * Maps a syllabus topic title onto one of the conceptual content keys used by
 * [LessonTemplates]. This mirrors the original ChemAI `noteBody()` keyword
 * dispatch so the ported lesson bodies are reused, not reinvented.
 */
object CurriculumMapper {

    fun contentKeyFor(topic: String): String {
        val t = topic.lowercase()
        return when {
            t.contains("gas law") -> "gas"
            t.contains("mole") || t.contains("stoichiometry") -> "mole"
            t.contains("titration") || t.contains("volumetric") -> "titration"
            t.contains("acid") -> "acid"
            t.contains("base") || t.contains("alkali") -> "base"
            t.contains("ph") || t.contains("indicator") -> "ph"
            t.contains("equilibrium") -> "equilibrium"
            t.contains("rate") || t.contains("collision") || t.contains("activation") -> "rate"
            t.contains("electrolysis") || t.contains("electrochemical") -> "electrolysis"
            t.contains("nuclear") || t.contains("radio") || t.contains("fission") || t.contains("fusion") -> "nuclear"
            t.contains("organic") || t.contains("alkane") || t.contains("alkene") || t.contains("alkyne") ||
                t.contains("hydrocarbon") || t.contains("ester") || t.contains("amine") ||
                t.contains("amide") || t.contains("polymer") || t.contains("petrochemical") ||
                t.contains("alkanoic") -> "organic"
            t.contains("water") || t.contains("hardness") || t.contains("treatment") -> "water"
            t.contains("periodic") -> "periodic"
            t.contains("bond") -> "bonding"
            t.contains("separation") || t.contains("chromatography") || t.contains("distillation") -> "separation"
            t.contains("carbon") || t.contains("coal") || t.contains("coke") -> "carbon"
            t.contains("atomic structure") -> "atom"
            t.contains("particulate") -> "particulate"
            t.contains("state") -> "states"
            t.contains("symbol") || t.contains("formula") || t.contains("equation") -> "symbols"
            t.contains("chemical combination") -> "combination"
            t.contains("iupac") || t.contains("nomenclature") -> "nomenclature"
            t.contains("chemical industr") || t.contains("metallurgy") || t.contains("fertilizer") ||
                t.contains("plastics") -> "industry"
            t.contains("introduction") -> "intro"
            else -> "intro"
        }
    }
}
