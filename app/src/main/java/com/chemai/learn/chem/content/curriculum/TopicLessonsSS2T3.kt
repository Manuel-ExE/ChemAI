package com.chemai.learn.chem.content.curriculum

/**
 * Topic-specific lessons for SS2 Third Term, one entry per syllabus topic.
 * Keys follow the stable `"<LEVEL>|<Term>|<Title>"` form used by [TopicLessons].
 * Each entry carries its own subtopics, objectives, definitions, formulas,
 * worked examples, misconceptions, exam tips, practice items and original
 * introduction / explanation, so no two lessons are duplicated.
 */
internal object TopicLessonsSS2T3 {

    val all: Map<String, LessonTemplate> = mapOf(

        "SS2|Third Term|Water and Water Treatment" to LessonTemplate(
            subtopics = listOf("Water as a solvent", "Sources of water", "Properties of pure water", "Treating water for public supply"),
            objectives = listOf(
                "Describe the physical properties of pure water",
                "Explain why water is called the universal solvent",
                "List the main sources of natural water",
                "Outline the stages of treating water for public use"
            ),
            definitions = listOf(
                "Water" to "A colourless, odourless, tasteless liquid with the formula H₂O, essential for all life.",
                "Universal solvent" to "A name for water because it dissolves more substances than any other liquid.",
                "Potable water" to "Water that is safe to drink because harmful substances and micro-organisms have been removed.",
                "Solvent" to "A liquid in which another substance, called the solute, dissolves."
            ),
            formulas = listOf(
                "Pure water" to "H₂O",
                "Boiling point at 1 atm" to "100 °C",
                "Freezing point at 1 atm" to "0 °C"
            ),
            workedExamples = listOf(
                we(
                    "Turning muddy river water into drinking water",
                    "Describe how muddy river water is treated before it is supplied to homes.",
                    listOf(
                        "Screening removes large floating objects such as leaves and sticks.",
                        "The water is left to stand so suspended solids settle as sludge, a stage called sedimentation.",
                        "It is then passed through beds of sand and gravel, which filter out the remaining fine particles.",
                        "Chlorine is added to kill disease-causing micro-organisms before the water is stored and piped to homes."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking clear water is always safe to drink; clear water can still carry harmful germs and dissolved poisons.",
                "Believing pure water conducts electricity well — pure water is a poor conductor until ions are dissolved in it."
            ),
            examTips = listOf(
                "Distinguish 'pure' water (only H₂O) from 'potable' water (safe to drink).",
                "Name the treatment stages in order: screening, sedimentation, filtration and chlorination."
            ),
            practice = listOf(
                pq("Water is called the universal solvent because it", listOf("is colourless and odourless", "dissolves more substances than any other liquid", "boils at 100 °C", "freezes at 0 °C"), 1, "Water dissolves a wider range of substances than any other liquid."),
                pq("Which stage of water treatment kills disease-causing micro-organisms?", listOf("Chlorination", "Sedimentation", "Filtration", "Screening"), 0, "Chlorine is added to disinfect the water."),
                pq("The boiling point of pure water at one atmosphere is", listOf("0 °C", "50 °C", "100 °C", "120 °C"), 2, "Pure water boils at 100 °C at standard pressure.")
            ),
            introduction = "Water covers most of the Earth and is essential for life, yet the water we drink must first be made safe. Pure water is a colourless, odourless liquid that boils at 100 °C and freezes at 0 °C. Because it dissolves so many substances it is called the universal solvent. This lesson looks at what water is and how it is prepared for public use.",
            detailedExplanation = "Water is a simple molecule of formula H₂O in which two hydrogen atoms are joined to one oxygen atom. Pure water is a colourless, odourless and tasteless liquid that boils at 100 °C and freezes at 0 °C at normal pressure. It dissolves more substances than any other liquid, which is why it is called the universal solvent, though this dissolving power also means natural water is rarely pure. Natural water comes from rain, rivers, lakes, springs and wells, and it carries dissolved gases, salts and suspended particles. For public supply it is treated by screening out large objects, allowing solids to settle, filtering through sand and gravel, and finally chlorinating to kill germs. Water that has been treated in this way is called potable water and is safe to drink."
        ),

        "SS2|Third Term|Hardness of Water" to LessonTemplate(
            subtopics = listOf("Hard and soft water", "Temporary hardness", "Permanent hardness", "Removing hardness"),
            objectives = listOf(
                "Distinguish hard water from soft water",
                "Explain the causes of temporary and permanent hardness",
                "State a method for removing each type of hardness",
                "Describe the advantages and disadvantages of hard water"
            ),
            definitions = listOf(
                "Hard water" to "Water that contains dissolved calcium or magnesium ions and lathers poorly with soap.",
                "Temporary hardness" to "Hardness caused by dissolved calcium or magnesium hydrogencarbonate, removed by boiling.",
                "Permanent hardness" to "Hardness caused by dissolved calcium or magnesium sulphates, not removed by boiling.",
                "Limescale" to "The insoluble calcium carbonate deposited when temporary hard water is boiled."
            ),
            formulas = listOf(
                "Temporary hardness on boiling" to "Ca(HCO₃)₂ → CaCO₃ + H₂O + CO₂",
                "Removal with washing soda" to "Ca²⁺ + Na₂CO₃ → CaCO₃ + 2Na⁺"
            ),
            workedExamples = listOf(
                we(
                    "Softening a sample of hard water",
                    "A sample of hard water is partly softened by boiling. Explain what hardness boiling cannot remove and how that remaining hardness is removed.",
                    listOf(
                        "Boiling softens only temporary hardness, which is due to calcium hydrogencarbonate.",
                        "On boiling the hydrogencarbonate decomposes: Ca(HCO₃)₂ → CaCO₃ + H₂O + CO₂, and the insoluble CaCO₃ is left behind.",
                        "Any hardness remaining after boiling is permanent hardness, caused by calcium or magnesium sulphates.",
                        "Permanent hardness is removed by adding washing soda, Na₂CO₃, which precipitates calcium carbonate, or by ion exchange."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking hard water is unsafe to drink; it is safe but wastes soap and forms limescale in kettles.",
                "Believing boiling softens all hard water; boiling removes temporary hardness only."
            ),
            examTips = listOf(
                "Give the formula Ca(HCO₃)₂ for the compound causing temporary hardness.",
                "State clearly that boiling removes temporary but not permanent hardness."
            ),
            practice = listOf(
                pq("Temporary hardness of water is caused by", listOf("calcium sulphate", "calcium hydrogencarbonate", "sodium chloride", "calcium carbonate"), 1, "Calcium hydrogencarbonate decomposes on boiling, so it causes temporary hardness."),
                pq("Which method removes permanent hardness from water?", listOf("Boiling", "Filtering", "Freezing", "Adding washing soda"), 3, "Washing soda precipitates the calcium or magnesium ions causing permanent hardness."),
                pq("Hard water lathers poorly with soap because it contains", listOf("dissolved calcium or magnesium ions", "dissolved oxygen", "carbon dioxide", "fine sand"), 0, "The dissolved metal ions react with soap to form an insoluble scum.")
            ),
            introduction = "Some water lathers easily with soap while other water forms only a scum, no matter how much soap is added. This difference is called the hardness of water and is caused by dissolved calcium and magnesium compounds. Understanding hardness explains why some kettles fur up and why softening water is important at home and in industry.",
            detailedExplanation = "Water is described as hard when it contains dissolved calcium or magnesium ions that react with soap to form a scum instead of a lather. Temporary hardness is caused by calcium or magnesium hydrogencarbonate, and it can be removed by boiling because the hydrogencarbonate decomposes to give insoluble calcium carbonate, which settles as limescale. Permanent hardness is caused by calcium or magnesium sulphates, which do not decompose on boiling, so it must be removed by adding washing soda or by ion exchange. Hard water has the advantage of supplying some calcium for teeth and bones, but it wastes soap and forms scale in boilers and kettles. Soft water lathers easily but may dissolve lead from old pipes. Water treatment therefore chooses methods that suit both the hardness present and the intended use."
        ),

        "SS2|Third Term|Volumetric Analysis" to LessonTemplate(
            subtopics = listOf("Meaning of volumetric analysis", "Standard solutions and molarity", "Apparatus used", "Moles and concentration calculations"),
            objectives = listOf(
                "Define volumetric analysis and explain its purpose",
                "Explain what is meant by a standard solution",
                "Describe the apparatus used for volumetric analysis",
                "Perform calculations linking concentration, volume and moles"
            ),
            definitions = listOf(
                "Volumetric analysis" to "A quantitative method in which the volume of a solution of known concentration that reacts with a measured volume of another solution is used to find an unknown amount.",
                "Standard solution" to "A solution whose concentration is accurately known.",
                "Primary standard" to "A pure and stable substance used to prepare a standard solution directly by weighing.",
                "Molarity" to "The number of moles of solute dissolved in one cubic decimetre of solution."
            ),
            formulas = listOf(
                "Moles from concentration" to "n = c × V",
                "Concentration from moles" to "c = n ÷ V",
                "Moles from mass" to "n = m ÷ M"
            ),
            workedExamples = listOf(
                we(
                    "Finding the concentration of a solution",
                    "A 250 cm³ solution is found to contain 0.050 mol of a dissolved solid. Calculate its concentration in mol/dm³.",
                    listOf(
                        "Convert the volume to dm³: 250 cm³ = 250 ÷ 1000 = 0.250 dm³.",
                        "Use the relation c = n ÷ V.",
                        "Substitute: c = 0.050 ÷ 0.250.",
                        "Therefore the concentration is 0.20 mol/dm³."
                    )
                )
            ),
            misconceptions = listOf(
                "Using volume in cm³ directly in n = c × V; the volume must be in dm³.",
                "Confusing concentration with the number of moles — the same number of moles gives different concentrations in different volumes."
            ),
            examTips = listOf(
                "Always change cm³ to dm³ by dividing by 1000 before using n = c × V.",
                "Give the unit of concentration as mol/dm³ in every answer."
            ),
            practice = listOf(
                pq("A standard solution is one whose", listOf("colour is known", "volume is known", "concentration is accurately known", "temperature is fixed"), 2, "A standard solution has an accurately known concentration."),
                pq("The number of moles in 0.500 dm³ of a 0.200 mol/dm³ solution is", listOf("0.100 mol", "0.400 mol", "0.250 mol", "1.00 mol"), 0, "n = c × V = 0.200 × 0.500 = 0.100 mol."),
                pq("To convert a volume in cm³ into dm³ you", listOf("multiply by 1000", "divide by 1000", "add 1000", "subtract 1000"), 1, "There are 1000 cm³ in one dm³, so divide by 1000.")
            ),
            introduction = "Volumetric analysis is a way of finding how much of a substance is present by measuring the volumes of solutions that just react with one another. It replaces guesswork with accurate measurement using the mole idea. This lesson introduces the method, the standard solutions it relies on and the simple calculations behind it.",
            detailedExplanation = "Volumetric analysis is a quantitative technique: it does not ask what is present but how much, and it answers this by measuring the volume of a solution of known concentration that reacts completely with a measured volume of the unknown. The solution of accurately known concentration is called a standard solution, and when possible it is prepared from a pure, stable primary standard. The apparatus used includes the burette, the pipette, the conical flask and volumetric flasks, each chosen for a particular volume task. The amount of substance is worked out using the mole relations n = c × V and n = m ÷ M, remembering always to convert cm³ to dm³. Because the method depends on exact volumes, careful reading of scales and consistent units are essential. Mastery of these ideas lets the same calculation approach be applied to every titration."
        ),

        "SS2|Third Term|Titration" to LessonTemplate(
            subtopics = listOf("Apparatus for titration", "The titration procedure", "Choosing an indicator", "Endpoint and concordant titres"),
            objectives = listOf(
                "Describe the apparatus used in a titration",
                "Outline the steps followed during a titration",
                "Choose a suitable indicator for a given titration",
                "Explain the terms endpoint and concordant titres"
            ),
            definitions = listOf(
                "Titration" to "The procedure of adding a solution from a burette to a measured volume of another solution until the reaction is just complete.",
                "Endpoint" to "The point at which the indicator changes colour, showing that the reaction is complete.",
                "Meniscus" to "The curved surface of a liquid in a narrow tube, read at eye level at its lowest point.",
                "Concordant titres" to "Repeat titre values that agree closely, usually within 0.10 cm³ of one another."
            ),
            formulas = listOf(
                "Average titre" to "Average = sum of concordant titres ÷ number of titres",
                "Acid-base relation" to "CaVa ÷ CbVb = na ÷ nb"
            ),
            workedExamples = listOf(
                we(
                    "Reading a burette",
                    "The initial burette reading is 0.50 cm³ and the final reading is 24.80 cm³. Find the titre and check whether it could be concordant.",
                    listOf(
                        "The titre is the difference between the final and initial readings.",
                        "Titre = 24.80 − 0.50 = 24.30 cm³.",
                        "Burette readings are always recorded to two decimal places.",
                        "A second reading of 24.25 cm³ within 0.10 cm³ would be concordant, so the two could be averaged."
                    )
                )
            ),
            misconceptions = listOf(
                "Reading the top rather than the bottom of the meniscus.",
                "Confusing the endpoint with the equivalence point — the endpoint is what the indicator shows, which should be very close to the true equivalence point."
            ),
            examTips = listOf(
                "Read the burette at eye level and record every value to two decimal places.",
                "Use only concordant titres when finding the average titre."
            ),
            practice = listOf(
                pq("The point at which the indicator changes colour during a titration is the", listOf("equivalence point", "endpoint", "neutral point", "boiling point"), 1, "The indicator shows the endpoint of the titration."),
                pq("Burette readings should be taken at the", listOf("top of the meniscus", "centre of the meniscus", "right edge of the meniscus", "bottom of the meniscus"), 3, "The correct reading is at the bottom of the meniscus, at eye level."),
                pq("A suitable indicator for a strong acid–strong base titration is", listOf("phenolphthalein", "starch solution", "litmus paper only", "sodium chloride"), 0, "Phenolphthalein gives a sharp colour change for a strong acid–strong base titration.")
            ),
            introduction = "A titration is one of the most important skills in the chemistry laboratory. It allows a solution of unknown concentration to be matched exactly against one of known concentration using controlled addition from a burette. Learning the apparatus, the procedure and the meaning of the endpoint is the foundation of accurate analysis.",
            detailedExplanation = "A titration is carried out by filling a burette with one solution and running it into a measured volume of another solution held in a conical flask, until the reaction is just complete. A pipette, usually of fixed volume such as 25.0 cm³, transfers the solution to the flask, and a few drops of a suitable indicator show the end of the reaction by a colour change. The volume delivered, called the titre, is found by subtracting the initial burette reading from the final reading, both recorded to two decimal places. The titration is repeated to obtain concordant titres that agree within about 0.10 cm³, and only these are averaged. The endpoint must be distinguished from the true equivalence point, though a well-chosen indicator keeps them very close. Choosing the right indicator — for example phenolphthalein for a strong acid–strong base titration — ensures a sharp and reliable colour change."
        ),

        "SS2|Third Term|Heat of Neutralisation" to LessonTemplate(
            subtopics = listOf("Energy changes in neutralisation", "Meaning of heat of neutralisation", "Measuring heat of neutralisation", "Strong and weak acid values"),
            objectives = listOf(
                "Define the heat of neutralisation",
                "Describe an experiment to measure the heat of neutralisation",
                "Calculate the heat released from a temperature change",
                "Explain why weak acids give a smaller value than strong acids"
            ),
            definitions = listOf(
                "Heat of neutralisation" to "The heat energy released when one mole of water is formed by the reaction of an acid with a base.",
                "Exothermic reaction" to "A reaction that releases heat to the surroundings, so the temperature of the mixture rises.",
                "Standard enthalpy of neutralisation" to "The enthalpy change when one mole of water is formed from H⁺ and OH⁻ under standard conditions, about −57 kJ/mol for a strong acid and strong base.",
                "Calorimetry" to "The experimental measurement of heat changes in chemical reactions."
            ),
            formulas = listOf(
                "Heat released" to "Q = mcΔT",
                "Moles of water formed" to "n = c × V (of the limiting reagent)",
                "Molar heat of neutralisation" to "ΔH = −Q ÷ n"
            ),
            workedExamples = listOf(
                we(
                    "Calculating the heat of neutralisation",
                    "50 cm³ of 1.0 mol/dm³ HCl is mixed with 50 cm³ of 1.0 mol/dm³ NaOH and the temperature rises by 6.0 °C. Find the heat released, taking c = 4.2 J/g°C and the density of the solution as 1 g/cm³.",
                    listOf(
                        "Moles of water formed: n = c × V = 1.0 × 0.050 = 0.050 mol (both reagents equally limiting).",
                        "Total mass of solution m = 50 + 50 = 100 g.",
                        "Heat released Q = mcΔT = 100 × 4.2 × 6.0 = 2520 J.",
                        "Heat per mole = 2520 ÷ 0.050 = 50400 J/mol, so ΔH ≈ −50.4 kJ/mol (close to the accepted −57 kJ/mol)."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a weak acid releases the same heat as a strong acid; a weak acid gives less because energy is used to ionise it.",
                "Forgetting to add the masses of both solutions when finding the total mass m in Q = mcΔT."
            ),
            examTips = listOf(
                "Use m as the total mass of both solutions and c = 4.2 J/g°C for the mixture.",
                "Quote about −57 kJ/mol as the value for a strong acid with a strong base."
            ),
            practice = listOf(
                pq("The heat of neutralisation of a strong acid with a strong base is about", listOf("+57 kJ/mol", "−57 kJ/mol", "−286 kJ/mol", "0 kJ/mol"), 1, "One mole of water formed from H⁺ and OH⁻ releases about 57 kJ, so ΔH is about −57 kJ/mol."),
                pq("When an acid and a base neutralise each other, the temperature of the mixture", listOf("falls", "stays the same", "rises", "first falls then rises"), 2, "Neutralisation releases heat, so the temperature rises."),
                pq("In the relation Q = mcΔT, m stands for the", listOf("total mass of the solution", "mass of the acid only", "mass of the container", "molar mass of the acid"), 0, "m is the total mass of the solution being heated.")
            ),
            introduction = "Anyone who has mixed an acid with an alkali knows that the mixture becomes warm. This warmth is the heat of neutralisation, the energy released when an acid and a base react to form water. Measuring this heat shows how energy changes accompany even simple reactions, and teaches the practical skill of calorimetry.",
            detailedExplanation = "When an acid reacts with a base, H⁺ ions from the acid combine with OH⁻ ions from the base to form water, and the reaction releases heat. The heat of neutralisation is defined as the heat energy released when one mole of water is formed in this way. In an experiment, a measured volume of acid is mixed with a measured volume of alkali in an insulated container, and the rise in temperature is recorded with a thermometer. The heat released is found from Q = mcΔT, where m is the total mass of the solution, c is its specific heat capacity and ΔT is the temperature rise. Dividing Q by the number of moles of water formed gives the molar heat of neutralisation. Strong acids and strong bases give a value of about −57 kJ/mol because they are fully ionised. Weak acids give a smaller value because some of the energy is used up in ionising the weak acid, so less heat appears."
        ),

        "SS2|Third Term|Qualitative Analysis" to LessonTemplate(
            subtopics = listOf("Aim of qualitative analysis", "Dry tests and flame tests", "Wet tests and reagents", "Tests for common gases"),
            objectives = listOf(
                "Explain the purpose of qualitative analysis",
                "Describe how a flame test identifies a metal ion",
                "Outline how reagents are used in wet tests",
                "Describe simple laboratory tests for common gases"
            ),
            definitions = listOf(
                "Qualitative analysis" to "The branch of analysis that identifies what substances are present in a sample without measuring how much.",
                "Flame test" to "A test in which a substance is heated in a flame and the colour produced identifies the metal ion present.",
                "Precipitate" to "An insoluble solid formed when two solutions are mixed.",
                "Wet test" to "A test carried out in solution by adding a reagent to identify an ion."
            ),
            formulas = listOf(
                "Flame colours" to "Na⁺ golden yellow; K⁺ lilac; Ca²⁺ brick-red; Cu²⁺ blue-green",
                "Carbonate test" to "CO₃²⁻ + 2H⁺ → CO₂ + H₂O"
            ),
            workedExamples = listOf(
                we(
                    "Identifying an unknown white salt",
                    "A white solid gives a golden yellow flame and produces a gas that turns limewater milky when dilute hydrochloric acid is added. Identify the solid.",
                    listOf(
                        "A golden yellow flame shows the presence of sodium ions, Na⁺.",
                        "Effervescence with dilute acid shows a carbonate.",
                        "The gas turns limewater milky, confirming carbon dioxide: CO₃²⁻ + 2H⁺ → CO₂ + H₂O.",
                        "The solid is therefore sodium carbonate, Na₂CO₃."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking qualitative analysis measures how much of a substance is present; it identifies what is present only.",
                "Believing a colourless solution contains nothing dissolved — many substances are colourless in solution."
            ),
            examTips = listOf(
                "For every test, state both what you do and what you observe.",
                "Learn the flame colours of sodium, potassium, calcium and copper."
            ),
            practice = listOf(
                pq("A golden yellow flame colour indicates the presence of", listOf("potassium", "calcium", "sodium", "copper"), 2, "Sodium compounds give a golden yellow flame."),
                pq("Qualitative analysis is used to find", listOf("how much of a substance is present", "what substances are present", "the temperature of a reaction", "the mass of a precipitate"), 1, "Qualitative analysis identifies substances, not their amounts."),
                pq("A gas that turns limewater milky is", listOf("hydrogen", "oxygen", "ammonia", "carbon dioxide"), 3, "Carbon dioxide forms a white precipitate of calcium carbonate with limewater.")
            ),
            introduction = "When chemists are given an unknown sample, their first job is often to find out what it contains. Qualitative analysis is the set of tests that answers this question, using the colour of flames, the formation of precipitates and the identity of gases given off. It turns careful observation into confident identification.",
            detailedExplanation = "Qualitative analysis is the part of analytical chemistry that identifies what substances are present in a sample, rather than measuring how much of each is present. It uses two broad approaches: dry tests, carried out on the solid, and wet tests, carried out in solution. In a flame test a clean wire is dipped in the sample and held in a flame; sodium gives a golden yellow colour, potassium lilac, calcium brick-red and copper blue-green, so the metal ion can be recognised. Wet tests use reagents such as sodium hydroxide or silver nitrate to form coloured precipitates that reveal particular ions. Gases produced by a reaction are identified by simple tests, for example carbon dioxide turns limewater milky and hydrogen gives a squeaky pop with a lighted splint. Careful, honest observation and accurate description of what is seen form the basis of every identification."
        ),

        "SS2|Third Term|Practical Chemistry" to LessonTemplate(
            subtopics = listOf("Laboratory safety and apparatus", "Accurate measurement and recording", "Common practical precautions", "Writing up a practical report"),
            objectives = listOf(
                "Identify common laboratory apparatus and their uses",
                "Apply safety rules in the laboratory",
                "Take accurate measurements and record results correctly",
                "State the precautions taken in common practical work"
            ),
            definitions = listOf(
                "Practical chemistry" to "The hands-on laboratory work in which experiments are carried out to observe, measure and test chemical behaviour.",
                "Hazard symbol" to "A pictogram on a reagent bottle showing the danger that a chemical presents.",
                "Pipette" to "A piece of apparatus that delivers a fixed, accurate volume of liquid.",
                "Precaution" to "A step taken to make an experiment safe or to make its result more accurate."
            ),
            formulas = listOf(
                "Percentage error" to "% error = (error ÷ true value) × 100",
                "Mean of readings" to "Mean = sum of readings ÷ number of readings"
            ),
            workedExamples = listOf(
                we(
                    "Recording and averaging readings",
                    "Three titre readings are 24.20 cm³, 24.30 cm³ and 24.25 cm³. Find the mean and say whether the readings are concordant.",
                    listOf(
                        "Check concordance: the values lie within 0.10 cm³ of each other, so they are concordant.",
                        "Add the readings: 24.20 + 24.30 + 24.25 = 72.75 cm³.",
                        "Divide by the number of readings: 72.75 ÷ 3.",
                        "The mean titre is 24.25 cm³."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking safety goggles and careful handling are optional; they are essential protective measures.",
                "Believing a single reading is reliable; repeating a measurement reduces random error."
            ),
            examTips = listOf(
                "Name the apparatus precisely and say what it measures.",
                "Give every precaution together with the reason for it."
            ),
            practice = listOf(
                pq("Safety goggles are worn in the laboratory to protect the eyes from", listOf("dirt only", "chemical splashes", "loud noise", "bright light alone"), 1, "Goggles protect the eyes from chemical splashes and flying fragments."),
                pq("The mean of the readings 5.1, 5.2 and 5.3 is", listOf("5.2", "5.3", "5.1", "15.6"), 0, "Mean = (5.1 + 5.2 + 5.3) ÷ 3 = 15.6 ÷ 3 = 5.2."),
                pq("Which apparatus delivers a fixed, accurate volume in a titration?", listOf("Beaker", "Measuring cylinder", "Pipette", "Evaporating basin"), 2, "A pipette delivers a single fixed volume such as 25.0 cm³ very accurately.")
            ),
            introduction = "Chemistry is learned as much with the hands as with the head, and practical work turns theory into experience. Good practical chemistry depends on knowing the apparatus, following safety rules and measuring carefully. This lesson gathers the habits that make laboratory work both safe and reliable.",
            detailedExplanation = "Practical chemistry is the laboratory work in which substances are mixed, heated, measured and tested to observe and confirm chemical behaviour. Before starting, the worker must recognise the hazard symbols on reagent bottles and follow safety rules such as wearing goggles, tying back hair and never tasting chemicals. Choosing the right apparatus matters: a pipette delivers a fixed accurate volume, a burette measures variable volumes, and a measuring cylinder gives a rough volume. Measurements must be read at eye level, recorded to the correct number of decimal places, and repeated so that a reliable mean can be calculated. Precautions are always stated with their purpose, for example warming gently to avoid spitting or using a water bath for flammable liquids. A good practical report records the aim, apparatus, method, observations, precautions and conclusion in a clear order."
        ),

        "SS2|Third Term|Revision and Examination" to LessonTemplate(
            subtopics = listOf("Overview of the term's topics", "Interpreting command words", "Managing examination time", "Avoiding common errors"),
            objectives = listOf(
                "Summarise the main topics studied this term",
                "Interpret examination command words correctly",
                "Plan answers within the time available",
                "Recognise and avoid common examination errors"
            ),
            definitions = listOf(
                "Command word" to "A verb such as 'state', 'describe' or 'calculate' that shows how a question should be answered.",
                "Time management" to "Dividing the examination time sensibly among all the questions.",
                "Active recall" to "Testing yourself by retrieving information from memory instead of only re-reading notes.",
                "Mark scheme" to "The official list of points that examiners look for when awarding marks."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Planning an examination answer",
                    "A question worth several marks asks: 'Describe how you would test for a carbonate.' Plan the answer.",
                    listOf(
                        "Read the command word 'describe' — it requires the method and what is seen, not a reason.",
                        "Add dilute hydrochloric acid to the solid and watch for effervescence.",
                        "Bubble any gas produced through limewater.",
                        "State the observation that limewater turns milky, and only then give the conclusion."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a longer answer always earns more marks; marks are awarded for the specific points in the mark scheme.",
                "Believing revision means only reading notes; active recall with practice questions is far more effective."
            ),
            examTips = listOf(
                "Underline the command word before you begin so you answer at the right depth.",
                "Answer the questions you find easiest first to secure marks quickly."
            ),
            practice = listOf(
                pq("The command word 'describe' requires you to", listOf("give a single word answer", "state what is seen or done in detail", "explain the reason why", "calculate a value"), 1, "'Describe' asks for a detailed account of what happens or is done."),
                pq("Underlining the command word in a question helps you to", listOf("save ink", "skip the question", "answer at the correct depth", "ignore the data"), 2, "The command word tells you how much detail and what type of answer is expected."),
                pq("In an examination you should first answer the questions you", listOf("find easiest", "find hardest", "have not revised", "cannot read"), 0, "Answering easy questions first secures marks and builds confidence.")
            ),
            introduction = "The end of the term is a good time to draw the work together and sharpen examination technique. Knowing the chemistry is essential, but so is reading questions carefully and managing the time in the examination. This lesson reviews the term's topics and the skills that turn knowledge into marks.",
            detailedExplanation = "Revision and examination technique are skills that improve with practice. Begin by reviewing the main ideas of the term: the nature and treatment of water, hardness, volumetric analysis and titration, heat of neutralisation, qualitative analysis, practical skills and energy changes in reactions. When you meet a question, underline its command word, because 'state', 'describe' and 'explain' demand answers of different depth. For calculations, write down the data, choose the correct relation, substitute carefully and give the answer with its unit and sign where relevant. Use active recall rather than passive reading, testing yourself with practice questions and explaining ideas aloud. In the examination, allot time sensibly across the paper, answer the questions you know first, and always show your working so that method marks can be awarded."
        ),

        "SS2|Third Term|Acid-base Titration Calculations" to LessonTemplate(
            subtopics = listOf("The mole ratio from the equation", "The titration formula", "Step-by-step calculation", "Titrations with non 1:1 ratios"),
            objectives = listOf(
                "Write the balanced equation for an acid-base titration",
                "Apply the titration relation CaVa ÷ CbVb = na ÷ nb",
                "Calculate an unknown concentration from titration data",
                "Handle titrations in which the acid and base do not react in a 1:1 ratio"
            ),
            definitions = listOf(
                "Titre" to "The volume of solution delivered from a burette during a titration.",
                "Equivalence point" to "The point at which the acid and base have reacted completely in the ratio shown by the equation.",
                "Mole ratio" to "The ratio of the number of moles of acid to base taken from the balanced equation.",
                "Concentration" to "The amount of solute in moles present in one cubic decimetre of solution."
            ),
            formulas = listOf(
                "Titration relation" to "CaVa ÷ CbVb = na ÷ nb",
                "Moles" to "n = c × V",
                "Concentration" to "c = n ÷ V"
            ),
            workedExamples = listOf(
                we(
                    "Finding the concentration of an acid",
                    "25.0 cm³ of 0.10 mol/dm³ sodium hydroxide is neutralised by 20.0 cm³ of hydrochloric acid. Find the concentration of the acid.",
                    listOf(
                        "Write the equation: HCl + NaOH → NaCl + H₂O, so na ÷ nb = 1 ÷ 1.",
                        "Convert volumes to dm³: Va = 0.0200 dm³, Vb = 0.0250 dm³.",
                        "Using CaVa ÷ CbVb = na ÷ nb: Ca × 0.0200 ÷ (0.10 × 0.0250) = 1.",
                        "So Ca = 0.10 × 0.0250 ÷ 0.0200 = 0.125 mol/dm³."
                    )
                )
            ),
            misconceptions = listOf(
                "Forgetting to convert cm³ to dm³ before substituting into the formula.",
                "Ignoring the mole ratio when the acid and base do not react in a 1:1 ratio."
            ),
            examTips = listOf(
                "Write the balanced equation first so that you can read off the mole ratio.",
                "Show each step of the working and give the concentration in mol/dm³."
            ),
            practice = listOf(
                pq("In the relation CaVa ÷ CbVb = na ÷ nb, Va and Vb must be given in", listOf("cm³ and cm³", "grams", "the same consistent units", "degrees"), 2, "Provided both volumes use the same unit, the ratio is unaffected, but they must be consistent."),
                pq("25.0 cm³ of 0.10 mol/dm³ NaOH is neutralised by 25.0 cm³ of HCl. The concentration of the acid is", listOf("0.10 mol/dm³", "0.20 mol/dm³", "0.05 mol/dm³", "0.25 mol/dm³"), 0, "The reaction is 1:1 and the volumes are equal, so the acid concentration is also 0.10 mol/dm³."),
                pq("The mole ratio of acid to base for H₂SO₄ reacting with NaOH is", listOf("1:1", "1:2", "2:1", "3:1"), 1, "H₂SO₄ + 2NaOH → Na₂SO₄ + 2H₂O, so one mole of acid reacts with two moles of base.")
            ),
            introduction = "Titration gives a set of accurate volume readings, and calculations turn those readings into a concentration. The key is the balanced equation, which fixes the ratio in which acid and base react. This lesson shows how to move confidently from the equation to the final answer.",
            detailedExplanation = "Acid-base titration calculations begin with the balanced equation, because it gives the mole ratio in which the acid and base react. The relation CaVa ÷ CbVb = na ÷ nb links the concentrations and volumes of the two solutions to that ratio. The first step is to write the equation and read off na and nb, the numbers of moles of H⁺ and OH⁻ involved. Then the volumes must be expressed in dm³, either by converting cm³ to dm³ or by using the same unit for both. If one concentration and both volumes are known, the unknown concentration can be found directly, or the moles can be calculated with n = c × V and then the ratio applied. For diprotic acids such as sulphuric acid the ratio is not 1:1, so the equation must not be ignored. Showing each step, with units, secures full method marks even if an arithmetic slip occurs."
        ),

        "SS2|Third Term|Qualitative Analysis: Common Ions" to LessonTemplate(
            subtopics = listOf("Tests for cations", "Tests for anions", "Using sodium hydroxide solution", "Confirmatory tests"),
            objectives = listOf(
                "Identify common cations from their reaction with sodium hydroxide solution",
                "Identify common anions using suitable reagents",
                "Describe confirmatory tests for particular ions",
                "Record each test together with its observation"
            ),
            definitions = listOf(
                "Cation" to "A positively charged ion such as Cu²⁺, Fe²⁺, Zn²⁺, Pb²⁺ or NH₄⁺.",
                "Anion" to "A negatively charged ion such as Cl⁻, SO₄²⁻, CO₃²⁻ or NO₃⁻.",
                "Confirmatory test" to "A further test carried out to be certain of the identity of an ion after an initial test.",
                "Amphoteric hydroxide" to "A hydroxide that dissolves in excess sodium hydroxide solution, such as that of zinc or lead."
            ),
            formulas = listOf(
                "Copper(II) hydroxide" to "Cu²⁺ + 2OH⁻ → Cu(OH)₂ (pale blue precipitate)",
                "Chloride test" to "Ag⁺ + Cl⁻ → AgCl (white precipitate)",
                "Sulphate test" to "Ba²⁺ + SO₄²⁻ → BaSO₄ (white precipitate)"
            ),
            workedExamples = listOf(
                we(
                    "Identifying an unknown cation",
                    "Adding sodium hydroxide solution to a colourless solution of an unknown salt gives a white precipitate that dissolves when excess sodium hydroxide is added. Suggest the cation present.",
                    listOf(
                        "A white precipitate with sodium hydroxide shows a metal hydroxide that is not copper, iron or another coloured ion.",
                        "The precipitate dissolving in excess sodium hydroxide shows an amphoteric hydroxide.",
                        "Zinc and lead hydroxides are the common white amphoteric hydroxides.",
                        "The cation is therefore Zn²⁺ or Pb²⁺, and a further test would be used to decide between them."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the silver nitrate test for a chloride works without acidifying the solution; dilute nitric acid must be added first.",
                "Believing every white precipitate is the same compound, so that coloured and confirmatory tests are unnecessary."
            ),
            examTips = listOf(
                "Give the colour of each precipitate as well as the reagent used.",
                "Acidify with dilute nitric acid before adding silver nitrate to test for halides."
            ),
            practice = listOf(
                pq("Adding sodium hydroxide solution to a solution of copper(II) ions gives a", listOf("white precipitate", "blue precipitate", "green precipitate", "brown precipitate"), 1, "Copper(II) hydroxide is a pale blue precipitate."),
                pq("A white precipitate with acidified barium chloride solution shows the presence of", listOf("chloride ions", "carbonate ions", "nitrate ions", "sulphate ions"), 3, "Barium ions give a white precipitate of barium sulphate with sulphate ions."),
                pq("A metal hydroxide that dissolves in excess sodium hydroxide solution is", listOf("zinc hydroxide", "copper(II) hydroxide", "iron(II) hydroxide", "iron(III) hydroxide"), 0, "Zinc hydroxide is amphoteric and dissolves in excess sodium hydroxide.")
            ),
            introduction = "Once the general ideas of qualitative analysis are known, the next step is to learn the specific tests for common ions. Coloured precipitates formed by adding reagents act as fingerprints for different cations and anions. This lesson collects the tests most often met in the laboratory and the confirmations that make identification certain.",
            detailedExplanation = "Many cations can be identified by adding sodium hydroxide solution and noting the colour of the precipitate formed. Copper(II) ions give a pale blue precipitate, iron(II) ions a dirty green one and iron(III) ions a reddish brown one, while zinc and lead ions give white precipitates that dissolve in excess sodium hydroxide. Ammonium ions give no precipitate but produce ammonia gas on warming, which can be detected by its smell or effect on moist red litmus. Anions are identified by their own reagents: chloride ions give a white precipitate of silver chloride with acidified silver nitrate, sulphate ions give a white precipitate of barium sulphate with acidified barium chloride, and carbonate ions give carbon dioxide with dilute acid. Because several precipitates are white, a confirmatory test is added to be certain of the identity. Recording each test together with its exact observation makes the identification clear."
        ),

        "SS2|Third Term|Water Purification and Chlorination" to LessonTemplate(
            subtopics = listOf("Stages of purification", "Sedimentation and filtration", "Chlorination and disinfection", "Other purification methods"),
            objectives = listOf(
                "Describe the stages of purifying a public water supply",
                "Explain the roles of sedimentation and filtration",
                "Explain how chlorination makes water safe to drink",
                "Compare chlorination with other disinfection methods"
            ),
            definitions = listOf(
                "Chlorination" to "The addition of chlorine to water to kill disease-causing micro-organisms.",
                "Sedimentation" to "Allowing suspended solids in water to settle to the bottom as sludge.",
                "Filtration" to "Passing water through beds of sand and gravel to remove remaining suspended particles.",
                "Disinfection" to "The process of destroying harmful micro-organisms in water."
            ),
            formulas = listOf(
                "Chlorine with water" to "Cl₂ + H₂O → HCl + HOCl",
                "Hypochlorous acid equilibrium" to "HOCl ⇌ H⁺ + OCl⁻",
                "Evaporation of water" to "H₂O(l) → H₂O(g)"
            ),
            workedExamples = listOf(
                we(
                    "From river water to tap water",
                    "Describe the main stages by which river water is purified for a town supply and state the purpose of each.",
                    listOf(
                        "Screening removes large floating objects such as leaves, twigs and plastic.",
                        "Sedimentation, often helped by adding alum, allows fine suspended solids to settle as sludge.",
                        "Filtration through beds of sand and gravel removes the remaining small particles.",
                        "Chlorination kills disease-causing micro-organisms, after which the water is stored and piped to homes."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking chlorination removes dissolved salts or softens water; it disinfects water but does not desalinate or soften it.",
                "Believing chlorine and chlorine-treated water are the same as pure water; chlorinated water still contains dissolved substances."
            ),
            examTips = listOf(
                "List the purification stages in the correct order.",
                "State that chlorine kills micro-organisms rather than removing every impurity."
            ),
            practice = listOf(
                pq("Chlorine is added to a public water supply mainly to", listOf("soften the water", "remove suspended sand", "kill harmful micro-organisms", "add minerals"), 2, "Chlorine disinfects the water by destroying disease-causing organisms."),
                pq("Suspended solid particles in water are mainly removed by", listOf("sedimentation and filtration", "chlorination", "distillation only", "boiling"), 0, "Settling and filtering separate the suspended solids from the water."),
                pq("The substance that disinfects water when chlorine is added is", listOf("sodium chloride", "hypochlorous acid", "calcium carbonate", "hydrogen gas"), 1, "Chlorine reacts with water to form hypochlorous acid, which kills micro-organisms.")
            ),
            introduction = "Water taken directly from a river or lake is not safe to drink, because it carries suspended solids and harmful micro-organisms. Purification removes these in a series of careful stages, the last of which is disinfection. Chlorination is the most widely used disinfecting step, and understanding it shows how chemistry protects public health.",
            detailedExplanation = "Purifying a public water supply is carried out in linked stages, each removing a particular kind of impurity. Screening removes large floating objects, and sedimentation then lets fine suspended solids settle to the bottom, often helped by adding alum to make the particles clump together. The partly cleared water is filtered through beds of sand and gravel, which trap the remaining small particles and some micro-organisms. The final stage is disinfection, usually by chlorination: chlorine reacts with water to form hypochlorous acid, which destroys disease-causing bacteria and viruses, though sufficient chlorine must remain to keep the water safe while it travels through pipes. Chlorination does not soften the water or remove dissolved salts, so it is combined with the earlier physical stages rather than replacing them. Other methods such as boiling, ozone treatment and ultraviolet light also disinfect water, but chlorination is preferred for large supplies because it is cheap, simple and leaves a lasting protective effect."
        ),

        "SS2|Third Term|Energy Changes in Reactions" to LessonTemplate(
            subtopics = listOf("Exothermic and endothermic reactions", "Energy level diagrams", "Bond breaking and bond forming", "Measuring energy changes"),
            objectives = listOf(
                "Distinguish exothermic from endothermic reactions",
                "Interpret a simple energy level diagram",
                "Explain energy changes in terms of bond breaking and bond forming",
                "Describe how energy changes can be measured"
            ),
            definitions = listOf(
                "Exothermic reaction" to "A reaction that releases heat energy to the surroundings, so the temperature rises.",
                "Endothermic reaction" to "A reaction that absorbs heat energy from the surroundings, so the temperature falls.",
                "Enthalpy change" to "The heat energy taken in or released in a reaction at constant pressure, given the symbol ΔH.",
                "Activation energy" to "The minimum energy that colliding particles need before a reaction can start."
            ),
            formulas = listOf(
                "Enthalpy change" to "ΔH = energy of products − energy of reactants",
                "Bond energy relation" to "ΔH = energy used to break bonds − energy released forming bonds",
                "Heat measured" to "Q = mcΔT"
            ),
            workedExamples = listOf(
                we(
                    "Deciding whether a reaction is exothermic",
                    "When methane burns, the products lie lower in energy than the reactants. State whether the reaction is exothermic and give the sign of ΔH.",
                    listOf(
                        "ΔH = energy of products − energy of reactants.",
                        "The products lie lower than the reactants, so this difference is negative.",
                        "Energy released to the surroundings means the reaction is exothermic.",
                        "So the reaction is exothermic and ΔH is negative."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking that breaking bonds releases energy; breaking bonds absorbs energy, while forming new bonds releases it.",
                "Believing that an exothermic reaction cannot be dangerous; many release their heat very rapidly."
            ),
            examTips = listOf(
                "State the sign of ΔH as well as the word exothermic or endothermic.",
                "Link exothermic reactions to products of lower energy than the reactants."
            ),
            practice = listOf(
                pq("A reaction that releases heat to the surroundings is", listOf("endothermic", "exothermic", "neutral", "reversible"), 1, "Releasing heat to the surroundings makes a reaction exothermic."),
                pq("In a chemical reaction, bond breaking", listOf("releases energy", "does nothing", "creates atoms", "absorbs energy"), 3, "Energy must be supplied to break bonds, so bond breaking absorbs energy."),
                pq("For an exothermic reaction, the value of ΔH is", listOf("negative", "positive", "zero", "undefined"), 0, "Energy is released, so ΔH is negative.")
            ),
            introduction = "Every chemical reaction is accompanied by a change in energy, even if that change is not obvious. Some reactions release heat and make things warmer, while others absorb heat and make things colder. Studying energy changes explains why fuels burn to warm us and why some cold packs work without refrigeration.",
            detailedExplanation = "Chemical reactions either release energy to the surroundings or absorb energy from them. A reaction that releases heat is exothermic and causes the temperature to rise, whereas a reaction that absorbs heat is endothermic and causes the temperature to fall. The energy change is described by the enthalpy change ΔH, which equals the energy of the products minus the energy of the reactants and is negative for exothermic reactions and positive for endothermic ones. On an energy level diagram the reactants and products are shown at different heights with a peak between them, and the height of that peak from the reactants is the activation energy. Energy changes can be explained in terms of bonds: breaking bonds absorbs energy, while forming new bonds releases it, so a reaction is exothermic when more energy is released than absorbed. The heat involved in a reaction can be measured in a calorimeter from the temperature change using Q = mcΔT."
        )
    )
}
