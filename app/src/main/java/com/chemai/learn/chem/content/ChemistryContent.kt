package com.chemai.learn.chem.content

/**
 * Offline educational content ported from the original ChemAI project:
 * glossary, lesson cards, curriculum outline, flashcards, the practice
 * question bank and worked reaction examples. Nothing here is invented;
 * every entry comes from the existing ChemAI data tables.
 */
object ChemistryContent {

    data class GlossaryTerm(val term: String, val definition: String)

    val glossary: List<GlossaryTerm> = listOf(
        GlossaryTerm("Atom", "The smallest unit of an element that retains its chemical identity."),
        GlossaryTerm("Molecule", "Two or more atoms chemically bonded together."),
        GlossaryTerm("Element", "A pure substance made of atoms with the same atomic number."),
        GlossaryTerm("Compound", "A substance formed when elements combine chemically in fixed proportions."),
        GlossaryTerm("Mixture", "A physical combination of substances that can usually be separated by physical methods."),
        GlossaryTerm("Ion", "An atom or group of atoms carrying a net electrical charge."),
        GlossaryTerm("Cation", "A positively charged ion."),
        GlossaryTerm("Anion", "A negatively charged ion."),
        GlossaryTerm("Isotope", "Atoms of the same element with the same atomic number but different neutron numbers."),
        GlossaryTerm("Atomic number", "The number of protons in the nucleus of an atom."),
        GlossaryTerm("Mass number", "The total number of protons and neutrons in an atom."),
        GlossaryTerm("Valency", "The combining capacity of an atom or ion in a compound."),
        GlossaryTerm("Oxidation", "Loss of electrons or increase in oxidation state in a redox process."),
        GlossaryTerm("Reduction", "Gain of electrons or decrease in oxidation state in a redox process."),
        GlossaryTerm("Redox", "A reaction involving oxidation and reduction occurring together."),
        GlossaryTerm("Catalyst", "A substance that changes reaction rate without being consumed overall."),
        GlossaryTerm("Enzyme", "A biological catalyst, usually a protein, that speeds up biochemical reactions."),
        GlossaryTerm("Molarity", "Moles of solute per litre of solution."),
        GlossaryTerm("Molality", "Moles of solute per kilogram of solvent."),
        GlossaryTerm("Mole", "The SI amount-of-substance unit, containing approximately 6.022×10²³ specified particles."),
        GlossaryTerm("Avogadro constant", "Approximately 6.022×10²³ particles per mole."),
        GlossaryTerm("Stoichiometry", "The quantitative relationship between reactants and products in a chemical reaction."),
        GlossaryTerm("Electrolysis", "Using electrical energy to drive a non-spontaneous chemical change."),
        GlossaryTerm("Electrolyte", "A substance whose aqueous solution or molten form conducts electricity through ions."),
        GlossaryTerm("Neutralisation", "A reaction in which an acid and base react, often producing salt and water."),
        GlossaryTerm("Acid", "A substance that donates protons in Brønsted–Lowry terms or increases H⁺ concentration in water."),
        GlossaryTerm("Base", "A proton acceptor or a substance that increases OH⁻ concentration in water."),
        GlossaryTerm("Alkali", "A soluble base that produces hydroxide ions in aqueous solution."),
        GlossaryTerm("pH", "A measure related to hydrogen-ion concentration; pH = −log₁₀[H⁺]."),
        GlossaryTerm("Buffer", "A solution that resists large changes in pH when small amounts of acid or base are added."),
        GlossaryTerm("Precipitate", "A solid formed from a solution during a chemical reaction."),
        GlossaryTerm("Solubility", "The maximum amount of a substance that dissolves under specified conditions."),
        GlossaryTerm("Saturated solution", "A solution containing the maximum dissolved solute at a given temperature."),
        GlossaryTerm("Unsaturated solution", "A solution that can dissolve more solute under the same conditions."),
        GlossaryTerm("Concentration", "The amount of solute present in a specified amount of solution or solvent."),
        GlossaryTerm("Molar mass", "The mass of one mole of a substance, usually expressed in g/mol."),
        GlossaryTerm("Empirical formula", "The simplest whole-number ratio of atoms in a compound."),
        GlossaryTerm("Molecular formula", "The actual number of each type of atom in a molecule."),
        GlossaryTerm("Valence electron", "An electron in the outermost occupied shell that can participate in bonding."),
        GlossaryTerm("Electronegativity", "A measure of how strongly an atom attracts bonding electrons."),
        GlossaryTerm("Ionic bond", "Electrostatic attraction between oppositely charged ions."),
        GlossaryTerm("Covalent bond", "A bond formed by sharing electron pairs between atoms."),
        GlossaryTerm("Metallic bond", "Attraction between positive metal ions and delocalized electrons."),
        GlossaryTerm("Hydrogen bond", "A strong intermolecular attraction involving hydrogen bonded to a highly electronegative atom."),
        GlossaryTerm("Intermolecular force", "An attraction between separate molecules or particles."),
        GlossaryTerm("Activation energy", "The minimum energy needed for reacting particles to reach the transition state."),
        GlossaryTerm("Collision theory", "The idea that particles must collide with sufficient energy and suitable orientation to react."),
        GlossaryTerm("Rate of reaction", "The change in concentration of a reactant or product per unit time."),
        GlossaryTerm("Chemical equilibrium", "A dynamic state where forward and reverse reaction rates are equal."),
        GlossaryTerm("Le Chatelier principle", "A system at equilibrium tends to oppose an imposed change in conditions."),
        GlossaryTerm("Endothermic", "Describes a process that absorbs heat from the surroundings."),
        GlossaryTerm("Exothermic", "Describes a process that releases heat to the surroundings."),
        GlossaryTerm("Allotrope", "A different structural form of the same element in the same physical state."),
        GlossaryTerm("Hydrocarbon", "A compound containing only carbon and hydrogen."),
        GlossaryTerm("Alkane", "A saturated hydrocarbon containing only single carbon-carbon bonds."),
        GlossaryTerm("Alkene", "An unsaturated hydrocarbon containing at least one carbon-carbon double bond."),
        GlossaryTerm("Alkyne", "An unsaturated hydrocarbon containing at least one carbon-carbon triple bond."),
        GlossaryTerm("Functional group", "An atom or group of atoms responsible for characteristic reactions of an organic compound."),
        GlossaryTerm("Homologous series", "A family of organic compounds with the same functional group and general formula, differing by CH₂ units."),
        GlossaryTerm("Isomerism", "The existence of compounds with the same molecular formula but different arrangements of atoms."),
        GlossaryTerm("Esterification", "A reaction between an alcohol and a carboxylic acid that forms an ester and water."),
        GlossaryTerm("Polymer", "A large molecule made from repeating smaller units called monomers."),
        GlossaryTerm("Monomer", "A small molecule that can join with others to form a polymer."),
        GlossaryTerm("Volumetric analysis", "Quantitative analysis using measured volumes, commonly titration."),
        GlossaryTerm("Titration", "A method for finding an unknown concentration by reacting it with a solution of known concentration."),
        GlossaryTerm("Indicator", "A substance that changes colour over a useful range, often used to detect an endpoint."),
        GlossaryTerm("Standard solution", "A solution whose concentration is accurately known."),
        GlossaryTerm("Qualitative analysis", "Analysis used to identify substances or ions rather than measure their amounts."),
        GlossaryTerm("Quantitative analysis", "Analysis used to determine how much of a substance is present."),
        GlossaryTerm("Diffusion", "Net movement of particles from higher concentration to lower concentration."),
        GlossaryTerm("Osmosis", "Movement of solvent molecules through a selectively permeable membrane from lower solute concentration to higher solute concentration."),
        GlossaryTerm("Corrosion", "Gradual chemical or electrochemical deterioration of a material, especially metals."),
        GlossaryTerm("Rusting", "Corrosion of iron involving oxygen and water, producing hydrated iron compounds."),
        GlossaryTerm("Hard water", "Water containing dissolved calcium or magnesium ions that makes soap lather less easily."),
        GlossaryTerm("Distillation", "Separation based mainly on differences in boiling points."),
        GlossaryTerm("Chromatography", "Separation based on different movement of substances between stationary and mobile phases."),
        GlossaryTerm("Sublimation", "Direct change from solid to gas without passing through the liquid state."),
        GlossaryTerm("Solute", "The substance dissolved in a solution."),
        GlossaryTerm("Solvent", "The substance that dissolves a solute to form a solution."),
        GlossaryTerm("Density", "Mass per unit volume."),
        GlossaryTerm("Specific heat capacity", "Heat required to raise the temperature of one kilogram of a substance by one kelvin."),
        GlossaryTerm("Half-life", "Time required for half of a radioactive sample or other decaying quantity to disappear."),
        GlossaryTerm("Radioactivity", "Spontaneous emission of radiation from unstable atomic nuclei."),
        GlossaryTerm("Nuclear fission", "Splitting of a heavy nucleus into smaller nuclei with energy release."),
        GlossaryTerm("Nuclear fusion", "Combining light nuclei to form a heavier nucleus, releasing energy under suitable conditions."),
    )

