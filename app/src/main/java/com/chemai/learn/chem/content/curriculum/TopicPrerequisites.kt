package com.chemai.learn.chem.content.curriculum

/**
 * Topic-level prerequisite relationships for the SS1–SS3 syllabus.
 *
 * Prerequisites are declared **per syllabus topic** (keyed by its title) rather
 * than inherited wholesale from a shared content key. This is what the Stage 6.1
 * audit asked for (F-02): previously a topic's prerequisites were looked up from
 * its conceptual content key, so the topics whose key had collapsed to `intro`
 * silently inherited an empty prerequisite set.
 *
 * Each entry lists the titles of the topics a student should understand first.
 * Every relationship is academically justified — a topic only depends on ideas it
 * genuinely builds upon (for example, redox reactions depend on atomic structure
 * and bonding, while corrosion and the reactivity series depend on redox). The
 * graph is acyclic and every referenced title exists in the syllabus, both of
 * which are enforced by `TopicPrerequisiteRegressionTest`.
 *
 * Several syllabus titles recur in more than one term (for example "Acids" and
 * "Industrial Chemistry"); those rows share the same prerequisites, and a
 * reference to such a title resolves to its earliest syllabus occurrence, which
 * is always the intended (earlier) prerequisite topic.
 */
internal object TopicPrerequisites {

