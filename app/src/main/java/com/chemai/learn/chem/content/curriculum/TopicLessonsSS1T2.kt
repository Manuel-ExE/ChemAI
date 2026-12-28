package com.chemai.learn.chem.content.curriculum

/**
 * Topic-specific lessons for SS1 Second Term, one entry per syllabus topic.
 * Keys are stable strings of the form `"<LEVEL>|<Term>|<Title>"`, matching
 * [ChemTopic.level], [ChemTopic.term] and [ChemTopic.title] exactly.
 */
internal object TopicLessonsSS1T2 {

    val all: Map<String, LessonTemplate> = mapOf(

        "SS1|Second Term|Gas Laws" to LessonTemplate(
            subtopics = listOf("Boyle's law", "Charles's law", "The combined gas law", "The ideal gas equation"),
            objectives = listOf(
                "State Boyle's law and use it in calculations",
                "State Charles's law and apply it to gas problems",
                "Solve problems with the combined gas equation",
                "Convert temperatures between Celsius and Kelvin"
            ),
            definitions = listOf(
                "Boyle's law" to "The volume of a fixed mass of gas is inversely proportional to its pressure at constant temperature.",
                "Charles's law" to "The volume of a fixed mass of gas is directly proportional to its absolute temperature at constant pressure.",
                "Absolute zero" to "The temperature −273 °C, or 0 K, at which the volume of an ideal gas would become zero.",
                "Ideal gas" to "A gas that obeys the gas laws exactly at all temperatures and pressures."
            ),
            formulas = listOf(
                "Boyle's law" to "P₁V₁ = P₂V₂",
                "Charles's law" to "V₁ / T₁ = V₂ / T₂",
                "Combined gas law" to "P₁V₁ / T₁ = P₂V₂ / T₂",
                "Ideal gas equation" to "PV = nRT"
            ),
            workedExamples = listOf(
                we(
                    "Applying the combined gas law",
                    "A fixed mass of gas occupies 300 cm³ at 27 °C and 1 atm. Find its volume at 127 °C and 2 atm.",
                    listOf(
                        "Convert the temperatures to kelvin: T₁ = 27 + 273 = 300 K and T₂ = 127 + 273 = 400 K.",
                        "Use the combined gas law P₁V₁ / T₁ = P₂V₂ / T₂ and rearrange for V₂ = P₁V₁T₂ / (P₂T₁).",
                        "Substitute the values: V₂ = (1 × 300 × 400) / (2 × 300) = 120000 / 600 = 200 cm³."
                    )
                )
            ),
            misconceptions = listOf(
                "Using Celsius temperatures directly in the gas equations — always convert to kelvin first.",
                "Mixing up Boyle's and Charles's laws; check which two quantities are held constant."
            ),
            examTips = listOf(
                "Always change given temperatures from °C to K by adding 273.",
                "Name the gas law you are using before substituting values into it."
            ),
            practice = listOf(
                pq("For a fixed mass of gas at constant temperature, doubling the pressure will", listOf("double the volume", "halve the volume", "leave the volume unchanged", "quadruple the volume"), 1, "Boyle's law: volume is inversely proportional to pressure, so doubling the pressure halves the volume."),
                pq("A gas occupies 200 cm³ at 27 °C. Its volume at 327 °C at constant pressure is", listOf("100 cm³", "200 cm³", "400 cm³", "600 cm³"), 2, "V₂ = V₁T₂ / T₁ = 200 × 600 / 300 = 400 cm³."),
                pq("Which temperature is equal to 0 K?", listOf("−273 °C", "0 °C", "273 °C", "−100 °C"), 0, "0 K on the absolute scale corresponds to −273 °C."),
                pq("The ideal gas equation PV = nRT requires the temperature to be in", listOf("degrees Celsius", "kelvin", "Fahrenheit", "any convenient unit"), 1, "T in the ideal gas equation is always the absolute temperature in kelvin.")
            ),
            introduction = "The gas laws describe how the volume, pressure and temperature of a fixed mass of gas are linked. They allow us to predict what happens to a gas when it is heated, cooled or compressed, and they explain effects such as a balloon shrinking in the cold.",
            detailedExplanation = "Boyle's law states that at constant temperature the volume of a fixed mass of gas is inversely proportional to its pressure, so the product PV stays constant. Charles's law states that at constant pressure the volume is directly proportional to the absolute temperature measured in kelvin. Combining the two relations gives the combined gas law P₁V₁ / T₁ = P₂V₂ / T₂, which works when pressure, volume and temperature all change. For one mole of an ideal gas the same ideas lead to PV = nRT, where R is the universal gas constant. Temperature must always be on the absolute scale, because at absolute zero the volume of an ideal gas tends to zero. In solving problems, list the known quantities, convert temperatures to kelvin and then substitute into the correct equation."
        ),

        "SS1|Second Term|Mole Concept and Avogadro Constant" to LessonTemplate(
            subtopics = listOf("The mole as a unit of amount", "The Avogadro constant", "Molar mass", "Molar volume of gases"),
            objectives = listOf(
                "Define the mole and the Avogadro constant",
                "Convert mass to moles using molar mass",
                "Calculate the number of particles in a sample",
                "Use molar volume in gas calculations"
            ),
            definitions = listOf(
                "Mole" to "The amount of substance that contains as many elementary entities as there are atoms in 12 g of carbon-12.",
                "Avogadro constant" to "The number of particles in one mole, equal to 6.02 × 10²³ per mole.",
                "Molar mass" to "The mass of one mole of a substance, in grams per mole.",
                "Molar volume" to "The volume occupied by one mole of any gas at s.t.p., equal to 22.4 dm³."
            ),
            formulas = listOf(
                "Moles from mass" to "n = m / M",
                "Particles from moles" to "N = n × L,  L = 6.02 × 10²³",
                "Moles from gas volume at s.t.p." to "n = V / 22.4"
            ),
            workedExamples = listOf(
                we(
                    "Calculating moles and molecules",
                    "Find the number of moles and the number of molecules in 36 g of water (H₂O, M = 18 g/mol).",
                    listOf(
                        "Molar mass of H₂O = (2 × 1) + 16 = 18 g/mol.",
                        "Moles n = m / M = 36 / 18 = 2 mol.",
                        "Number of molecules N = n × L = 2 × 6.02 × 10²³ = 1.204 × 10²⁴ molecules."
                    )
                )
            ),
            misconceptions = listOf(
                "Confusing moles with molecules; one mole contains 6.02 × 10²³ particles, not a single one.",
                "Using the atomic mass of an element instead of the molar mass of the compound when the formula has several atoms."
            ),
            examTips = listOf(
                "Write the unit mol beside every answer to show it is an amount of substance.",
                "For gas volumes at s.t.p. divide by 22.4 dm³ to obtain the number of moles."
            ),
            practice = listOf(
                pq("The number of moles in 4 g of helium (M = 4 g/mol) is", listOf("0.25 mol", "1 mol", "4 mol", "16 mol"), 1, "n = m / M = 4 / 4 = 1 mol."),
                pq("How many atoms are in 0.5 mol of carbon?", listOf("6.02 × 10²³", "3.01 × 10²³", "1.204 × 10²⁴", "0.5"), 1, "N = 0.5 × 6.02 × 10²³ = 3.01 × 10²³ atoms."),
                pq("The volume of 0.5 mol of a gas at s.t.p. is", listOf("22.4 dm³", "44.8 dm³", "11.2 dm³", "5.6 dm³"), 2, "0.5 × 22.4 = 11.2 dm³."),
                pq("The Avogadro constant is the number of", listOf("grams in a mole", "particles in a mole", "atoms in 1 g", "litres in a mole"), 1, "It is the number of particles, 6.02 × 10²³, contained in one mole.")
            ),
            introduction = "The mole is the chemist's counting unit, allowing very large numbers of atoms and molecules to be handled as simple whole numbers. The Avogadro constant links the mass of a sample to the number of particles it actually contains.",
            detailedExplanation = "Chemists cannot count individual atoms, so they use a unit of amount called the mole. One mole is the amount of substance containing exactly 6.02 × 10²³ particles, a number known as the Avogadro constant. The mass of one mole of a substance is its molar mass, found by adding the relative atomic masses in its formula. Dividing a given mass by the molar mass gives the number of moles present, and multiplying the moles by the Avogadro constant gives the actual number of particles. For gases, one mole occupies about 22.4 dm³ at standard temperature and pressure, which makes gas volumes easy to convert into moles. These relationships connect mass, particle number and gas volume in a single consistent picture. Careful book-keeping of units keeps the calculations reliable."
        ),

        "SS1|Second Term|Separation Techniques" to LessonTemplate(
            subtopics = listOf("Filtration and evaporation", "Distillation", "Chromatography", "Sublimation and magnetic separation"),
            objectives = listOf(
                "Explain why mixtures need separating",
                "Choose a suitable method for a given mixture",
                "Describe the apparatus used in filtration and distillation",
                "Interpret a simple chromatogram"
            ),
            definitions = listOf(
                "Filtration" to "A method of separating an insoluble solid from a liquid using a filter paper.",
                "Distillation" to "The separation of a solvent from a solution by boiling it and then condensing the vapour.",
                "Chromatography" to "A technique that separates dissolved substances according to how far they travel over a medium.",
                "Sublimation" to "The direct change of a solid into a gas on heating, without passing through the liquid state."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Separating sand from salt",
                    "Describe how you would obtain dry sand and dry salt from a mixture of sand and common salt.",
                    listOf(
                        "Add water and stir: the salt dissolves while the sand does not.",
                        "Filter the mixture, so the sand is trapped by the filter paper as the residue.",
                        "Wash and dry the sand; the filtrate now contains dissolved salt.",
                        "Evaporate the filtrate to dryness, or to the point of crystallisation, to recover the salt."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking filtration separates dissolved solids too; it only removes insoluble solids.",
                "Believing filter paper can separate two liquids; that requires a separating funnel."
            ),
            examTips = listOf(
                "Name both the apparatus and the property used, for example distillation separates liquids of different boiling points.",
                "State what collects at each stage: residue on the filter paper and filtrate in the flask."
            ),
            practice = listOf(
                pq("Which method separates a mixture of two liquids with different boiling points?", listOf("Filtration", "Sublimation", "Fractional distillation", "Magnetic separation"), 2, "Fractional distillation uses the difference in boiling point."),
                pq("A mixture of iodine and sand is best separated by", listOf("filtration", "sublimation", "distillation", "chromatography"), 1, "Iodine sublimes on gentle heating, leaving the sand behind."),
                pq("In chromatography the substance that travels furthest up the paper is", listOf("The most soluble one", "The least soluble one", "The heaviest one", "The coloured one only"), 0, "The more soluble a component is, the further the solvent carries it."),
                pq("The clear liquid that passes through the filter paper is called the", listOf("residue", "filtrate", "distillate", "sublimate"), 1, "The liquid passing through is the filtrate, while the solid left behind is the residue.")
            ),
            introduction = "Most natural materials are mixtures, so chemists need reliable ways to separate them into pure substances. The method chosen depends on differences in properties such as solubility, boiling point, particle size or magnetism.",
            detailedExplanation = "A separation technique works because the components of a mixture differ in some physical property. Filtration separates an insoluble solid from a liquid, leaving the solid as the residue on the filter paper and the liquid as the filtrate. Evaporation or crystallisation recovers a dissolved solid from its solution. Simple distillation boils off a solvent and condenses it, while fractional distillation separates liquids with different boiling points, as in refining crude oil. Chromatography separates dissolved substances according to how strongly they are adsorbed and how soluble they are in the moving solvent. Sublimation separates a solid that turns directly into vapour, and a magnet removes magnetic materials such as iron. Choosing the right method is simply a matter of matching it to the property that differs between the components."
        ),

        "SS1|Second Term|Acids" to LessonTemplate(
            subtopics = listOf("Definition of acids", "Properties of acids", "Strong and weak acids", "Acids in everyday life"),
            objectives = listOf(
                "Define an acid as a proton donor",
                "List the physical properties of acids",
                "Distinguish strong acids from weak acids",
                "Relate acids to familiar everyday substances"
            ),
            definitions = listOf(
                "Acid" to "A substance that donates hydrogen ions, which are protons, in water.",
                "Strong acid" to "An acid that ionises completely in water, such as hydrochloric or sulphuric acid.",
                "Weak acid" to "An acid that ionises only partially in water, such as ethanoic or carbonic acid.",
                "Basicity of an acid" to "The number of replaceable hydrogen ions in one molecule of the acid."
            ),
            formulas = listOf(
                "Ionisation of an acid" to "HCl → H⁺ + Cl⁻",
                "Acid and metal" to "acid + metal → salt + hydrogen",
                "Acid and base" to "acid + base → salt + water"
            ),
            workedExamples = listOf(
                we(
                    "Reaction of an acid with a metal",
                    "Write the balanced equation for the reaction of dilute hydrochloric acid with magnesium and name the products.",
                    listOf(
                        "The metal displaces hydrogen from the acid: Mg + 2HCl → MgCl₂ + H₂.",
                        "The salt formed is magnesium chloride, and the gas released is hydrogen.",
                        "Check the balance: one Mg atom, two Cl atoms and two H atoms appear on each side."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking all acids are dangerous; weak acids such as ethanoic acid occur in vinegar and are safe to eat.",
                "Believing acid strength equals concentration; a dilute strong acid is not the same as a concentrated weak acid."
            ),
            examTips = listOf(
                "Justify strength of an acid using ionisation: complete for strong acids and partial for weak ones.",
                "When naming a salt, combine the metal with the stem of the acid's name, so hydrochloric acid gives a chloride."
            ),
            practice = listOf(
                pq("An acid is best defined as a substance that", listOf("accepts protons", "donates protons", "accepts electrons", "donates electrons"), 1, "An acid donates hydrogen ions, which are protons."),
                pq("Which pair contains only strong acids?", listOf("Hydrochloric and sulphuric", "Ethanoic and carbonic", "Carbonic and citric", "Ethanoic and citric"), 0, "Hydrochloric and sulphuric acids ionise completely in water."),
                pq("The gas produced when a dilute acid reacts with zinc is", listOf("oxygen", "chlorine", "hydrogen", "carbon dioxide"), 2, "Metals above hydrogen displace hydrogen gas from dilute acids."),
                pq("The basicity of H₂SO₄ is", listOf("1", "2", "3", "4"), 1, "Sulphuric acid has two replaceable hydrogen ions.")
            ),
            introduction = "Acids are among the most familiar chemicals, found in citrus fruits, vinegar and car batteries. They share a set of properties that arise from their ability to release hydrogen ions in water.",
            detailedExplanation = "In water an acid releases hydrogen ions, which are protons, and these are responsible for all acidic behaviour. A strong acid such as hydrochloric acid ionises completely, so almost every molecule produces an ion, while a weak acid such as ethanoic acid ionises only partially and forms an equilibrium. Acids turn blue litmus red, have a sour taste and react with reactive metals to give hydrogen gas. They also react with bases and carbonates to form a salt and water, or a salt, water and carbon dioxide. The basicity of an acid is the number of replaceable hydrogen ions it contains, which decides how many moles of base it can neutralise. Concentration tells us how much acid is dissolved, whereas strength describes how fully it ionises, and the two ideas are quite separate."
        ),

        "SS1|Second Term|Bases and Salts" to LessonTemplate(
            subtopics = listOf("Bases and alkalis", "Properties of bases", "Types of salts", "Preparation of salts"),
            objectives = listOf(
                "Define a base and an alkali",
                "State the properties of bases",
                "Classify salts as normal, acid or basic",
                "Describe the preparation of a soluble salt"
            ),
            definitions = listOf(
                "Base" to "A substance that accepts hydrogen ions, or a metal oxide or hydroxide that reacts with an acid to form a salt and water.",
                "Alkali" to "A base that is soluble in water and produces hydroxide ions, such as sodium hydroxide.",
                "Salt" to "The compound formed when the hydrogen of an acid is replaced by a metal or ammonium ion.",
                "Normal salt" to "A salt in which all the replaceable hydrogen ions of the acid have been replaced by metal ions."
            ),
            formulas = listOf(
                "Base and acid" to "base + acid → salt + water",
                "Alkali ionisation" to "NaOH → Na⁺ + OH⁻",
                "Ammonium salt formation" to "NH₃ + HCl → NH₄Cl"
            ),
            workedExamples = listOf(
                we(
                    "Preparing copper(II) sulphate crystals",
                    "Outline how a soluble salt such as copper(II) sulphate can be prepared from copper(II) oxide and dilute sulphuric acid.",
                    listOf(
                        "Warm the dilute sulphuric acid and add copper(II) oxide in small portions until it is in excess.",
                        "Filter the mixture to remove the unreacted excess copper(II) oxide.",
                        "Evaporate the filtrate to the point of crystallisation and allow it to cool.",
                        "Filter off, wash and dry the blue copper(II) sulphate crystals."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking every base is an alkali; only bases that dissolve in water are alkalis.",
                "Believing salt always means table salt, when in fact many salts exist with different formulae."
            ),
            examTips = listOf(
                "For a soluble salt use the excess-solid method, then filter and crystallise the filtrate.",
                "Balance the equation and name the salt using the metal plus the stem of the acid's name."
            ),
            practice = listOf(
                pq("Which of these is an alkali?", listOf("Copper(II) oxide", "Sodium hydroxide", "Iron(II) oxide", "Zinc carbonate"), 1, "Sodium hydroxide dissolves in water to give OH⁻ ions, so it is an alkali."),
                pq("A base is a substance that", listOf("accepts protons", "donates protons", "donates electrons", "has no hydrogen"), 0, "A base accepts hydrogen ions, which are protons."),
                pq("The reaction between an acid and a base produces", listOf("a salt and hydrogen", "a salt and water", "a salt and oxygen", "only water"), 1, "Neutralisation gives a salt and water."),
                pq("In preparing a soluble salt from an insoluble base, the base is added in excess in order to", listOf("ensure all the acid is used up", "speed up cooling", "colour the solution", "produce hydrogen"), 0, "Excess base ensures all the acid reacts, and the left-over solid is filtered off.")
            ),
            introduction = "Bases are the chemical opposites of acids and include household substances such as soap, lime and bicarbonate of soda. When a base reacts with an acid the two cancel out in a reaction called neutralisation that produces a salt and water.",
            detailedExplanation = "A base is a proton acceptor, and a metal oxide or hydroxide acts as a base by reacting with an acid to form a salt and water. When such a base dissolves in water to give hydroxide ions it is called an alkali, which is why soluble hydroxides such as sodium hydroxide are alkalis. The salt produced is formed when the hydrogen ions of the acid are replaced by metal or ammonium ions. A normal salt has all its replaceable hydrogen replaced, an acid salt still contains replaceable hydrogen, and a basic salt still contains hydroxide. To prepare a soluble salt you react the acid with an excess of an insoluble base, filter off the left-over solid, then evaporate and cool the solution so that crystals form. Insoluble salts, by contrast, are made by mixing two solutions in a precipitation reaction."
        ),

        "SS1|Second Term|pH and Indicators" to LessonTemplate(
            subtopics = listOf("The pH scale", "Measuring pH", "Common indicators", "pH in everyday life"),
            objectives = listOf(
                "State the range of the pH scale",
                "Classify solutions as acidic, neutral or alkaline",
                "Describe the colour changes of indicators",
                "Relate pH to everyday examples"
            ),
            definitions = listOf(
                "pH" to "A number that measures the concentration of hydrogen ions in a solution, showing how acidic or alkaline it is.",
                "pH scale" to "A scale from 0 to 14 in which values below 7 are acidic, 7 is neutral and values above 7 are alkaline.",
                "Indicator" to "A dye that changes colour according to the pH of the solution it is placed in.",
                "Universal indicator" to "A mixture of dyes that gives a range of colours showing the approximate pH of a solution."
            ),
            formulas = listOf(
                "Approximate pH" to "pH = −log₁₀[H⁺]"
            ),
            workedExamples = listOf(
                we(
                    "Interpreting pH values",
                    "A solution has a hydrogen ion concentration of 0.001 mol/dm³. Work out its pH and say whether it is acidic or alkaline.",
                    listOf(
                        "Write the concentration in powers of ten: 0.001 mol/dm³ = 1 × 10⁻³ mol/dm³.",
                        "Apply the definition: pH = −log₁₀(1 × 10⁻³) = 3.",
                        "A pH of 3 is below 7, so the solution is acidic."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a higher pH number means a stronger acid; it is the opposite, since a lower pH is more acidic.",
                "Believing all indicators behave the same; different indicators change colour over different pH ranges."
            ),
            examTips = listOf(
                "Remember the key pH values: a strong acid is near 1, neutral is 7 and a strong alkali is near 13 to 14.",
                "Name the indicator and state its exact colour change to gain full marks when either is asked for."
            ),
            practice = listOf(
                pq("A solution with pH 2 is", listOf("strongly acidic", "weakly acidic", "neutral", "alkaline"), 0, "Values below 7 are acidic, so pH 2 is strongly acidic."),
                pq("Which pH value represents a neutral solution at 25 °C?", listOf("0", "3", "7", "14"), 2, "Pure water and neutral solutions have pH 7 at 25 °C."),
                pq("Methyl orange turns which colour in an acid?", listOf("yellow", "red", "blue", "green"), 1, "Methyl orange is red in acid and yellow in alkali."),
                pq("As the hydrogen ion concentration of a solution increases, its pH", listOf("increases", "decreases", "stays the same", "becomes 14"), 1, "More hydrogen ions give a lower pH value.")
            ),
            introduction = "The pH scale tells us how acidic or alkaline a solution is by reflecting its hydrogen ion concentration. It runs from 0 to 14 and can be measured with indicators, pH papers or a meter.",
            detailedExplanation = "The pH of a solution is a measure of the concentration of hydrogen ions it contains, written on a scale that usually runs from 0 to about 14. Solutions with a pH below 7 are acidic, a pH of exactly 7 is neutral as in pure water, and values above 7 are alkaline. Because the scale is logarithmic, a change of one unit means a tenfold change in hydrogen ion concentration, so pH 3 is ten times more acidic than pH 4. Indicators are dyes that change colour at definite pH values; litmus turns red in acid and blue in alkali, whereas universal indicator shows a complete range of colours from red through green to purple. A pH meter gives a more precise reading than an indicator and is used when accuracy matters. The same principles explain why soil pH matters to farmers and why our blood is carefully kept slightly alkaline."
        ),

        "SS1|Second Term|Water and Hardness" to LessonTemplate(
            subtopics = listOf("Water as a solvent", "Types of hardness", "Causes of hardness", "Removing hardness"),
            objectives = listOf(
                "State the properties of water as a solvent",
                "Distinguish temporary from permanent hardness",
                "Explain the causes of water hardness",
                "Describe methods of softening water"
            ),
            definitions = listOf(
                "Hard water" to "Water containing dissolved calcium or magnesium ions that lather poorly with soap.",
                "Temporary hardness" to "Hardness caused by dissolved calcium or magnesium hydrogencarbonate, which is removed by boiling.",
                "Permanent hardness" to "Hardness caused by dissolved calcium or magnesium sulphates or chlorides, which boiling does not remove.",
                "Soft water" to "Water that lathers readily with soap because it contains few or no calcium or magnesium ions."
            ),
            formulas = listOf(
                "Temporary hardness removed by heat" to "Ca(HCO₃)₂ →(heat) CaCO₃ + H₂O + CO₂"
            ),
            workedExamples = listOf(
                we(
                    "Distinguishing temporary and permanent hardness",
                    "A sample of hard water forms a lather only after long shaking with soap. On boiling it becomes soft. Which type of hardness does it have and how could it be removed?",
                    listOf(
                        "Hardness that disappears on boiling is temporary hardness.",
                        "It is caused by calcium or magnesium hydrogencarbonate ions.",
                        "Boiling breaks these down into an insoluble carbonate, water and carbon dioxide.",
                        "Other removal methods include adding washing soda or passing the water through an ion-exchange resin."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking boiling removes all hardness; it only removes temporary hardness.",
                "Believing hard water is unsafe; it is safe to drink and may even supply useful minerals."
            ),
            examTips = listOf(
                "Link the type of hardness to the anion present: hydrogencarbonate for temporary and sulphate or chloride for permanent.",
                "Name one softening method and briefly say how it works."
            ),
            practice = listOf(
                pq("Temporary hardness of water is caused by", listOf("calcium hydrogencarbonate", "calcium sulphate", "sodium chloride", "magnesium sulphate"), 0, "Hydrogencarbonates of calcium or magnesium cause temporary hardness."),
                pq("Which method removes permanent hardness?", listOf("boiling", "adding washing soda", "simple filtering", "letting it stand"), 1, "Washing soda precipitates the calcium and magnesium ions responsible for permanent hardness."),
                pq("Hard water forms little lather with soap because", listOf("it is too cold", "calcium ions react with soap to form scum", "soap is too dilute", "it contains too much soap"), 1, "Ca²⁺ and Mg²⁺ ions form an insoluble scum with soap, which reduces the lather."),
                pq("Adding washing soda softens water by", listOf("precipitating calcium and magnesium ions", "removing chloride ions", "adding hydrogen ions", "raising the temperature"), 0, "Washing soda precipitates Ca²⁺ and Mg²⁺ ions as insoluble carbonates.")
            ),
            introduction = "Water is often called the universal solvent because it dissolves so many substances. As it flows over rocks it picks up calcium and magnesium salts, and this gives rise to what we call hard water.",
            detailedExplanation = "Water is a good solvent because its molecules are polar, allowing it to dissolve many ionic and covalent substances. Rainwater is naturally soft, but as it seeps through rocks containing limestone or gypsum it dissolves calcium and magnesium compounds. If the dissolved salts are hydrogencarbonates, the water has temporary hardness, which is removed simply by boiling because the hydrogencarbonates break down into insoluble carbonates. If the salts are sulphates or chlorides, the hardness is permanent and boiling has no effect. Hard water wastes soap because the calcium and magnesium ions form a scum, but it can be softened by adding washing soda, by adding slaked lime, or by passing it through an ion-exchange resin. Despite these inconveniences, hard water is safe and even beneficial because it supplies minerals such as calcium."
        ),

        "SS1|Second Term|Solubility and Crystallization" to LessonTemplate(
            subtopics = listOf("Meaning of solubility", "Saturated and unsaturated solutions", "Solubility curves", "Crystallisation"),
            objectives = listOf(
                "Define solubility",
                "Distinguish saturated from unsaturated solutions",
                "Interpret a solubility curve",
                "Describe how crystals are obtained"
            ),
            definitions = listOf(
                "Solubility" to "The mass of a solute that dissolves in 100 g of a solvent to form a saturated solution at a stated temperature.",
                "Saturated solution" to "A solution that cannot dissolve any more solute at that temperature.",
                "Unsaturated solution" to "A solution that can still dissolve more solute at that temperature.",
                "Crystallisation" to "The formation of solid crystals from a saturated solution as it cools or evaporates."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Finding solubility from data",
                    "At 20 °C, 36 g of sodium chloride saturates 100 g of water, while at 60 °C, 37 g saturates 100 g. Comment on how temperature affects the solubility of sodium chloride.",
                    listOf(
                        "Solubility is quoted per 100 g of water, so the given masses can be read directly.",
                        "At 20 °C the solubility is 36 g per 100 g and at 60 °C it is 37 g per 100 g.",
                        "The solubility increases only slightly with temperature, so the curve for sodium chloride is almost flat."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking solubility is fixed; it changes with temperature and with the solvent used.",
                "Confusing a concentrated solution with a saturated one, since a saturated solution can still be dilute."
            ),
            examTips = listOf(
                "State the temperature and the mass of water whenever you quote a solubility value.",
                "For cooling crystallisation, describe the steps: dissolve, saturate while hot, cool and filter the crystals."
            ),
            practice = listOf(
                pq("Solubility is usually expressed as the mass of solute in", listOf("100 g of solvent", "1 g of solvent", "1000 g of solute", "1 litre of solvent"), 0, "Solubility is the mass that dissolves in 100 g of solvent."),
                pq("A saturated solution at a given temperature", listOf("can dissolve more solute", "cannot dissolve more solute", "contains no solute", "is always concentrated"), 1, "A saturated solution holds as much solute as possible at that temperature."),
                pq("Crystals are best obtained from a saturated solution by", listOf("heating to dryness quickly", "slow cooling", "adding more water", "filtering at once"), 1, "Slow cooling allows large, pure crystals to form."),
                pq("For most solids, an increase in temperature causes solubility to", listOf("increase", "decrease", "stay constant", "become zero"), 0, "The solubility of most solids rises with temperature.")
            ),
            introduction = "Not every solid dissolves equally well, and the amount that dissolves depends strongly on temperature. Understanding solubility lets us prepare clean crystals of a substance and separate it from impurities.",
            detailedExplanation = "The solubility of a substance is the mass that dissolves in 100 g of solvent to make a saturated solution at a stated temperature. A solution that holds as much solute as possible at that temperature is saturated, while one that can still dissolve more is unsaturated, and one that holds more than expected is supersaturated. For most solids solubility increases as the temperature rises, and a solubility curve shows this relationship at a glance; a few substances such as calcium sulphate behave differently and become less soluble when heated. If a hot saturated solution is allowed to cool slowly, the solute comes out of solution and forms crystals in a process called crystallisation. Cooling slowly gives larger, purer crystals because impurities stay behind in the solution. Evaporation can also be used, but it suits substances whose solubility does not change much with temperature."
        ),

        "SS1|Second Term|Revision and Examination" to LessonTemplate(
            subtopics = listOf("Summarising the term's topics", "Structured examination questions", "Objective questions", "Examination technique"),
            objectives = listOf(
                "Recall the key definitions learnt during the term",
                "Apply calculations in examination questions",
                "Interpret data and tables accurately",
                "Present answers clearly under time pressure"
            ),
            definitions = listOf(
                "Structured question" to "A theory question that requires written explanations, equations or calculations in the spaces provided.",
                "Objective question" to "A multiple-choice question in which one option is correct and the others are distractors.",
                "Mole" to "The amount of substance containing 6.02 × 10²³ particles.",
                "Neutralisation" to "The reaction between an acid and a base to form a salt and water."
            ),
            formulas = listOf(
                "Moles from mass" to "n = m / M",
                "Concentration" to "C = n / V",
                "Percentage yield" to "yield % = (actual / theoretical) × 100"
            ),
            workedExamples = listOf(
                we(
                    "Planning an examination calculation",
                    "A candidate is asked for the number of moles in 9.8 g of sulphuric acid (H₂SO₄, M = 98 g/mol). Show the working an examiner expects.",
                    listOf(
                        "State the formula and the data: n = m / M with m = 9.8 g and M = 98 g/mol.",
                        "Substitute carefully: n = 9.8 / 98 = 0.1 mol.",
                        "Show the unit mol and underline the final answer for clarity."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking marks are given only for the final answer; method and units also score marks.",
                "Leaving hard questions blank, when a partial attempt often earns method marks."
            ),
            examTips = listOf(
                "Read the whole paper first and start with the questions you know best.",
                "Show all your working, keep the units, and share out the time roughly by the marks available."
            ),
            practice = listOf(
                pq("When answering a calculation question, you should first", listOf("write the final answer", "write the formula and the given data", "ignore the units", "guess the answer"), 1, "Stating the formula and data secures method marks."),
                pq("A multiple-choice question with four options normally has how many correct answers?", listOf("one", "two", "three", "four"), 0, "Standard objective questions have a single correct option."),
                pq("It is good examination practice to", listOf("spend all the time on one question", "start with the questions you find easiest", "write in pencil only", "leave all calculations till the last minute"), 1, "Answering easy questions first builds confidence and saves time."),
                pq("Marks for a calculation are usually awarded for", listOf("the working and the answer", "the answer only", "neat handwriting only", "the diagram only"), 0, "Method marks reward correct working even if the arithmetic slips.")
            ),
            introduction = "Revision brings together everything learnt during the term and helps you apply it in a timed examination. Good technique, such as reading questions carefully, showing working and managing time, turns knowledge into marks.",
            detailedExplanation = "Revision is most effective when it is active: summarising topics in your own words, solving past-style questions and checking your answers against the marking points. Definitions, equations and calculations are the parts most often examined, so they should be learnt precisely, including units and correct state symbols. Objective questions test quick recall, while structured questions reward clear explanations, balanced equations and full working, so always show the steps even when you can do the arithmetic mentally. In an examination, read the whole paper first, attempt the questions you know best, and keep an eye on the clock so that no section is left unattempted. Diagrams should be labelled, answers should be legible, and units should never be omitted. Finally, if time allows, recheck your calculations, since many marks are lost to simple slips."
        ),

        "SS1|Second Term|Relative Atomic Mass and Formula Mass" to LessonTemplate(
            subtopics = listOf("Relative atomic mass", "Relative molecular mass", "Formula mass", "Isotopes and average mass"),
            objectives = listOf(
                "Define relative atomic mass",
                "Calculate relative molecular mass",
                "Calculate the formula mass of ionic compounds",
                "Use isotope abundances to find average atomic mass"
            ),
            definitions = listOf(
                "Relative atomic mass" to "The average mass of the atoms of an element compared with one-twelfth of the mass of a carbon-12 atom.",
                "Relative molecular mass" to "The sum of the relative atomic masses of the atoms in a molecule.",
                "Formula mass" to "The sum of the relative atomic masses of the atoms in the formula unit of a compound.",
                "Isotopes" to "Atoms of the same element with the same atomic number but different mass numbers."
            ),
            formulas = listOf(
                "Relative molecular mass" to "Mᵣ = sum of relative atomic masses",
                "Average atomic mass" to "Aᵣ = Σ(isotopic mass × percentage abundance) / 100"
            ),
            workedExamples = listOf(
                we(
                    "Calculating relative molecular mass",
                    "Calculate the relative molecular mass of carbon dioxide, CO₂, and of sulphuric acid, H₂SO₄. (C = 12, O = 16, H = 1, S = 32)",
                    listOf(
                        "For CO₂: Mᵣ = 12 + (2 × 16) = 12 + 32 = 44.",
                        "For H₂SO₄: Mᵣ = (2 × 1) + 32 + (4 × 16).",
                        "That gives 2 + 32 + 64 = 98."
                    )
                )
            ),
            misconceptions = listOf(
                "Adding the atomic numbers of the elements instead of their atomic masses.",
                "Forgetting the subscript, so writing H₂O as 1 + 16 instead of 2 + 16."
            ),
            examTips = listOf(
                "Write out each atom's contribution before totalling, to avoid arithmetic slips.",
                "For ionic compounds calculate the formula mass, since they have no discrete molecules."
            ),
            practice = listOf(
                pq("The relative molecular mass of methane CH₄ (C = 12, H = 1) is", listOf("13", "16", "17", "28"), 1, "12 + (4 × 1) = 16."),
                pq("Relative atomic mass is compared with one-twelfth the mass of an atom of", listOf("hydrogen", "oxygen", "carbon-12", "chlorine"), 2, "The carbon-12 scale is the standard for relative masses."),
                pq("The formula mass of sodium chloride NaCl (Na = 23, Cl = 35.5) is", listOf("23", "35.5", "58.5", "46"), 2, "23 + 35.5 = 58.5."),
                pq("Isotopes of an element differ in their", listOf("mass number", "atomic number", "number of protons", "chemical symbol"), 0, "Isotopes have the same number of protons but different numbers of neutrons, so their mass numbers differ.")
            ),
            introduction = "Atoms are far too small to weigh directly, so chemists compare their masses with a standard. The carbon-12 scale gives every element a relative atomic mass, which can be used to find molecular and formula masses.",
            detailedExplanation = "Relative atomic mass is the average mass of the atoms of an element measured on a scale where one atom of carbon-12 has a mass of exactly twelve units. Because most elements exist as a mixture of isotopes, the value quoted is a weighted average that takes the abundance of each isotope into account. When atoms combine, the relative molecular mass of the molecule is found by adding together the relative atomic masses of all the atoms in its formula. For ionic compounds, which do not form separate molecules, the same addition gives the formula mass of the formula unit. Subscripts must be multiplied correctly, so the two hydrogen atoms in water contribute 2 rather than 1 to the total. These masses are the first step in almost every mole calculation, because the mass of one mole in grams is numerically equal to the relative molecular or formula mass."
        ),

        "SS1|Second Term|Empirical and Molecular Formulae" to LessonTemplate(
            subtopics = listOf("Percentage composition", "Empirical formula", "Molecular formula", "Calculations from experimental data"),
            objectives = listOf(
                "Calculate percentage composition from a formula",
                "Determine an empirical formula from masses",
                "Relate the empirical formula to the molecular formula",
                "Use experimental data to find formulae"
            ),
            definitions = listOf(
                "Empirical formula" to "The formula that shows the simplest whole-number ratio of the atoms in a compound.",
                "Molecular formula" to "The formula that shows the actual number of atoms of each element in a molecule.",
                "Percentage composition" to "The mass of an element in a compound expressed as a percentage of the total mass.",
                "Mole ratio" to "The ratio of the numbers of moles of the elements combined in a compound."
            ),
            formulas = listOf(
                "Percentage of an element" to "% = (mass of element / molar mass) × 100",
                "Moles of an element" to "n = mass / atomic mass",
                "Molecular formula" to "molecular formula = (empirical formula)ₙ"
            ),
            workedExamples = listOf(
                we(
                    "Empirical formula from percentage composition",
                    "A compound contains 40% carbon, 6.7% hydrogen and 53.3% oxygen by mass. Find its empirical formula. (C = 12, H = 1, O = 16)",
                    listOf(
                        "Divide each percentage by the atomic mass: C: 40 / 12 = 3.33, H: 6.7 / 1 = 6.7, O: 53.3 / 16 = 3.33.",
                        "Divide each result by the smallest value, 3.33, giving C: 1, H: 2.01 and O: 1.",
                        "Round to the nearest whole number to get the ratio 1 : 2 : 1, so the empirical formula is CH₂O."
                    )
                )
            ),
            misconceptions = listOf(
                "Using the percentages directly as the mole ratio instead of dividing by the atomic masses.",
                "Thinking the empirical formula is always the actual molecular formula; the two coincide only when n equals 1."
            ),
            examTips = listOf(
                "Divide the mole values by the smallest and round to whole numbers to get the empirical formula.",
                "To get the molecular formula, divide the relative molecular mass by the empirical formula mass to find n."
            ),
            practice = listOf(
                pq("The empirical formula gives the", listOf("actual number of atoms", "simplest whole-number ratio of atoms", "mass of the compound", "number of molecules"), 1, "The empirical formula is the simplest ratio, not the actual number of atoms."),
                pq("A compound has an empirical formula CH₂ and a relative molecular mass of 42. Its molecular formula is (CH₂ = 14)", listOf("CH₂", "C₂H₄", "C₃H₆", "C₄H₈"), 2, "n = 42 / 14 = 3, so the molecular formula is (CH₂)₃ = C₃H₆."),
                pq("To find the moles of an element from its mass you divide the mass by its", listOf("molar mass of the compound", "relative atomic mass", "percentage", "valency"), 1, "Moles of an element = mass divided by its atomic mass."),
                pq("A compound with an empirical formula of CH₂O and a molecular mass of 180 has the molecular formula (CH₂O = 30)", listOf("CH₂O", "C₂H₄O₂", "C₆H₁₂O₆", "C₃H₆O₃"), 2, "n = 180 / 30 = 6, which gives C₆H₁₂O₆, the formula of glucose.")
            ),
            introduction = "Chemical formulae can be written at two levels: the simplest ratio of atoms and the actual number of atoms in a molecule. Moving between the two is a common skill in mole calculations.",
            detailedExplanation = "The empirical formula of a compound shows only the simplest whole-number ratio of the atoms it contains, so it does not tell us the size of the molecule. The molecular formula, on the other hand, gives the actual number of each kind of atom present in one molecule. To find an empirical formula from experimental data, convert the mass of each element into moles by dividing by its relative atomic mass, then divide all the results by the smallest value to obtain the simplest ratio. If a relative molecular mass is also known, dividing it by the empirical formula mass gives the whole number n, and the molecular formula is the empirical formula multiplied n times. Percentage composition calculations run the same reasoning in reverse, comparing the mass of a chosen element with the total mass. These methods form the foundation for determining the formulae of unknown substances from analysis of samples."
        ),

        "SS1|Second Term|Concentration of Solutions" to LessonTemplate(
            subtopics = listOf("Meaning of concentration", "Concentration in mol/dm³", "Concentration in g/dm³", "Dilution and calculations"),
            objectives = listOf(
                "Define concentration",
                "Calculate concentration in mol/dm³",
                "Convert between g/dm³ and mol/dm³",
                "Solve simple dilution problems"
            ),
            definitions = listOf(
                "Concentration" to "The amount of solute dissolved in a given volume of solution, often expressed in mol/dm³ or g/dm³.",
                "Standard solution" to "A solution whose concentration is known accurately.",
                "Molar concentration" to "The number of moles of solute in one cubic decimetre, that is one litre, of solution.",
                "Dilution" to "The addition of solvent to a solution, which lowers its concentration without changing the amount of solute."
            ),
            formulas = listOf(
                "Moles of solute" to "n = C × V",
                "Concentration in mol/dm³" to "C = n / V",
                "Concentration in g/dm³" to "concentration (g/dm³) = concentration (mol/dm³) × molar mass",
                "Dilution" to "C₁V₁ = C₂V₂"
            ),
            workedExamples = listOf(
                we(
                    "Preparing a solution of known concentration",
                    "Calculate the concentration in mol/dm³ of a solution made by dissolving 4 g of sodium hydroxide (M = 40 g/mol) in water to make 500 cm³ of solution.",
                    listOf(
                        "Convert the volume to dm³: 500 cm³ = 500 / 1000 = 0.5 dm³.",
                        "Find the moles of NaOH: n = m / M = 4 / 40 = 0.1 mol.",
                        "Divide the moles by the volume in dm³: C = n / V = 0.1 / 0.5 = 0.2 mol/dm³."
                    )
                )
            ),
            misconceptions = listOf(
                "Using the volume of solvent rather than the volume of the final solution when finding concentration.",
                "Forgetting to convert cm³ to dm³ by dividing by 1000."
            ),
            examTips = listOf(
                "Always convert cm³ to dm³ before using C = n / V.",
                "For dilution use C₁V₁ = C₂V₂, because the amount of solute is unchanged."
            ),
            practice = listOf(
                pq("The concentration of a solution is the amount of solute per", listOf("volume of solution", "volume of solvent", "mass of solution", "mass of solvent"), 0, "Concentration is the amount of solute in a given volume of solution."),
                pq("How many moles are in 2 dm³ of a 0.5 mol/dm³ solution?", listOf("0.5 mol", "1 mol", "2 mol", "4 mol"), 1, "n = C × V = 0.5 × 2 = 1 mol."),
                pq("50 cm³ expressed in dm³ is", listOf("0.05 dm³", "0.5 dm³", "5 dm³", "500 dm³"), 0, "Divide cm³ by 1000: 50 / 1000 = 0.05 dm³."),
                pq("Adding water to a solution, without adding more solute, will", listOf("increase its concentration", "decrease its concentration", "leave the concentration unchanged", "increase the number of moles"), 1, "Dilution lowers the concentration while the moles of solute stay the same.")
            ),
            introduction = "The concentration of a solution tells us how much solute is contained in a given volume, and it is central to accurate laboratory work. Concentrations are usually measured in moles per cubic decimetre or in grams per cubic decimetre.",
            detailedExplanation = "The concentration of a solution expresses how much solute is present in a stated volume, and because volume changes with temperature the volume of the final solution is always used. Molar concentration is the number of moles of solute in one cubic decimetre of solution, found by dividing the moles of solute by the volume in dm³. Concentrations may also be quoted in grams per dm³, and the two units are linked by multiplying the molar concentration by the molar mass. A standard solution is one whose concentration is known exactly, usually prepared by weighing a pure solid and dissolving it in a volumetric flask. When a solution is diluted by adding more solvent the number of moles of solute does not change, so C₁V₁ = C₂V₂ lets us find the new concentration. Remembering to convert cubic centimetres to cubic decimetres, by dividing by one thousand, prevents the most common error."
        ),

        "SS1|Second Term|Indicators and Neutralisation" to LessonTemplate(
            subtopics = listOf("Neutralisation reactions", "Acid-base indicators", "Choosing an indicator", "Applications of neutralisation"),
            objectives = listOf(
                "Explain neutralisation as an acid-base reaction",
                "State the colour changes of common indicators",
                "Select a suitable indicator for a titration",
                "Give everyday applications of neutralisation"
            ),
            definitions = listOf(
                "Neutralisation" to "The reaction of an acid with a base to form a salt and water.",
                "Endpoint" to "The point in a titration when the indicator just changes colour, showing that the reaction is complete.",
                "Titration" to "A procedure for finding the concentration of a solution by adding a measured volume of another solution until the reaction is complete.",
                "Indicator" to "A substance that changes colour over a particular pH range and is used to show the endpoint."
            ),
            formulas = listOf(
                "Neutralisation" to "acid + base → salt + water",
                "Titration relation" to "CₐVₐ / C_bV_b = nₐ / n_b"
            ),
            workedExamples = listOf(
                we(
                    "Neutralising an acid with an alkali",
                    "25 cm³ of 0.1 mol/dm³ hydrochloric acid is neutralised exactly by 20 cm³ of sodium hydroxide solution. Find the concentration of the alkali.",
                    listOf(
                        "Find the moles of acid: n = C × V = 0.1 × 0.025 = 0.0025 mol.",
                        "From HCl + NaOH → NaCl + H₂O the mole ratio is 1 : 1, so the moles of NaOH are also 0.0025 mol.",
                        "Concentration of NaOH = n / V = 0.0025 / 0.020 = 0.125 mol/dm³."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking neutralisation always gives a pH of 7; the salt formed may itself be acidic or alkaline.",
                "Assuming any indicator can be used for any titration, when its range must match the pH change at the endpoint."
            ),
            examTips = listOf(
                "Choose methyl orange for a strong acid and weak base, and phenolphthalein for a weak acid and strong base titration.",
                "Quote the titration equation and remember to convert volumes from cm³ to dm³."
            ),
            practice = listOf(
                pq("Neutralisation between an acid and a base produces", listOf("a salt and hydrogen", "a salt and water", "an acid and a base", "a salt only"), 1, "The products of neutralisation are a salt and water."),
                pq("Phenolphthalein is colourless in acid and which colour in alkali?", listOf("red", "yellow", "pink", "blue"), 2, "Phenolphthalein is colourless in acid and pink in alkali."),
                pq("For a titration between a strong acid and a weak base, the usual indicator is", listOf("litmus", "methyl orange", "phenolphthalein", "universal indicator"), 1, "Methyl orange is suitable for a strong acid and weak base titration."),
                pq("The endpoint of a titration is reached when", listOf("the indicator changes colour", "the solution boils", "no acid remains in the burette", "the flask is full"), 0, "The endpoint is marked by a sharp change in the indicator's colour.")
            ),
            introduction = "When an acid is mixed with a base they react to cancel each other out in a reaction called neutralisation. Indicators are used to reveal exactly when this reaction is complete, which is the basis of titration.",
            detailedExplanation = "Neutralisation is the reaction between an acid and a base in which hydrogen ions from the acid combine with hydroxide ions from the base to form water, leaving a salt behind. For example, hydrochloric acid and sodium hydroxide give sodium chloride and water according to HCl + NaOH → NaCl + H₂O. In a titration a solution of known concentration is added from a burette to a measured volume of the other until the reaction is just complete, and the volume used allows the unknown concentration to be calculated. An indicator marks this endpoint by changing colour, but it must be chosen so that its colour change occurs at the pH at which the reaction finishes. Methyl orange is best for strong acid and weak base titrations, phenolphthalein suits weak acid and strong base titrations, and either can be used for a strong acid and strong base reaction. The same idea of neutralisation is used in everyday life when an antacid tablet settles an upset stomach or lime is added to acidic soil."
        )
    )
}