    data class Lesson(val title: String, val explanation: String, val workedExample: String)

    val lessons: List<Lesson> = listOf(
        Lesson("Balancing equations", "Atoms are conserved. Count each element on both sides, change coefficients only, recount, and reduce to the smallest whole-number ratio. Never change subscripts: that changes the substance.", "H₂ + O₂ → H₂O: place 2 before H₂O to balance oxygen, then 2 before H₂ to balance hydrogen. Result: 2H₂ + O₂ → 2H₂O."),
        Lesson("Moles", "One mole contains about 6.022 × 10²³ particles. Molar mass is the mass of one mole in g/mol. Add each atomic mass multiplied by its subscript.", "H₂O = 2(1.008) + 16.00 = 18.016 g/mol. For 36.0 g, n = m/M = 36.0/18.016 ≈ 2.00 mol. Keep units and round at the end."),
        Lesson("Acids and pH", "At 25 °C, pH below 7 is acidic, 7 neutral, and above 7 basic for typical dilute aqueous solutions. pH = −log₁₀[H⁺]. One pH unit means a tenfold concentration change.", "If [H⁺] = 1.0 × 10⁻³ mol/L, pH = 3. Never taste chemicals to identify them."),
        Lesson("Ions and formulae", "Atoms form ions by losing or gaining electrons. Metals commonly form cations, non-metals anions. An ionic formula has total charge zero.", "Calcium is Ca²⁺ and chloride is Cl⁻. Two chloride ions balance one calcium ion: CaCl₂. Use brackets for repeated polyatomic ions, e.g. Ca(OH)₂."),
        Lesson("Reaction types", "Synthesis combines reactants; decomposition breaks a compound apart; displacement replaces an element; double displacement exchanges ions; combustion often involves oxygen. Conditions affect products.", "Zn + 2HCl → ZnCl₂ + H₂ is single displacement: zinc replaces hydrogen. HCl + NaOH → NaCl + H₂O is neutralisation."),
        Lesson("Redox", "Oxidation is loss of electrons and reduction is gain (OIL RIG). Oxidation states help track electron transfer; oxidation and reduction occur together.", "Mg + Cl₂ → MgCl₂: Mg changes 0 to +2 and loses electrons; chlorine changes 0 to −1 and gains electrons."),
    )

