package com.chemai.learn.chem.content.curriculum

/**
 * Maps a syllabus topic title onto its conceptual content key.
 *
 * Two distinct ideas are kept apart here:
 *
 *  - **Topic identity** is the syllabus row itself — a class, a term and a
 *    title — captured as a stable, unique id by [CurriculumCatalog.topicId].
 *  - **Content key** is the shared *conceptual* area (e.g. "mole", "redox")
 *    used to reuse teaching content and to group a student's progress. Several
 *    topics may legitimately share one content key; the key is deliberately NOT
 *    a per-topic identifier.
 *
 * Every known syllabus topic is mapped *explicitly* in [syllabusKeys], so no
 * syllabus topic can ever fall through to the generic [FALLBACK_KEY]. The
 * keyword matcher in [keywordKeyFor] exists only for strings that are not
 * syllabus titles (for example a free-text query), and any string it cannot
 * place resolves to [FALLBACK_KEY].
 */
object CurriculumMapper {

    /**
     * The key used for any string that is neither a syllabus topic nor matched
     * by a keyword. It is a documented, explicit default rather than an
     * accidental catch-all.
     */
    const val FALLBACK_KEY: String = "intro"

    /**
     * Explicit content key for every syllabus topic title (the SS1–SS3 rows in
     * `ChemistryContent.curriculum` plus the `CurriculumData.extraTopics`).
     * Titles are unique enough to map directly; where a title recurs in more
     * than one term (e.g. "Acids") both rows intentionally share the same key.
     */
    private val syllabusKeys: Map<String, String> = mapOf(
        // ---- SS1 · First Term ----
        "Introduction to Chemistry" to "intro",
        "Chemical Industries" to "industry",
        "Particulate Nature of Matter" to "particulate",
        "Symbols, Formulae and Equations" to "symbols",
        "Chemical Combination" to "combination",
        "States of Matter" to "states",
        "Atomic Structure" to "atom",
        "Periodic Table Basics" to "periodic",
        "Chemical Bonding" to "bonding",
        "IUPAC Nomenclature" to "nomenclature",
        "Revision and Examination" to "revision",
        "Laboratory Safety and Hazard Symbols" to "practical",
        "Physical and Chemical Changes" to "intro",
        "Mixtures and Pure Substances" to "combination",
        "Valency and Simple Formula Writing" to "symbols",

        // ---- SS1 · Second Term ----
        "Gas Laws" to "gas",
        "Mole Concept and Avogadro Constant" to "mole",
        "Separation Techniques" to "separation",
        "Acids" to "acid",
        "Bases and Salts" to "base",
        "pH and Indicators" to "ph",
        "Water and Hardness" to "water",
        "Solubility and Crystallization" to "separation",
        "Relative Atomic Mass and Formula Mass" to "mole",
        "Empirical and Molecular Formulae" to "mole",
        "Concentration of Solutions" to "mole",
        "Indicators and Neutralisation" to "ph",

        // ---- SS1 · Third Term ----
        "Carbon and its Compounds" to "carbon",
        "Allotropes of Carbon" to "bonding2",
        "Coal and Coke" to "carbon",
        "Carbon Oxides and Carbonates" to "carbon",
        "Hydrocarbons" to "organic",
        "Crude Oil and Natural Gas" to "organic",
        "Fertilizers and Plastics" to "industry",
        "Metallurgy" to "industry",
        "Alkanes and Alkenes: Introductory Comparison" to "organic",
        "Air Composition and Pollution" to "environment",
        "Metals and Non-metals: Properties" to "periodic",
        "Recycling and Waste Management" to "environment",

        // ---- SS2 · First Term ----
        "Periodic Table and Periodicity" to "periodic",
        "Bases and Alkalis" to "base",
        "Redox Reactions" to "redox",
        "Electrolysis" to "electrolysis",
        "Electrochemical Cells" to "electrolysis",
        "Corrosion and Rusting" to "redox",
        "Solubility" to "separation",
        "Chemical Equilibrium" to "equilibrium",
        "Electron Configuration and Periodic Trends" to "periodic",
        "Oxidation Numbers and Redox Balancing" to "redox",
        "Electrolysis: Faraday Ideas (Introductory)" to "electrolysis",
        "Metal Reactivity Series" to "redox",

        // ---- SS2 · Second Term ----
        "Chemical Reactions and Rate" to "rate",
        "Collision Theory" to "rate",
        "Activation Energy" to "rate",
        "Sulphur and its Compounds" to "industry",
        "Sulphuric Acid and Contact Process" to "industry",
        "Nitrogen and its Compounds" to "industry",
        "Renewable Energy and Recycling" to "environment",
        "Industrial Chemistry" to "industry",
        "Equilibrium and Le Chatelier Principle" to "equilibrium",
        "Collision Theory and Rate Graphs" to "rate",
        "Ammonia and the Haber Process" to "industry",
        "Sulfur Dioxide and Environmental Effects" to "environment",

        // ---- SS2 · Third Term ----
        "Water and Water Treatment" to "water",
        "Hardness of Water" to "water",
        "Volumetric Analysis" to "titration",
        "Titration" to "titration",
        "Heat of Neutralisation" to "energetics",
        "Qualitative Analysis" to "qualitative",
        "Practical Chemistry" to "practical",
        "Acid-base Titration Calculations" to "titration",
        "Qualitative Analysis: Common Ions" to "qualitative",
        "Water Purification and Chlorination" to "water",
        "Energy Changes in Reactions" to "energetics",

        // ---- SS3 · First Term ----
        "Alkanoic Acids" to "organic",
        "Esters and Esterification" to "organic",
        "Organic Reactions" to "organic",
        "Amines and Amides" to "organic",
        "Polymers" to "organic",
        "Petrochemicals" to "organic",
        "Environmental Chemistry" to "environment",
        "Functional Groups and Organic Naming" to "organic",
        "Addition and Substitution Reactions" to "organic",
        "Esterification and Polymerisation" to "organic",
        "Crude Oil Fractions and Uses" to "organic",

        // ---- SS3 · Second Term ----
        "Nuclear Chemistry" to "nuclear",
        "Radioactivity" to "nuclear",
        "Nuclear Fission and Fusion" to "nuclear",
        "Organic Chemistry Revision" to "organic",
        "Inorganic Chemistry Revision" to "periodic",
        "Chemical Calculations" to "mole",
        "Half-equations and Redox Cells" to "redox",
        "Radioactive Decay and Half-life" to "nuclear",
        "Organic Qualitative Tests" to "organic",
        "Percentage Yield and Atom Economy" to "mole",

        // ---- SS3 · Third Term ----
        "Comprehensive WAEC/NECO Chemistry Revision" to "revision",
        "Mole and Stoichiometry Revision" to "mole",
        "Physical Chemistry Revision" to "equilibrium",
        "Practical Chemistry Revision" to "practical",
        "Past Question Strategy" to "revision",
        "Mock Examination" to "revision",
        "WAEC-style Structured Calculations" to "mole",
        "Practical Planning and Variables" to "practical",
        "Interpreting Tables and Graphs" to "revision",
        "Timed Exam Technique" to "revision"
    )