    /** title -> titles of the topics that should come first. */
    val byTitle: Map<String, List<String>> = mapOf(

        // ---- SS1 · First Term ----
        "Symbols, Formulae and Equations" to listOf("Particulate Nature of Matter"),
        "Chemical Combination" to listOf("Particulate Nature of Matter"),
        "States of Matter" to listOf("Particulate Nature of Matter"),
        "Atomic Structure" to listOf("Particulate Nature of Matter"),
        "Periodic Table Basics" to listOf("Atomic Structure"),
        "Chemical Bonding" to listOf("Atomic Structure", "Periodic Table Basics"),
        "IUPAC Nomenclature" to listOf("Symbols, Formulae and Equations"),
        "Physical and Chemical Changes" to listOf("Introduction to Chemistry"),
        "Mixtures and Pure Substances" to listOf("Particulate Nature of Matter"),
        "Valency and Simple Formula Writing" to listOf("Symbols, Formulae and Equations", "Chemical Combination"),

        // ---- SS1 · Second Term ----
        "Gas Laws" to listOf("States of Matter", "Particulate Nature of Matter"),
        "Mole Concept and Avogadro Constant" to listOf("Atomic Structure", "Symbols, Formulae and Equations"),
        "Separation Techniques" to listOf("States of Matter", "Mixtures and Pure Substances"),
        "Acids" to listOf("Chemical Bonding"),
        "Bases and Salts" to listOf("Acids"),
        "pH and Indicators" to listOf("Acids", "Bases and Salts"),
        "Water and Hardness" to listOf("Bases and Salts", "Separation Techniques"),
        "Solubility and Crystallization" to listOf("Separation Techniques"),
        "Relative Atomic Mass and Formula Mass" to listOf("Atomic Structure", "Mole Concept and Avogadro Constant"),
        "Empirical and Molecular Formulae" to listOf("Mole Concept and Avogadro Constant", "Valency and Simple Formula Writing"),
        "Concentration of Solutions" to listOf("Mole Concept and Avogadro Constant", "Separation Techniques"),
        "Indicators and Neutralisation" to listOf("Acids", "Bases and Salts"),

        // ---- SS1 · Third Term ----
        "Carbon and its Compounds" to listOf("Chemical Bonding"),
        "Allotropes of Carbon" to listOf("Carbon and its Compounds", "Chemical Bonding"),
        "Coal and Coke" to listOf("Carbon and its Compounds"),
        "Carbon Oxides and Carbonates" to listOf("Carbon and its Compounds", "Chemical Combination"),
        "Hydrocarbons" to listOf("Carbon and its Compounds"),
        "Crude Oil and Natural Gas" to listOf("Hydrocarbons"),
        "Fertilizers and Plastics" to listOf("Chemical Industries", "Acids", "Bases and Salts"),
        "Metallurgy" to listOf("Carbon and its Compounds", "Chemical Combination"),
        "Alkanes and Alkenes: Introductory Comparison" to listOf("Hydrocarbons", "Carbon and its Compounds"),
        "Air Composition and Pollution" to listOf("Mixtures and Pure Substances"),
        "Metals and Non-metals: Properties" to listOf("Periodic Table Basics", "Chemical Bonding"),
        "Recycling and Waste Management" to listOf("Chemical Industries"),

        // ---- SS2 · First Term ----
        "Periodic Table and Periodicity" to listOf("Periodic Table Basics", "Atomic Structure"),
        "Bases and Alkalis" to listOf("Bases and Salts"),
        "Redox Reactions" to listOf("Atomic Structure", "Chemical Bonding"),
        "Electrolysis" to listOf("Redox Reactions", "Chemical Bonding"),
        "Electrochemical Cells" to listOf("Redox Reactions", "Electrolysis"),
        "Corrosion and Rusting" to listOf("Redox Reactions", "Metals and Non-metals: Properties"),
        "Solubility" to listOf("Solubility and Crystallization"),
        "Chemical Equilibrium" to listOf("Chemical Reactions and Rate"),
        "Electron Configuration and Periodic Trends" to listOf("Periodic Table and Periodicity", "Atomic Structure"),
        "Oxidation Numbers and Redox Balancing" to listOf("Redox Reactions"),
        "Electrolysis: Faraday Ideas (Introductory)" to listOf("Electrolysis"),
        "Metal Reactivity Series" to listOf("Metals and Non-metals: Properties", "Redox Reactions"),

        // ---- SS2 · Second Term ----
        "Chemical Reactions and Rate" to listOf("Chemical Combination"),
        "Collision Theory" to listOf("Chemical Reactions and Rate"),
        "Activation Energy" to listOf("Collision Theory"),
        "Sulphur and its Compounds" to listOf("Chemical Combination", "Acids"),
        "Sulphuric Acid and Contact Process" to listOf("Sulphur and its Compounds", "Chemical Reactions and Rate"),
        "Nitrogen and its Compounds" to listOf("Chemical Combination", "Acids"),
        "Renewable Energy and Recycling" to listOf("Recycling and Waste Management"),
        "Industrial Chemistry" to listOf("Chemical Equilibrium", "Chemical Reactions and Rate"),
        "Equilibrium and Le Chatelier Principle" to listOf("Chemical Equilibrium"),
        "Collision Theory and Rate Graphs" to listOf("Collision Theory", "Chemical Reactions and Rate"),
        "Ammonia and the Haber Process" to listOf("Nitrogen and its Compounds", "Chemical Equilibrium"),
        "Sulfur Dioxide and Environmental Effects" to listOf("Sulphur and its Compounds"),

        // ---- SS2 · Third Term ----
        "Water and Water Treatment" to listOf("Water and Hardness", "Separation Techniques"),
        "Hardness of Water" to listOf("Water and Hardness"),
        "Volumetric Analysis" to listOf("Mole Concept and Avogadro Constant", "Acids", "Bases and Salts"),
        "Titration" to listOf("Volumetric Analysis", "Bases and Salts"),
        "Heat of Neutralisation" to listOf("Titration", "Bases and Salts"),
        "Qualitative Analysis" to listOf("Acids", "Bases and Salts", "Chemical Combination"),
        "Practical Chemistry" to listOf("Titration", "Qualitative Analysis"),
        "Acid-base Titration Calculations" to listOf("Titration", "Mole Concept and Avogadro Constant"),
        "Qualitative Analysis: Common Ions" to listOf("Qualitative Analysis", "IUPAC Nomenclature"),
        "Water Purification and Chlorination" to listOf("Water and Water Treatment"),
        "Energy Changes in Reactions" to listOf("Chemical Combination", "Heat of Neutralisation"),

        // ---- SS3 · First Term ----
        "Alkanoic Acids" to listOf("Hydrocarbons", "Alkanes and Alkenes: Introductory Comparison"),
        "Esters and Esterification" to listOf("Alkanoic Acids"),
        "Organic Reactions" to listOf("Hydrocarbons", "Alkanes and Alkenes: Introductory Comparison"),
        "Amines and Amides" to listOf("Organic Reactions", "Nitrogen and its Compounds"),
        "Polymers" to listOf("Alkanes and Alkenes: Introductory Comparison", "Organic Reactions"),
        "Petrochemicals" to listOf("Crude Oil and Natural Gas", "Hydrocarbons"),
        "Environmental Chemistry" to listOf("Air Composition and Pollution", "Sulfur Dioxide and Environmental Effects"),
        "Functional Groups and Organic Naming" to listOf("Hydrocarbons", "IUPAC Nomenclature"),
        "Addition and Substitution Reactions" to listOf("Hydrocarbons", "Alkanes and Alkenes: Introductory Comparison"),
        "Esterification and Polymerisation" to listOf("Esters and Esterification", "Polymers"),
        "Crude Oil Fractions and Uses" to listOf("Crude Oil and Natural Gas"),

        // ---- SS3 · Second Term ----
        "Nuclear Chemistry" to listOf("Atomic Structure"),
        "Radioactivity" to listOf("Nuclear Chemistry"),
        "Nuclear Fission and Fusion" to listOf("Nuclear Chemistry", "Radioactivity"),
        "Organic Chemistry Revision" to listOf("Hydrocarbons", "Organic Reactions"),
        "Inorganic Chemistry Revision" to listOf("Periodic Table and Periodicity", "Metals and Non-metals: Properties"),
        "Chemical Calculations" to listOf("Mole Concept and Avogadro Constant", "Empirical and Molecular Formulae"),
        "Half-equations and Redox Cells" to listOf("Redox Reactions", "Electrochemical Cells"),
        "Radioactive Decay and Half-life" to listOf("Radioactivity", "Nuclear Chemistry"),
        "Organic Qualitative Tests" to listOf("Functional Groups and Organic Naming", "Qualitative Analysis"),
        "Percentage Yield and Atom Economy" to listOf("Chemical Calculations", "Mole Concept and Avogadro Constant"),

        // ---- SS3 · Third Term (revision / examination technique) ----
        "Mole and Stoichiometry Revision" to listOf("Chemical Calculations"),
        "Physical Chemistry Revision" to listOf("Chemical Equilibrium"),
        "Practical Chemistry Revision" to listOf("Practical Chemistry"),
        "WAEC-style Structured Calculations" to listOf("Chemical Calculations"),
        "Practical Planning and Variables" to listOf("Practical Chemistry")
    )

    /** The declared prerequisite titles for [title] (empty when it is a foundation topic). */
    fun forTitle(title: String): List<String> = byTitle[title].orEmpty()
}