    data class Flashcard(val question: String, val answer: String)

    val flashcards: List<Flashcard> = listOf(
        Flashcard("What is the conservation of mass?", "In a closed system, total mass remains constant during a chemical reaction."),
        Flashcard("What is a coefficient?", "A number placed before a formula; it multiplies every atom in that formula."),
        Flashcard("What must never be changed when balancing?", "Subscripts in chemical formulae, because that changes the substance."),
        Flashcard("What is the mole formula from mass?", "Amount in moles n = mass m ÷ molar mass M."),
        Flashcard("What is Avogadro’s constant?", "Approximately 6.022 × 10²³ entities per mole."),
        Flashcard("What is oxidation?", "Loss of electrons; oxidation state usually increases."),
        Flashcard("What is reduction?", "Gain of electrons; oxidation state usually decreases."),
        Flashcard("What is an acid in Brønsted–Lowry theory?", "A proton (H⁺) donor."),
        Flashcard("What does a catalyst do?", "Increases reaction rate by providing a pathway with lower activation energy; it is regenerated overall."),
        Flashcard("What is an electrolyte?", "A substance whose mobile ions allow its molten or aqueous form to conduct electricity."),
        Flashcard("What is empirical formula?", "The simplest whole-number ratio of atoms in a compound."),
        Flashcard("What does a limiting reactant do?", "It is consumed first and determines the maximum theoretical amount of product."),
    )

