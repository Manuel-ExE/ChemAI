package com.chemai.learn.chem.content.curriculum

/**
 * Topic-specific lessons for SS3 Third Term, one entry per syllabus topic.
 * Keys follow the stable `"<LEVEL>|<Term>|<Title>"` form used by [TopicLessons].
 * Each entry carries its own subtopics, objectives, definitions, formulas,
 * worked examples, misconceptions, exam tips, practice items and original
 * introduction / explanation, so no two lessons are duplicated.
 */
internal object TopicLessonsSS3T3 {

    val all: Map<String, LessonTemplate> = mapOf(

        "SS3|Third Term|Comprehensive WAEC/NECO Chemistry Revision" to LessonTemplate(
            subtopics = listOf(
                "Overview of the whole SS1–SS3 syllabus",
                "Key definitions with their exact wording",
                "Formulae, equations and constants to memorise",
                "Common calculation types revisited",
                "Linking physical, inorganic and organic chemistry"
            ),
            objectives = listOf(
                "Recall the main topics examined across SS1 to SS3 chemistry",
                "State key definitions with the wording examiners expect",
                "Select the correct formula for a given calculation",
                "Connect ideas from different branches of chemistry in one answer"
            ),
            definitions = listOf(
                "Mole" to "The amount of substance that contains as many elementary entities as there are atoms in 12 g of carbon-12.",
                "Relative atomic mass" to "The average mass of the atoms of an element compared with one-twelfth the mass of an atom of carbon-12.",
                "Avogadro constant" to "The number of particles in one mole of a substance, equal to 6.02 × 10²³ mol⁻¹.",
                "Molar volume" to "The volume occupied by one mole of any gas at s.t.p., equal to 22.4 dm³."
            ),
            formulas = listOf(
                "Number of moles" to "n = mass ÷ molar mass",
                "Concentration" to "c = n ÷ V (in mol/dm³)",
                "Moles of gas at s.t.p." to "n = V ÷ 22.4"
            ),
            workedExamples = listOf(
                we(
                    "Moles from mass",
                    "Calculate the number of moles in 8 g of oxygen gas, O₂ (O = 16).",
                    listOf(
                        "Molar mass of O₂ = 2 × 16 = 32 g/mol.",
                        "Use n = mass ÷ molar mass = 8 ÷ 32.",
                        "n = 0.25 mol.",
                        "So 8 g of oxygen gas contains 0.25 mol."
                    )
                )
            ),
            misconceptions = listOf(
                "Relying on memorised answers instead of applying a method to unfamiliar questions.",
                "Mixing up units, for example using grams where moles or dm³ are required.",
                "Studying branches of chemistry in isolation and failing to link related topics."
            ),
            examTips = listOf(
                "Make a one-page summary of definitions and formulae for last-minute revision.",
                "Practise deriving a quantity step by step rather than guessing the answer.",
                "Always write the formula before substituting numbers into a calculation."
            ),
            practice = listOf(
                pq("The number of particles in one mole of a substance is given by", listOf("the mass number", "Avogadro constant", "molar volume", "relative atomic mass"), 1, "One mole contains the Avogadro constant of particles, 6.02 × 10²³."),
                pq("How many moles are present in 44 g of carbon dioxide, CO₂ (C = 12, O = 16)?", listOf("0.5 mol", "1.0 mol", "2.0 mol", "44 mol"), 1, "Molar mass of CO₂ = 44 g/mol, so 44 g = 1.0 mol."),
                pq("At s.t.p., 1 mole of any gas occupies", listOf("11.2 dm³", "22.4 dm³", "24 dm³", "44.8 dm³"), 1, "The molar volume of a gas at s.t.p. is 22.4 dm³."),
                pq("The best way to revise for chemistry is to", listOf("memorise past answers", "practise applying methods to new questions", "read only organic chemistry", "skip calculations"), 1, "Applying general methods prepares you for unfamiliar questions.")
            ),
            introduction = "This lesson gathers the whole SS3 chemistry syllabus into one revision map, so you can see how the separate topics fit together before the examination. Use it as a checklist of the definitions, formulae and skills you must be able to recall.",
            detailedExplanation = "A good revision of chemistry starts with the three branches and the ways they connect. Physical chemistry supplies the ideas of the mole, energetics and rates that reappear in every other topic. In inorganic chemistry you revisit the periodic trends, extraction of metals, and the reactions of acids, bases and salts. Organic chemistry builds on functional groups and their reactions. Across all of them the same skills are examined again and again: stating definitions accurately, balancing equations, and choosing the right formula for a calculation. The most efficient revision combines short recall of facts with plenty of worked practice, because marks are usually lost through careless methods rather than lack of knowledge. Finish by linking topics together, for example showing how the mole is used in both titration and gas-volume problems."
        ),

        "SS3|Third Term|Mole and Stoichiometry Revision" to LessonTemplate(
            subtopics = listOf(
                "The mole and Avogadro's number",
                "Relative atomic and molecular mass",
                "Reacting masses and the mole ratio",
                "Limiting reactants and percentage yield",
                "Concentration and solution stoichiometry"
            ),
            objectives = listOf(
                "Define the mole and relate it to mass, particles and volume",
                "Use a balanced equation to work out reacting masses",
                "Identify the limiting reactant in a reaction",
                "Calculate concentration, moles and volume in solution problems"
            ),
            definitions = listOf(
                "Mole" to "The amount of substance containing the Avogadro number of particles, 6.02 × 10²³.",
                "Molar mass" to "The mass of one mole of a substance in grams, numerically equal to its relative molecular mass.",
                "Limiting reactant" to "The reactant that is used up first and so limits the amount of product formed.",
                "Percentage yield" to "The actual mass of product obtained expressed as a percentage of the theoretical mass."
            ),
            formulas = listOf(
                "Moles from mass" to "n = m ÷ M",
                "Moles of gas at s.t.p." to "n = V ÷ 22.4",
                "Concentration" to "c = n ÷ V",
                "Percentage yield" to "(actual ÷ theoretical) × 100%"
            ),
            workedExamples = listOf(
                we(
                    "Reacting mass from an equation",
                    "What mass of water is formed when 4 g of hydrogen reacts completely with oxygen? (H = 1, O = 16)",
                    listOf(
                        "Write the balanced equation: 2H₂ + O₂ → 2H₂O.",
                        "Moles of H₂ = mass ÷ molar mass = 4 ÷ 2 = 2 mol.",
                        "From the equation, 2 mol H₂ gives 2 mol H₂O.",
                        "Mass of water = moles × molar mass = 2 × 18 = 36 g."
                    )
                )
            ),
            misconceptions = listOf(
                "Using the mass ratio instead of the mole ratio from the balanced equation.",
                "Forgetting to balance the equation before reading off the mole ratio.",
                "Treating the reactant in excess as the limiting reactant."
            ),
            examTips = listOf(
                "Always balance the equation and note the mole ratio before doing arithmetic.",
                "Check whether the question gives mass, volume or concentration and choose the matching formula.",
                "In limiting-reactant questions, test the moles of each reactant against the ratio."
            ),
            practice = listOf(
                pq("How many moles are in 5.6 dm³ of a gas at s.t.p.?", listOf("0.125 mol", "0.25 mol", "0.5 mol", "4 mol"), 1, "n = 5.6 ÷ 22.4 = 0.25 mol."),
                pq("The molar mass of water, H₂O, is (H = 1, O = 16)", listOf("16 g/mol", "17 g/mol", "18 g/mol", "20 g/mol"), 2, "2 × 1 + 16 = 18 g/mol."),
                pq("In a reaction, the reactant that is used up first is called the", listOf("excess reactant", "limiting reactant", "catalyst", "product"), 1, "The limiting reactant runs out first and limits the product."),
                pq("If the theoretical yield is 20 g and the actual yield is 15 g, the percentage yield is", listOf("60%", "75%", "80%", "133%"), 1, "(15 ÷ 20) × 100% = 75%.")
            ),
            introduction = "Stoichiometry is the arithmetic of chemistry: it lets you predict how much product a reaction will give from a known amount of reactant. Master the mole and every other calculation becomes a matter of choosing the right steps.",
            detailedExplanation = "The mole is the bridge between the invisible world of particles and the measurable world of grams, dm³ and concentrations. One mole of any substance contains 6.02 × 10²³ particles, and its mass in grams equals its relative molecular mass. A balanced equation gives the mole ratio in which substances react, and this ratio is the key to all stoichiometric problems. To find a reacting mass you first convert the given quantity to moles, apply the mole ratio, then convert back to the required unit. When two amounts of reactant are given you must decide which is limiting, because that reactant controls how much product can form. Percentage yield compares the mass actually obtained with the mass predicted by the equation, showing how much was lost to incomplete reaction or handling. Concentration problems follow the same logic, using c = n ÷ V to link moles to volume of solution."
        ),

        "SS3|Third Term|Organic Chemistry Revision" to LessonTemplate(
            subtopics = listOf(
                "Homologous series and functional groups",
                "Naming organic compounds (IUPAC)",
                "Structural isomerism",
                "Reactions of alkanes, alkenes and alcohols",
                "Carboxylic acids, esters and polymers"
            ),
            objectives = listOf(
                "Identify the functional group in an organic compound",
                "Name and draw simple organic structures",
                "Distinguish members of different homologous series",
                "Predict the reactions of a given functional group"
            ),
            definitions = listOf(
                "Homologous series" to "A family of organic compounds with the same functional group, similar chemical properties and a gradual change in physical properties.",
                "Functional group" to "An atom or group of atoms that gives a compound its characteristic chemical reactions.",
                "Isomers" to "Compounds with the same molecular formula but different arrangements of atoms.",
                "Addition polymer" to "A large molecule formed when many small alkene units join together without losing any atom."
            ),
            formulas = listOf(
                "Alkane" to "CnH2n+2",
                "Alkene" to "CnH2n",
                "Alkanol" to "CnH2n+1OH",
                "Alkanoic acid" to "CnH2n+1COOH"
            ),
            workedExamples = listOf(
                we(
                    "Naming an alkane",
                    "Give the IUPAC name of the compound CH₃CH₂CH₃.",
                    listOf(
                        "Count the carbon atoms in the longest chain: three carbons.",
                        "The stem for three carbons is 'prop'.",
                        "All the bonds are single, so the compound is an alkane.",
                        "Combining the stem and suffix gives propane."
                    )
                )
            ),
            misconceptions = listOf(
                "Believing all organic compounds burn with the same ease — alkenes are more reactive than alkanes.",
                "Confusing structural isomers with different compounds of different formulae.",
                "Thinking an alcohol reacts like an acid simply because it contains an OH group."
            ),
            examTips = listOf(
                "Identify the functional group first; it determines the whole chemistry of the compound.",
                "Count the longest carbon chain before naming to get the correct stem.",
                "Show the reagents and conditions when writing organic reaction equations."
            ),
            practice = listOf(
                pq("The general formula of the alkenes is", listOf("CnH2n+2", "CnH2n", "CnH2n+1OH", "CnH2n+1COOH"), 1, "Alkenes have the general formula CnH2n."),
                pq("The functional group of an alkanol is", listOf("−COOH", "−OH", "−CHO", "C=C"), 1, "Alcohols (alkanols) contain the hydroxyl group, −OH."),
                pq("Compounds with the same molecular formula but different structures are", listOf("isotopes", "isomers", "homologues", "allotropes"), 1, "Isomers share a molecular formula but differ in arrangement."),
                pq("Ethene is used to make poly(ethene) by", listOf("condensation", "addition polymerisation", "hydrolysis", "esterification"), 1, "Alkene units join together by addition polymerisation.")
            ),
            introduction = "Organic chemistry is the chemistry of carbon compounds, and a handful of functional groups control nearly all of their reactions. Learning to spot those groups is the fastest way to make sense of a huge range of substances.",
            detailedExplanation = "Organic compounds are arranged into homologous series, families that share a functional group and a general formula but differ by one CH₂ unit. Alkanes contain only single bonds and are relatively unreactive, while alkenes contain a carbon-carbon double bond that makes them undergo addition reactions. Alkanols carry the hydroxyl group and can be oxidised to aldehydes, acids or ketones depending on their structure. Alkanoic acids contain the carboxyl group and react with alcohols to form sweet-smelling esters. Isomerism explains why compounds with the same formula can behave differently, and it is a favourite examining point. Addition polymers are formed when many alkene units join together, giving materials such as poly(ethene) used in bags and bottles. Naming follows the IUPAC system of stem plus suffix, so a correct structure reveals a correct name."
        ),

        "SS3|Third Term|Inorganic Chemistry Revision" to LessonTemplate(
            subtopics = listOf(
                "Periodic trends across periods and down groups",
                "Reactions of acids, bases and salts",
                "Oxidation and reduction in inorganic systems",
                "Metal extraction and the reactivity series",
                "Solubility rules and salt preparation"
            ),
            objectives = listOf(
                "Describe the trends in atomic radius, ionisation and reactivity",
                "Predict the products of acid-base and displacement reactions",
                "Identify the oxidising and reducing agents in a reaction",
                "Explain how a metal is extracted from its ore"
            ),
            definitions = listOf(
                "Oxidation" to "A loss of electrons, or an increase in oxidation number.",
                "Reduction" to "A gain of electrons, or a decrease in oxidation number.",
                "Displacement reaction" to "A reaction in which a more reactive element replaces a less reactive one from its compound.",
                "Amphoteric oxide" to "An oxide that reacts with both acids and bases, such as aluminium oxide."
            ),
            formulas = listOf(
                "Neutralisation" to "acid + base → salt + water",
                "Acid + carbonate" to "acid + carbonate → salt + water + carbon dioxide",
                "Displacement" to "A + BC → AC + B (A more reactive than B)"
            ),
            workedExamples = listOf(
                we(
                    "Displacement in the reactivity series",
                    "Will zinc displace copper from copper(II) sulphate solution? Explain.",
                    listOf(
                        "From the reactivity series, zinc is above copper.",
                        "A more reactive metal can displace a less reactive metal from its salt.",
                        "Zinc is more reactive than copper, so it can displace it.",
                        "The equation is Zn + CuSO₄ → ZnSO₄ + Cu."
                    )
                )
            ),
            misconceptions = listOf(
                "Assuming all metal oxides are basic and ignoring amphoteric oxides.",
                "Mixing up oxidation and reduction in electron-transfer terms.",
                "Thinking the most abundant ore is always the easiest to extract."
            ),
            examTips = listOf(
                "Use the reactivity series to decide whether a displacement reaction will occur.",
                "Apply the OIL RIG rule (oxidation is loss, reduction is gain) to electron questions.",
                "State the state symbols and balance ionic equations carefully."
            ),
            practice = listOf(
                pq("Aluminium oxide is described as amphoteric because it reacts with", listOf("water only", "both acids and bases", "bases only", "oxygen"), 1, "Amphoteric oxides react with both acids and bases."),
                pq("In the change Fe²⁺ → Fe³⁺ + e⁻, iron is", listOf("reduced", "oxidised", "neutralised", "displaced"), 1, "Loss of an electron is oxidation."),
                pq("Which metal is extracted by electrolysis of its molten chloride?", listOf("copper", "iron", "sodium", "zinc"), 2, "Sodium is too reactive for carbon reduction, so electrolysis is used."),
                pq("A more reactive metal will displace a less reactive metal from", listOf("water only", "its ore only", "a solution of its salt", "the atmosphere"), 2, "Displacement occurs from a solution of the less reactive metal's salt.")
            ),
            introduction = "Inorganic chemistry covers the elements and their compounds, with periodic trends and the reactivity series providing the rules that predict their behaviour. Revision here is mostly about applying those rules confidently.",
            detailedExplanation = "The periodic table organises the elements so that trends in atomic radius, ionisation energy and reactivity can be predicted. Moving across a period, atoms become smaller and more electronegative; moving down a group, atoms become larger and metallic character increases. The reactivity series ranks metals so that we can forecast displacement reactions and choose an extraction method, from carbon reduction for moderately reactive metals to electrolysis for the most reactive. Acids, bases and salts react in predictable ways, and the solubility rules help decide whether a precipitate will form. Oxidation and reduction can be traced through electron transfer, using the idea that oxidation is loss and reduction is gain. Qualitative analysis uses characteristic reactions and colours to identify cations and anions, which is closely tied to these inorganic principles."
        ),

        "SS3|Third Term|Physical Chemistry Revision" to LessonTemplate(
            subtopics = listOf(
                "States of matter and the kinetic theory",
                "Energetics and enthalpy changes",
                "Rates of reaction and collision theory",
                "Chemical equilibrium and Le Chatelier's principle",
                "Electrochemistry and electrolysis"
            ),
            objectives = listOf(
                "Explain the states of matter using the kinetic theory",
                "Distinguish exothermic from endothermic changes",
                "Describe the factors that affect the rate of a reaction",
                "Predict the effect of changing conditions on an equilibrium system"
            ),
            definitions = listOf(
                "Exothermic reaction" to "A reaction that releases heat to the surroundings, giving a negative enthalpy change.",
                "Activation energy" to "The minimum energy that colliding particles must have for a reaction to occur.",
                "Dynamic equilibrium" to "A state in a reversible reaction where the rates of the forward and reverse reactions are equal and concentrations stay constant.",
                "Electrolysis" to "The breaking down of a compound in solution or molten state by passing an electric current through it."
            ),
            formulas = listOf(
                "Enthalpy change" to "ΔH = energy of products − energy of reactants",
                "Rate of reaction" to "rate = change in concentration ÷ time",
                "Faraday's first law" to "mass deposited ∝ charge passed"
            ),
            workedExamples = listOf(
                we(
                    "Effect of temperature on equilibrium",
                    "The forward reaction N₂ + 3H₂ ⇌ 2NH₃ is exothermic. What happens to the yield of ammonia if the temperature is increased?",
                    listOf(
                        "The forward reaction is exothermic, so it releases heat.",
                        "According to Le Chatelier's principle, the system opposes the change.",
                        "Increasing the temperature favours the endothermic (backward) direction.",
                        "So the yield of ammonia decreases as the temperature rises."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a reaction stops completely at equilibrium rather than continuing in both directions.",
                "Believing a catalyst increases the yield of a reversible reaction.",
                "Assuming energy is destroyed in an exothermic reaction."
            ),
            examTips = listOf(
                "Define terms such as activation energy and dynamic equilibrium precisely.",
                "Use collision theory to explain rate changes in terms of frequency and energy of collisions.",
                "Apply Le Chatelier's principle systematically: state the change, then the shift."
            ),
            practice = listOf(
                pq("A reaction that releases heat to the surroundings is", listOf("endothermic", "exothermic", "reversible", "catalytic"), 1, "Exothermic reactions release heat to the surroundings."),
                pq("A catalyst increases the rate of a reaction by", listOf("raising the temperature", "lowering the activation energy", "increasing the yield", "changing the equilibrium constant"), 1, "A catalyst provides an alternative path with lower activation energy."),
                pq("At dynamic equilibrium the rate of the forward reaction is", listOf("zero", "greater than the reverse", "equal to the reverse", "always decreasing"), 2, "At equilibrium the two rates are equal."),
                pq("Increasing the pressure on 2NO₂ ⇌ N₂O₄ (forward uses fewer gas moles) will", listOf("shift the equilibrium left", "shift the equilibrium right", "have no effect", "stop the reaction"), 1, "Higher pressure favours the side with fewer gas moles.")
            ),
            introduction = "Physical chemistry explains why reactions happen, how fast they go and how far they proceed. Its ideas of energy, rate and equilibrium underpin every other branch.",
            detailedExplanation = "The kinetic theory describes solids, liquids and gases in terms of the energy and arrangement of their particles, and it explains changes of state and diffusion. Energetics deals with the heat given out or taken in during reactions: exothermic changes release energy while endothermic changes absorb it, with the overall change measured as enthalpy. Rates of reaction depend on how often particles collide with enough energy, so temperature, concentration, surface area and catalysts all matter. Reversible reactions settle into dynamic equilibrium, a balance that Le Chatelier's principle allows us to predict when conditions change. Electrochemistry links these ideas to electricity, using electrolysis to decompose compounds and cells to generate current. Together these topics explain both natural processes and industrial choices, such as the compromise conditions used to make ammonia."
        ),

        "SS3|Third Term|Practical Chemistry Revision" to LessonTemplate(
            subtopics = listOf(
                "Safe handling and apparatus recognition",
                "Separating techniques: filtration, distillation, chromatography",
                "Standard solutions and titration",
                "Qualitative tests for cations, anions and gases",
                "Recording observations and drawing conclusions"
            ),
            objectives = listOf(
                "Select the correct apparatus for a given task",
                "Describe the method for a separation or a titration",
                "Recall the tests used to identify common ions and gases",
                "Write accurate observations and conclusions"
            ),
            definitions = listOf(
                "Titration" to "A volumetric method of finding an unknown concentration by adding a standard solution until the reaction is complete.",
                "Standard solution" to "A solution whose concentration is accurately known.",
                "End point" to "The point in a titration at which the indicator changes colour, showing the reaction is complete.",
                "Chromatography" to "A separation technique in which components move at different rates through a stationary phase."
            ),
            formulas = listOf(
                "Titration relation" to "cA·VA ÷ a = cB·VB ÷ b",
                "Filtration" to "separates an insoluble solid from a liquid",
                "Concentration" to "c = n ÷ V"
            ),
            workedExamples = listOf(
                we(
                    "Titration calculation",
                    "25.0 cm³ of 0.10 mol/dm³ NaOH is neutralised by 20.0 cm³ of HCl. Find the concentration of the acid.",
                    listOf(
                        "Write the equation: NaOH + HCl → NaCl + H₂O, so the ratio is 1:1.",
                        "Moles of NaOH = c × V = 0.10 × (25.0 ÷ 1000) = 0.0025 mol.",
                        "From the 1:1 ratio, moles of HCl = 0.0025 mol.",
                        "Concentration of HCl = n ÷ V = 0.0025 ÷ 0.0200 = 0.125 mol/dm³."
                    )
                )
            ),
            misconceptions = listOf(
                "Choosing an indicator that changes colour far from the true end point.",
                "Forgetting to convert cm³ to dm³ before using concentration values.",
                "Assuming a white precipitate identifies a single ion on its own."
            ),
            examTips = listOf(
                "State observations precisely, such as 'white precipitate' or 'colourless gas turns limewater milky'.",
                "Include the apparatus and a brief method when describing a preparation.",
                "Always show a titration calculation in clearly labelled steps."
            ),
            practice = listOf(
                pq("Which technique is used to recover a soluble salt from its solution?", listOf("filtration", "evaporation and crystallisation", "chromatography", "decantation"), 1, "Evaporation and crystallisation recover a soluble solid from solution."),
                pq("The point at which the indicator changes colour in a titration is the", listOf("equivalence point", "end point", "boiling point", "melting point"), 1, "The indicator change marks the end point of the titration."),
                pq("A gas that turns limewater milky is", listOf("oxygen", "hydrogen", "carbon dioxide", "ammonia"), 2, "Carbon dioxide turns limewater milky."),
                pq("To test for SO₄²⁻ ions you add dilute acid and then", listOf("silver nitrate", "barium chloride", "sodium hydroxide", "litmus"), 1, "Barium chloride gives a white precipitate of barium sulphate.")
            ),
            introduction = "Practical chemistry is assessed on your ability to choose the right technique, observe carefully and reason towards an identification or a quantity. Solid method and precise language earn marks as much as the result itself.",
            detailedExplanation = "Practical work in chemistry draws on a small set of techniques applied again and again. Separations use differences in solubility, boiling point or adsorption, so filtration removes insoluble solids, distillation separates liquids by boiling point, and chromatography separates dissolved substances by how strongly they are held on the stationary phase. Preparing a standard solution requires accurate weighing, dissolving and making up to the mark in a volumetric flask. Titration then allows an unknown concentration to be found by adding a standard solution to an indicator end point. Qualitative analysis relies on characteristic tests: sodium hydroxide solution for cations, dilute acid with barium or silver salts for anions, and simple tests such as limewater for gases. Success depends on careful observation, honest recording and clear conclusions, because marks are given for what you report, not what you intended."
        ),

        "SS3|Third Term|Past Question Strategy" to LessonTemplate(
            subtopics = listOf(
                "Reading the question and its command words",
                "Allocating time according to marks",
                "Spotting recurring question patterns",
                "Using past questions as learning, not copying",
                "Reviewing and learning from mistakes"
            ),
            objectives = listOf(
                "Interpret command words such as state, explain and calculate",
                "Budget time according to the marks available",
                "Recognise common question types and their standard methods",
                "Use mistakes in past questions to direct further revision"
            ),
            definitions = listOf(
                "Command word" to "The verb in a question, such as state, describe or explain, that tells you the depth of answer required.",
                "Mark allocation" to "The number of marks a question carries, which indicates how much detail is expected.",
                "Examiner report" to "A document summarising the common errors and weaknesses seen in a paper.",
                "Data response" to "A question based on given information such as a table, graph or passage, which must be interpreted."
            ),
            formulas = listOf(
                "Time per mark" to "roughly 1–1.5 minutes per mark",
                "Answer length" to "state = one line, explain = reason plus link, calculate = full working",
                "Calculation marks" to "method marks plus answer mark"
            ),
            workedExamples = listOf(
                we(
                    "Using the mark allocation",
                    "A question says 'State two uses of chlorine (2 marks)'. How should you answer?",
                    listOf(
                        "Two marks means two separate, correct points are expected.",
                        "Each point should be a clear, concise use, not a paragraph.",
                        "Write them as a short numbered or bulleted list for clarity.",
                        "A model answer is: water treatment; making bleach (sodium chlorate(I))."
                    )
                )
            ),
            misconceptions = listOf(
                "Copying memorised answers without checking what the question actually asks.",
                "Writing long paragraphs for 'state' questions and running out of time.",
                "Ignoring command words and describing when an explanation is required."
            ),
            examTips = listOf(
                "Underline the command word and the number of marks before you start.",
                "Leave a gap and move on if a question blocks you, then return later.",
                "Keep a personal log of the mistakes you make in past questions."
            ),
            practice = listOf(
                pq("The command word 'explain' requires you to", listOf("give one word", "give a reason linked to the point", "draw a diagram", "list only"), 1, "'Explain' needs a reason connected to the chemistry involved."),
                pq("A recommended time budget in an examination is about", listOf("10 minutes per mark", "1–1.5 minutes per mark", "1 minute for the whole paper", "no time limit"), 1, "Allowing roughly 1 to 1.5 minutes per mark keeps you on schedule."),
                pq("The most useful way to use past questions is to", listOf("memorise the answers", "practise and learn from mistakes", "skip the hard ones", "read them once"), 1, "Learning from mistakes turns practice into improvement."),
                pq("A question worth 2 marks usually expects", listOf("one long paragraph", "two distinct correct points", "a single word", "a labelled diagram"), 1, "Two marks generally mean two separate correct points.")
            ),
            introduction = "Past questions are the best guide to what examiners reward, but only if you use them to practise method rather than to memorise answers. A short strategy can turn a pile of past papers into a powerful revision tool.",
            detailedExplanation = "Past questions reveal the pattern of an examination: which topics recur, how command words are used, and how many marks each skill carries. The first step is to read the command word carefully, because 'state', 'describe', 'explain' and 'calculate' all demand different depths of answer. Next, note the marks, since these signal how many points or steps are expected and how to budget your time at roughly one to one and a half minutes per mark. Working through questions under timed conditions builds both speed and accuracy, but the real learning comes from marking your own work against the scheme and recording every mistake. Reviewing those mistakes shows which topics are weak, so your next revision targets them directly. Over time you begin to recognise standard question types and can recall the correct method quickly, which is exactly what good examination technique is about."
        ),

        "SS3|Third Term|Mock Examination" to LessonTemplate(
            subtopics = listOf(
                "Simulating real examination conditions",
                "Managing the objective and theory papers",
                "Choosing the order of answering questions",
                "Reviewing and marking your own script",
                "Converting mock results into a revision plan"
            ),
            objectives = listOf(
                "Attempt a full paper within the official time limit",
                "Decide a sensible order for answering questions",
                "Mark your own script using the marking scheme",
                "Identify strengths and weaknesses from the mock result"
            ),
            definitions = listOf(
                "Mock examination" to "A practice examination taken under conditions as close as possible to the real one.",
                "Objective paper" to "A paper of multiple-choice or short factual questions marked by a machine or grid.",
                "Theory paper" to "A paper requiring written explanations, calculations and structured answers.",
                "Marking scheme" to "The official guide showing how marks are awarded, also called a mark scheme."
            ),
            formulas = listOf(
                "Time management" to "equal time per mark across the whole paper",
                "Objective strategy" to "answer every item; most papers do not penalise guessing",
                "Answer order" to "do the questions you know best first"
            ),
            workedExamples = listOf(
                we(
                    "Planning the mock",
                    "You have a theory paper worth 100 marks and 150 minutes. How do you plan your time?",
                    listOf(
                        "Divide the total time by the total marks: 150 ÷ 100 = 1.5 minutes per mark.",
                        "Tag each question with its marks and multiply to find its time.",
                        "Answer the questions you know best first to secure those marks.",
                        "Keep the last 10 minutes for checking calculations and units."
                    )
                )
            ),
            misconceptions = listOf(
                "Taking a mock without a strict time limit and expecting real-exam speed.",
                "Ignoring the marking scheme and so losing easy marks.",
                "Treating a low mock score as a failure rather than a guide."
            ),
            examTips = listOf(
                "Sit the mock at the same time of day as the real examination.",
                "Remove notes and distractions so the conditions are realistic.",
                "Mark honestly and write down the topics that cost you marks."
            ),
            practice = listOf(
                pq("The main purpose of a mock examination is to", listOf("get a final grade", "practise under exam conditions and find gaps", "replace revision", "impress the teacher"), 1, "A mock is for practice and diagnosis, not a final grade."),
                pq("In most objective papers, unanswered questions should be", listOf("left blank", "all attempted", "marked with a cross", "copied from a friend"), 1, "You should attempt every objective question."),
                pq("A mock is best marked using", listOf("your feelings", "the official marking scheme", "a classmate's opinion", "the textbook index"), 1, "The marking scheme shows exactly how marks are awarded."),
                pq("The most useful outcome of a mock is", listOf("the score alone", "a list of topics to revise", "the number of pages used", "the handwriting quality"), 1, "Identifying weak topics directs further revision.")
            ),
            introduction = "A mock examination is a rehearsal: it tests your chemistry and your examination technique at the same time, under the same pressure as the real paper. Done properly, it shows exactly where your marks are leaking.",
            detailedExplanation = "The value of a mock examination comes from honesty about conditions. Sit it with no notes, no interruptions and the exact time allowed, because only then do you experience the pressure of the real paper. Decide your order of attack beforehand: start with questions you can do quickly to bank marks and build confidence. During the paper, watch the clock against the marks so that no easy questions are left untouched at the end. Afterwards the hard work begins: mark your script against the scheme, being strict about method marks and units, and record every question that went wrong. That record becomes your revision plan, because it points to the specific topics and skills that need attention. Repeat the process and your speed, accuracy and confidence all improve together."
        ),

        "SS3|Third Term|WAEC-style Structured Calculations" to LessonTemplate(
            subtopics = listOf(
                "Showing method and units clearly",
                "Multi-step mole calculations",
                "Significant figures and scientific notation",
                "Calculations from tables and experimental data",
                "Common calculation command words"
            ),
            objectives = listOf(
                "Lay out a structured calculation with formula, substitution and answer",
                "Carry a quantity through several steps without losing accuracy",
                "Round answers to a sensible number of significant figures",
                "Read data from a table and calculate the required quantity"
            ),
            definitions = listOf(
                "Structured calculation" to "A calculation question answered by showing each step, with the formula, the substitution and the final answer.",
                "Significant figures" to "The digits in a number that carry meaning, used to decide how to round an answer.",
                "Molar mass" to "The mass of one mole of a substance in grams.",
                "Mole ratio" to "The ratio in which substances react, taken from a balanced equation."
            ),
            formulas = listOf(
                "Moles from mass" to "n = m ÷ M",
                "Concentration" to "c = n ÷ V",
                "Moles of gas at s.t.p." to "n = V ÷ 22.4",
                "Percentage yield" to "(actual ÷ theoretical) × 100%"
            ),
            workedExamples = listOf(
                we(
                    "Multi-step structured calculation",
                    "In a titration, 25.0 cm³ of 0.100 mol/dm³ NaOH reacted with 22.5 cm³ of H₂SO₄. Calculate the concentration of the acid.",
                    listOf(
                        "Write the balanced equation: 2NaOH + H₂SO₄ → Na₂SO₄ + 2H₂O.",
                        "Moles of NaOH = c × V = 0.100 × (25.0 ÷ 1000) = 0.00250 mol.",
                        "From the equation, moles of H₂SO₄ = half the NaOH = 0.00125 mol.",
                        "Concentration of H₂SO₄ = n ÷ V = 0.00125 ÷ (22.5 ÷ 1000) = 0.0556 mol/dm³."
                    )
                )
            ),
            misconceptions = listOf(
                "Giving only the final answer without the steps that earn method marks.",
                "Forgetting to convert cm³ to dm³ before using concentration.",
                "Rounding intermediate answers too early and changing the final value."
            ),
            examTips = listOf(
                "Write the formula, then substitute, then give the answer with its unit.",
                "Keep one extra significant figure during working and round only at the end.",
                "Quote units at every stage so the marker can follow your reasoning."
            ),
            practice = listOf(
                pq("When showing a structured calculation you should always", listOf("write only the answer", "show formula, substitution and answer", "skip the equation", "ignore units"), 1, "Method marks are given for the formula and substitution."),
                pq("25.0 cm³ is equal to how many dm³?", listOf("0.025 dm³", "0.25 dm³", "2.5 dm³", "25 dm³"), 0, "25.0 ÷ 1000 = 0.025 dm³."),
                pq("0.00250 mol of NaOH in 25.0 cm³ gives a concentration of", listOf("0.010 mol/dm³", "0.100 mol/dm³", "1.00 mol/dm³", "10.0 mol/dm³"), 1, "c = 0.00250 ÷ 0.0250 = 0.100 mol/dm³."),
                pq("Rounding 0.05556 mol/dm³ to three significant figures gives", listOf("0.05", "0.0556", "0.055", "0.056"), 1, "0.05556 rounded to three significant figures is 0.0556.")
            ),
            introduction = "Structured calculations in WAEC and NECO papers reward a clear method just as much as a correct answer. Learning a fixed layout — formula, substitution, answer with unit — protects the marks you have earned.",
            detailedExplanation = "A structured calculation is really a short argument, and the marker follows it step by step. Begin by writing the balanced equation if a reaction is involved, because the mole ratio comes from it. Then state the formula you will use, substitute the known values with their units, and carry out the arithmetic. Convert all volumes to dm³ before using a concentration, since c = n ÷ V uses dm³. When a calculation has several steps, keep an extra significant figure in your working and round only the final answer, usually to three significant figures. Always attach the correct unit, because a number without a unit is incomplete. Following the same layout every time makes your work easy to mark and greatly reduces careless errors under examination pressure."
        ),

        "SS3|Third Term|Practical Planning and Variables" to LessonTemplate(
            subtopics = listOf(
                "Writing a clear aim and hypothesis",
                "Identifying independent, dependent and controlled variables",
                "Choosing suitable apparatus and quantities",
                "Describing a safe and reliable method",
                "Recording results and ensuring a fair test"
            ),
            objectives = listOf(
                "State the aim and variables of an experiment clearly",
                "Design a fair test by controlling the relevant variables",
                "Select appropriate apparatus and sensible quantities",
                "Write a method that another student could follow"
            ),
            definitions = listOf(
                "Independent variable" to "The variable the experimenter deliberately changes.",
                "Dependent variable" to "The variable that is measured as a result of changing the independent variable.",
                "Control variable" to "A variable that is kept constant to ensure a fair test.",
                "Fair test" to "An experiment in which only the independent variable is changed while all others are controlled."
            ),
            formulas = listOf(
                "Variables" to "one independent, one dependent, the rest controlled",
                "Repeats" to "take at least three readings and average them",
                "Range" to "choose a wide and evenly spaced set of values"
            ),
            workedExamples = listOf(
                we(
                    "Planning a rate experiment",
                    "Plan an experiment to find how temperature affects the rate of reaction between sodium thiosulphate and hydrochloric acid.",
                    listOf(
                        "Independent variable: the temperature of the sodium thiosulphate solution.",
                        "Dependent variable: the time taken for the cross to disappear, a measure of the rate.",
                        "Controlled variables: the volumes and concentrations of both solutions and the same flask.",
                        "Method: heat the thiosulphate to a set temperature, add the acid, start timing, and repeat at several temperatures."
                    )
                )
            ),
            misconceptions = listOf(
                "Changing more than one variable at a time, which makes the test unfair.",
                "Choosing a range of values that is too narrow to show a clear trend.",
                "Writing a method without quantities, apparatus or safety precautions."
            ),
            examTips = listOf(
                "Name each variable explicitly: independent, dependent and controlled.",
                "Give quantities in cm³ or g and list the apparatus needed.",
                "Mention safety, such as goggles and careful handling of acid."
            ),
            practice = listOf(
                pq("The variable that the experimenter deliberately changes is the", listOf("dependent variable", "independent variable", "control variable", "constant"), 1, "The independent variable is the one you change on purpose."),
                pq("Keeping all other variables constant makes the experiment a", listOf("random test", "fair test", "blind test", "quick test"), 1, "Controlling other variables makes the test fair."),
                pq("To improve the reliability of results you should", listOf("take one reading", "repeat and average readings", "change the method", "guess the result"), 1, "Repeating and averaging readings improves reliability."),
                pq("A good method should include", listOf("only the aim", "apparatus, quantities and steps", "just the result", "no safety notes"), 1, "A complete method lists apparatus, quantities and safe, clear steps.")
            ),
            introduction = "A well-planned experiment is judged before a single reading is taken: the aim, the variables and the method must all be clear and fair. Getting the planning right makes the results trustworthy.",
            detailedExplanation = "Planning an experiment begins with a precise aim that states what is being investigated and what will be measured. The independent variable is the one you change deliberately, the dependent variable is the one you observe or measure, and every other relevant factor must be held constant as a controlled variable so that the test is fair. Choosing a wide and evenly spaced range of values for the independent variable makes any trend easier to see, and repeating readings and averaging them improves reliability. The method must name the apparatus, give sensible quantities, and describe the steps in order so that another student could repeat the work. Safety is part of the plan too: goggles, careful handling of acids and correct disposal should all be mentioned. A clear, controlled and repeatable plan is the foundation of every good practical result."
        ),

        "SS3|Third Term|Interpreting Tables and Graphs" to LessonTemplate(
            subtopics = listOf(
                "Reading values and trends from tables",
                "Plotting variables on the correct axes",
                "Drawing and using lines of best fit",
                "Calculating gradients and interpreting intercepts",
                "Drawing conclusions from data"
            ),
            objectives = listOf(
                "Extract accurate values from a table of results",
                "Plot a graph with correct axes, labels and scales",
                "Draw a line of best fit and use it to find values",
                "State a conclusion that is supported by the data"
            ),
            definitions = listOf(
                "Line of best fit" to "A smooth straight or curved line drawn through plotted points to show the overall trend.",
                "Gradient" to "The slope of a graph, found by dividing the change in the y-axis by the change in the x-axis.",
                "Intercept" to "The point where a graph crosses an axis, often giving a special value.",
                "Anomalous result" to "A reading that does not fit the general trend and may be due to experimental error."
            ),
            formulas = listOf(
                "Gradient" to "gradient = Δy ÷ Δx",
                "Rate from a graph" to "rate = gradient of a concentration–time graph",
                "Graph layout" to "label axes with quantity and unit, use a sensible scale"
            ),
            workedExamples = listOf(
                we(
                    "Finding a gradient",
                    "On a graph of volume of gas (cm³) against time (s), the line passes through (20 s, 40 cm³) and (60 s, 100 cm³). Find the rate of gas production.",
                    listOf(
                        "The rate is the gradient of the line.",
                        "Gradient = Δy ÷ Δx = (100 − 40) ÷ (60 − 20).",
                        "Gradient = 60 ÷ 40 = 1.5.",
                        "So the rate of gas production is 1.5 cm³ per second."
                    )
                )
            ),
            misconceptions = listOf(
                "Joining points with straight segments instead of drawing a line of best fit.",
                "Using uneven or misleading scales on the axes.",
                "Ignoring an anomalous point instead of noting it and excluding it from the line."
            ),
            examTips = listOf(
                "Label each axis with the quantity and its unit, and use a scale that fills the paper.",
                "Draw a single smooth line of best fit rather than connecting every point.",
                "Show clearly on the graph how you read off any value you use."
            ),
            practice = listOf(
                pq("The gradient of a graph is found from", listOf("Δx ÷ Δy", "Δy ÷ Δx", "y + x", "x − y"), 1, "Gradient is the change in y divided by the change in x."),
                pq("On a graph, each axis should be labelled with", listOf("numbers only", "the quantity and its unit", "just a unit", "nothing"), 1, "Axes need both the quantity and its unit."),
                pq("A point that does not fit the trend is called", listOf("the origin", "an anomalous result", "the intercept", "the gradient"), 1, "An anomalous result lies away from the general trend."),
                pq("The rate of a reaction from a concentration–time graph is given by the", listOf("intercept", "gradient", "area", "axis label"), 1, "The rate is the gradient of a concentration–time graph.")
            ),
            introduction = "Tables and graphs turn a set of measurements into a picture of how two quantities are related. Being able to read them and reason from them is examined in both practical and theory papers.",
            detailedExplanation = "Data questions ask you to move between numbers and meaning. From a table you pick out values accurately, note any anomalous results, and describe the trend in words, such as 'as temperature rises, the rate increases'. In a graph, the independent variable goes on the horizontal axis and the dependent variable on the vertical, each labelled with its quantity and unit. A smooth line of best fit shows the overall trend and should not simply join every point; anomalous points can be identified and set aside. The gradient of the line often gives an important quantity, for example the rate of a reaction from a concentration–time graph, and an intercept may reveal a special value. Conclusions must always be tied to the evidence: state the trend, support it with figures, and avoid claiming more than the data show."
        ),

        "SS3|Third Term|Timed Exam Technique" to LessonTemplate(
            subtopics = listOf(
                "Pacing yourself against the clock",
                "Prioritising easy and high-value questions",
                "Writing concise, mark-earning answers",
                "Leaving time to check and correct",
                "Staying calm under pressure"
            ),
            objectives = listOf(
                "Plan your time across a paper using the marks as a guide",
                "Choose an efficient order for answering questions",
                "Write answers that match the command words and marks",
                "Use the final minutes to check for careless errors"
            ),
            definitions = listOf(
                "Pace" to "The steady rate at which you work through a paper so that all questions are attempted in the time allowed.",
                "Command word" to "The verb telling you what depth of answer is required, such as state, describe or explain.",
                "Working" to "The steps of a calculation shown on paper, which earn method marks even if the final answer is wrong.",
                "Checking" to "The final review of answers, units and arithmetic before handing in the paper."
            ),
            formulas = listOf(
                "Time per mark" to "about 1–1.5 minutes per mark",
                "Question order" to "easiest first, then the rest",
                "Check reserve" to "keep the last 5–10 minutes to check"
            ),
            workedExamples = listOf(
                we(
                    "Pacing a paper",
                    "A paper has 40 marks and lasts 60 minutes. You are stuck on a 6-mark question at the 25-minute mark. What should you do?",
                    listOf(
                        "The budget is about 1.5 minutes per mark, so a 6-mark question deserves about 9 minutes.",
                        "You have already spent too long, so the pace is slipping.",
                        "Leave a gap, move on to questions you can answer, and bank those marks.",
                        "Return to the difficult question with whatever time remains at the end."
                    )
                )
            ),
            misconceptions = listOf(
                "Spending so long on one hard question that easy marks are never attempted.",
                "Writing everything you know instead of answering the question that was asked.",
                "Handing in without checking units, arithmetic and question numbers."
            ),
            examTips = listOf(
                "Write the time you should finish each section next to the marks.",
                "Answer 'state' and 'describe' questions briefly and save words for 'explain'.",
                "In the last minutes, check calculations, units and that every question is attempted."
            ),
            practice = listOf(
                pq("A sensible time budget in an examination is roughly", listOf("1–1.5 minutes per mark", "10 minutes per mark", "as long as you like", "half the paper in the last minute"), 0, "About 1 to 1.5 minutes per mark keeps you on pace."),
                pq("If you are stuck on a hard question you should", listOf("keep trying until it is finished", "move on and return later", "leave the paper", "erase your work"), 1, "Move on to bank easier marks, then return if time allows."),
                pq("Method marks in a calculation are earned by", listOf("the answer only", "showing your working", "guessing", "writing the title"), 1, "Showing the steps earns method marks even if the answer is wrong."),
                pq("The last few minutes of an examination are best used to", listOf("relax", "check answers, units and question numbers", "start a new question", "rewrite the whole paper"), 1, "Checking catches careless errors before submission.")
            ),
            introduction = "Good examination technique is what turns knowledge into marks: working at a steady pace, answering the question asked and leaving time to check. It can raise your score even when your chemistry is unchanged.",
            detailedExplanation = "In a timed examination the clock is as important as the content. Begin by scanning the paper and noting the marks, then allot roughly one to one and a half minutes per mark so that every section gets its share of time. Answer the questions you find easiest first to bank marks and build confidence, and never let one stubborn question swallow the time meant for others. Match your answer to the command word: 'state' needs a brief point, 'describe' needs detail, and 'explain' needs a reason linked to the chemistry. For calculations, always show the formula, substitution and answer with units, because method marks are awarded even when the final figure is wrong. Keep the last five to ten minutes for checking arithmetic, units and the question numbers, and stay calm so that small errors are caught before you hand in the paper."
        )
    )
}