    /** True when [topic] is a known syllabus topic with an explicit mapping. */
    fun isSyllabusTopic(topic: String): Boolean = syllabusKeys.containsKey(topic.trim())

    /** The explicit content key for a known syllabus topic, or null when unknown. */
    fun syllabusKeyFor(topic: String): String? = syllabusKeys[topic.trim()]

    /**
     * Resolves any title to a content key. Syllabus topics use their explicit
     * mapping and never reach [FALLBACK_KEY]; unknown strings use the
     * conservative keyword match in [keywordKeyFor].
     */
    fun contentKeyFor(topic: String): String =
        syllabusKeyFor(topic) ?: keywordKeyFor(topic)

    /**
     * Best-effort keyword match for strings that are not syllabus titles (for
     * example a related but reworded phrase). Unrecognised strings resolve to
     * [FALLBACK_KEY].
     */
    private fun keywordKeyFor(topic: String): String {
        val t = topic.lowercase()
        return when {
            t.contains("gas law") -> "gas"
            t.contains("mole") || t.contains("stoichiometry") -> "mole"
            t.contains("redox") || t.contains("oxidation") || t.contains("corrosion") -> "redox"
            t.contains("titration") || t.contains("volumetric") -> "titration"
            t.contains("acid") -> "acid"
            t.contains("base") || t.contains("alkali") -> "base"
            t.contains("indicator") || t.contains("ph") -> "ph"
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
            else -> FALLBACK_KEY
        }
    }
}