    data class QuizQuestion(
        val topic: String,
        val question: String,
        val options: List<String>,
        val correctIndex: Int,
        val explanation: String
    )

    val quizBank: List<QuizQuestion> = listOf(
        QuizQuestion("Atoms", "Which particle is negatively charged?", listOf("Electron", "Proton", "Neutron", "Nucleus"), 0, "Electrons are negative."),
        QuizQuestion("Atoms", "Atomic number equals the number of…", listOf("Neutrons", "Protons", "Shells", "Nucleons"), 1, "Atomic number is the number of protons."),
        QuizQuestion("Balancing", "Which equation balances hydrogen and oxygen to form water?", listOf("H₂ + O₂ → H₂O", "2H₂ + O₂ → 2H₂O", "H₂ + 2O₂ → H₂O", "2H₂ + 2O₂ → H₂O"), 1, "There are four H atoms and two O atoms on each side."),
        QuizQuestion("Balancing", "When balancing equations, change…", listOf("Subscripts", "Element symbols", "Coefficients", "Product identities"), 2, "Change coefficients, not subscripts."),
        QuizQuestion("Reactions", "CaCO₃ → CaO + CO₂ is…", listOf("Synthesis", "Decomposition", "Neutralisation", "Displacement"), 1, "One compound breaks into simpler products."),
        QuizQuestion("Moles", "One mole contains about…", listOf("6.022 × 10²³ particles", "3 × 10⁸ particles", "9.81 particles", "100 particles"), 0, "Avogadro’s constant is about 6.022 × 10²³ mol⁻¹."),
        QuizQuestion("Ions", "The usual charge on sodium ion is…", listOf("−1", "+1", "+2", "0"), 1, "Sodium loses one electron to form Na⁺."),
        QuizQuestion("Acids & bases", "A solution of pH 3 is…", listOf("Acidic", "Neutral", "Alkaline", "Pure water"), 0, "A pH below 7 is acidic."),
        QuizQuestion("Stoichiometry", "In 2H₂ + O₂ → 2H₂O, H₂:O₂ mole ratio is…", listOf("1:2", "2:1", "1:1", "2:3"), 1, "Use the coefficients: two moles of H₂ per one mole of O₂."),
        QuizQuestion("Definitions", "A catalyst speeds a reaction by…", listOf("Being used up", "Lowering activation energy", "Adding product mass", "Changing elements"), 1, "A catalyst provides a lower-activation-energy pathway."),
    )

    data class ReactionExample(val unbalanced: String, val balanced: String, val type: String)

    val reactions: List<ReactionExample> = listOf(
        ReactionExample("H2 + O2 → H2O", "2H2 + O2 → 2H2O", "Synthesis"),
        ReactionExample("Fe + O2 → Fe2O3", "4Fe + 3O2 → 2Fe2O3", "Synthesis"),
        ReactionExample("Al + O2 → Al2O3", "4Al + 3O2 → 2Al2O3", "Synthesis"),
        ReactionExample("Na + Cl2 → NaCl", "2Na + Cl2 → 2NaCl", "Synthesis"),
        ReactionExample("CaCO3 → CaO + CO2", "CaCO3 → CaO + CO2", "Decomposition"),
        ReactionExample("KClO3 → KCl + O2", "2KClO3 → 2KCl + 3O2", "Decomposition"),
        ReactionExample("Zn + HCl → ZnCl2 + H2", "Zn + 2HCl → ZnCl2 + H2", "Single displacement"),
        ReactionExample("Mg + HCl → MgCl2 + H2", "Mg + 2HCl → MgCl2 + H2", "Single displacement"),
        ReactionExample("HCl + NaOH → NaCl + H2O", "HCl + NaOH → NaCl + H2O", "Neutralisation"),
        ReactionExample("AgNO3 + NaCl → AgCl + NaNO3", "AgNO3 + NaCl → AgCl + NaNO3", "Double displacement"),
    )

    data class CurriculumLevel(val level: String, val terms: List<Pair<String, List<String>>>)

    val curriculum: List<CurriculumLevel> = listOf(
        CurriculumLevel("SS1", listOf(
            "First Term" to listOf("Introduction to Chemistry", "Chemical Industries", "Particulate Nature of Matter", "Symbols, Formulae and Equations", "Chemical Combination", "States of Matter", "Atomic Structure", "Periodic Table Basics", "Chemical Bonding", "IUPAC Nomenclature", "Revision and Examination"),
            "Second Term" to listOf("Gas Laws", "Mole Concept and Avogadro Constant", "Separation Techniques", "Acids", "Bases and Salts", "pH and Indicators", "Water and Hardness", "Solubility and Crystallization", "Revision and Examination"),
            "Third Term" to listOf("Carbon and its Compounds", "Allotropes of Carbon", "Coal and Coke", "Carbon Oxides and Carbonates", "Hydrocarbons", "Crude Oil and Natural Gas", "Chemical Industries", "Fertilizers and Plastics", "Metallurgy", "Revision and Examination"),
        )),
        CurriculumLevel("SS2", listOf(
            "First Term" to listOf("Periodic Table and Periodicity", "Acids", "Bases and Alkalis", "Redox Reactions", "Electrolysis", "Electrochemical Cells", "Corrosion and Rusting", "Solubility", "Chemical Equilibrium", "Revision and Examination"),
            "Second Term" to listOf("Chemical Reactions and Rate", "Collision Theory", "Activation Energy", "Sulphur and its Compounds", "Sulphuric Acid and Contact Process", "Nitrogen and its Compounds", "Renewable Energy and Recycling", "Industrial Chemistry", "Revision and Examination"),
            "Third Term" to listOf("Water and Water Treatment", "Hardness of Water", "Volumetric Analysis", "Titration", "Heat of Neutralisation", "Qualitative Analysis", "Practical Chemistry", "Revision and Examination"),
        )),
        CurriculumLevel("SS3", listOf(
            "First Term" to listOf("Alkanoic Acids", "Esters and Esterification", "Organic Reactions", "Amines and Amides", "Polymers", "Petrochemicals", "Environmental Chemistry", "Industrial Chemistry", "Revision and Examination"),
            "Second Term" to listOf("Nuclear Chemistry", "Radioactivity", "Nuclear Fission and Fusion", "Organic Chemistry Revision", "Inorganic Chemistry Revision", "Chemical Calculations", "Practical Chemistry", "Qualitative Analysis", "Volumetric Analysis", "Revision and Examination"),
            "Third Term" to listOf("Comprehensive WAEC/NECO Chemistry Revision", "Mole and Stoichiometry Revision", "Organic Chemistry Revision", "Inorganic Chemistry Revision", "Physical Chemistry Revision", "Practical Chemistry Revision", "Past Question Strategy", "Mock Examination"),
        )),
    )

}
