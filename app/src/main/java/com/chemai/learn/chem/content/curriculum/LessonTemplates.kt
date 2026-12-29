package com.chemai.learn.chem.content.curriculum

/**
 * The teaching body for every conceptual key. Content is aligned to the WAEC /
 * NECO / JAMB senior secondary syllabus and is written to be read by a student
 * meeting the idea for the first time. Nothing here is machine generated filler:
 * each key has its own real definitions, formulas, worked example, common
 * misconceptions, exam tips and practice questions.
 */
object LessonTemplates {

    private fun q(prompt: String, options: List<String>, correct: Int, explanation: String) =
        PracticeQuestion(prompt, options, correct, explanation)

    val all: Map<String, LessonTemplate> = mapOf(

        "intro" to LessonTemplate(
            subtopics = listOf("What chemistry is", "Branches of chemistry", "Chemistry and everyday life", "The scientific method"),
            objectives = listOf(
                "Define chemistry and matter",
                "Name the main branches of chemistry",
                "Distinguish physical from chemical changes",
                "Describe the steps of the scientific method"
            ),
            definitions = listOf(
                "Chemistry" to "The science that studies the composition, properties and changes of matter.",
                "Matter" to "Anything that has mass and occupies space.",
                "Physical change" to "A change in state or appearance with no new substance formed.",
                "Chemical change" to "A change in which one or more new substances are formed."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                WorkedExample(
                    title = "Physical or chemical change?",
                    problem = "Classify each change: (a) melting ice, (b) burning a candle, (c) dissolving sugar in water.",
                    steps = listOf(
                        "Ask whether a new substance is produced.",
                        "Melting ice gives liquid water — same substance, so it is physical.",
                        "Burning a candle forms carbon dioxide and water vapour — new substances, so it is chemical.",
                        "Dissolving sugar gives a mixture that can be reversed by evaporation — physical."
                    )
                )
            ),
            misconceptions = listOf(
                "Believing every change is a chemical change — state changes and dissolving are physical.",
                "Thinking chemistry is only about dangerous substances; it explains cooking, rusting and medicines too."
            ),
            examTips = listOf(
                "Quote definitions word-for-word; marks are given for precise terms.",
                "Support each concept with one everyday example."
            ),
            practice = listOf(
                q("Which of these is a chemical change?", listOf("Melting ice", "Burning wood", "Dissolving salt", "Boiling water"), 1, "Burning forms new substances such as ash and gases."),
                q("The branch of chemistry that studies carbon compounds is", listOf("Physical chemistry", "Inorganic chemistry", "Organic chemistry", "Analytical chemistry"), 2, "Organic chemistry is the study of carbon compounds.")
            )
        ),

        "particulate" to LessonTemplate(
            subtopics = listOf("Atoms, molecules and ions", "Kinetic theory of matter", "Diffusion", "Brownian motion"),
            objectives = listOf(
                "Describe matter as made of particles",
                "State the assumptions of the kinetic theory",
                "Explain diffusion in terms of particle motion",
                "Relate particle arrangement to the three states"
            ),
            definitions = listOf(
                "Atom" to "The smallest particle of an element that can take part in a chemical change.",
                "Molecule" to "A group of two or more atoms chemically combined.",
                "Ion" to "A charged particle formed when an atom loses or gains electrons.",
                "Diffusion" to "The spreading of particles from a region of high concentration to low concentration."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                WorkedExample(
                    title = "Why gas diffusion is fast",
                    problem = "Explain why the smell of perfume reaches you across a room.",
                    steps = listOf(
                        "Perfume particles are in the gaseous state and move rapidly and randomly.",
                        "They collide with air particles and spread from where concentration is high to where it is low.",
                        "This net movement is diffusion, and gases diffuse fastest because their particles move fastest and are far apart."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking particles in a solid are stationary — they vibrate about fixed positions.",
                "Believing particles expand when a substance is heated; the particles themselves do not grow, they move faster and spread further apart."
            ),
            examTips = listOf(
                "Use particle diagrams to show arrangement before and after a change.",
                "Compare diffusion rates: gas > liquid > solid."
            ),
            practice = listOf(
                q("When a gas is heated, its particles", listOf("increase in size", "move faster", "change into liquid", "lose mass"), 1, "Heating increases the kinetic energy of the particles."),
                q("Which state of matter has the weakest forces between its particles?", listOf("Solid", "Liquid", "Gas", "All are equal"), 2, "Gas particles are far apart with negligible forces between them.")
            )
        ),

        "symbols" to LessonTemplate(
            subtopics = listOf("Chemical symbols", "Chemical formulae", "Word and symbol equations", "Balancing equations"),
            objectives = listOf(
                "Write symbols and formulae correctly",
                "Convert a word equation into a symbol equation",
                "Balance simple equations using coefficients",
                "State the law of conservation of mass"
            ),
            definitions = listOf(
                "Chemical symbol" to "A one- or two-letter representation of an element, e.g. Na, Cl.",
                "Chemical formula" to "A representation showing the type and number of atoms in a substance.",
                "Coefficient" to "The number written before a formula that multiplies the whole formula.",
                "Conservation of mass" to "Total mass is unchanged in a chemical reaction because atoms are neither created nor destroyed."
            ),
            formulas = listOf(
                "Word equation → symbol equation" to "reactants → products",
                "Balancing rule" to "equal number of each type of atom on both sides"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Formula from ions",
                    problem = "Write the formula of aluminium oxide given Al³⁺ and O²⁻.",
                    steps = listOf(
                        "Note the charges: Al³⁺ and O²⁻.",
                        "Swap the size of the charges to get the small whole-number ratio: 2 Al and 3 O.",
                        "The formula is Al₂O₃.",
                        "Check the total charge: (2 × +3) + (3 × −2) = 0, so the compound is neutral."
                    )
                ),
                WorkedExample(
                    title = "Balancing an equation",
                    problem = "Balance: H₂ + O₂ → H₂O.",
                    steps = listOf(
                        "Count atoms: left has 2 H, 2 O; right has 2 H, 1 O.",
                        "Oxygen is unbalanced. Place coefficient 2 before H₂O to get 2 O.",
                        "Now H is unbalanced (2 left, 4 right). Place 2 before H₂.",
                        "Result: 2H₂ + O₂ → 2H₂O — both sides have 4 H and 2 O.",
                        "Never change the subscripts; only coefficients may change."
                    )
                )
            ),
            misconceptions = listOf(
                "Changing subscripts to balance an equation — this changes the substance and is wrong.",
                "Reading H₂O as two separate elements rather than two hydrogen atoms bonded to one oxygen atom."
            ),
            examTips = listOf(
                "Always balance oxygen last and leave hydrogen and oxygen to the end.",
                "Show the atom count for each element to justify each coefficient."
            ),
            practice = listOf(
                q("The formula of calcium chloride is", listOf("CaCl", "CaCl₂", "Ca₂Cl", "Ca₂Cl₃"), 1, "Ca²⁺ needs two Cl⁻ ions to become neutral."),
                q("The subscript 2 in H₂O means there are", listOf("2 water molecules", "2 hydrogen atoms per molecule", "2 oxygen atoms", "2 ions"), 1, "The subscript applies only to the atom it follows.")
            )
        ),

        "combination" to LessonTemplate(
            subtopics = listOf("Chemical combination", "Law of definite proportions", "Law of conservation of mass", "Mixtures and compounds"),
            objectives = listOf(
                "Distinguish a mixture from a compound",
                "State the laws of chemical combination",
                "Explain combination using particle ideas"
            ),
            definitions = listOf(
                "Compound" to "A substance formed when elements combine chemically in fixed proportions.",
                "Mixture" to "A physical combination of substances that can be separated by physical means.",
                "Law of definite proportions" to "A given compound always contains the same elements in the same fixed mass ratio.",
                "Law of conservation of mass" to "Mass is neither created nor destroyed in a chemical reaction."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                WorkedExample(
                    title = "Iron and sulphur",
                    problem = "Explain the difference between a mixture of iron and sulphur and the compound iron(II) sulphide.",
                    steps = listOf(
                        "In a mixture of iron filings and sulphur the two elements are still present and can be separated with a magnet.",
                        "When heated they combine chemically to form iron(II) sulphide, FeS.",
                        "In the compound the iron no longer responds to a magnet and the elements are in a fixed ratio.",
                        "A new substance has formed, so the change is chemical."
                    )
                )
            ),
            misconceptions = listOf(
                "Treating a compound as a mixture because it contains several elements.",
                "Assuming mixtures have fixed composition; mixtures can be in any proportion."
            ),
            examTips = listOf(
                "Use 'fixed proportion' language when a compound is involved.",
                "Mention separation method to prove a mixture."
            ),
            practice = listOf(
                q("A mixture can be separated by", listOf("chemical means only", "physical means", "electrolysis only", "heating only"), 1, "Mixtures are separated by physical methods such as filtration or magnetism."),
                q("A compound always contains its elements in", listOf("any proportion", "a fixed proportion by mass", "equal masses", "random amounts"), 1, "This is the law of definite proportions.")
            )
        ),

        "states" to LessonTemplate(
            subtopics = listOf("The three states", "Melting and boiling", "Sublimation", "Heating and cooling curves"),
            objectives = listOf(
                "Describe the three states of matter in particle terms",
                "Explain melting, boiling and sublimation",
                "Interpret a heating curve"
            ),
            definitions = listOf(
                "Melting" to "The change from solid to liquid at the melting point.",
                "Boiling" to "Change from liquid to gas at a fixed temperature throughout the liquid.",
                "Evaporation" to "Change from liquid to gas at the surface, at any temperature.",
                "Sublimation" to "Direct change from solid to gas without passing through the liquid state."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                WorkedExample(
                    title = "Reading a heating curve",
                    problem = "Ice at −10 °C is heated steadily to steam at 110 °C. Explain the shape of the graph.",
                    steps = listOf(
                        "Temperature rises while ice warms from −10 °C to 0 °C.",
                        "At 0 °C the curve is flat: the ice is melting at constant temperature.",
                        "Temperature rises again as water warms to 100 °C.",
                        "At 100 °C the curve is flat again: water boils at constant temperature.",
                        "The flat sections show heat energy being used to overcome forces between particles, not to raise temperature."
                    )
                )
            ),
            misconceptions = listOf(
                "Confusing boiling with evaporation — boiling happens at a fixed temperature and throughout the liquid.",
                "Thinking the temperature rises during melting; it stays constant until melting is complete."
            ),
            examTips = listOf(
                "Label flat regions of a heating curve as melting or boiling.",
                "Mention that heat energy breaks forces, not bonds, between particles."
            ),
            practice = listOf(
                q("The change from solid directly to gas is called", listOf("condensation", "sublimation", "melting", "deposition"), 1, "Sublimation skips the liquid state."),
                q("During melting the temperature of the substance", listOf("rises steadily", "remains constant", "falls", "doubles"), 1, "Heat is used to break forces between particles, so temperature is constant.")
            )
        ),

        "atom" to LessonTemplate(
            subtopics = listOf("Structure of the atom", "Atomic number and mass number", "Isotopes", "Electron configuration"),
            objectives = listOf(
                "Describe the structure of an atom",
                "Use Z and A to find protons, neutrons and electrons",
                "Define isotopes and give atomic numbers",
                "Write electron arrangements for the first 20 elements"
            ),
            definitions = listOf(
                "Proton" to "A positively charged particle in the nucleus; its number is the atomic number Z.",
                "Neutron" to "A neutral particle in the nucleus.",
                "Electron" to "A negatively charged particle moving in shells around the nucleus.",
                "Isotopes" to "Atoms of the same element with the same number of protons but different numbers of neutrons."
            ),
            formulas = listOf(
                "Mass number" to "A = protons + neutrons",
                "Neutrons" to "neutrons = A − Z"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Particles in an atom",
                    problem = "Sodium-23 has atomic number 11. Find its protons, neutrons and electrons and write its electron configuration.",
                    steps = listOf(
                        "Atomic number Z = 11, so there are 11 protons.",
                        "In a neutral atom electrons equal protons, so 11 electrons.",
                        "Neutrons = A − Z = 23 − 11 = 12.",
                        "Fill shells 2, 8, 1: configuration 2,8,1."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking electrons orbit like planets in fixed rings — they occupy energy levels or shells.",
                "Believing isotopes have different chemical properties; their chemistry is essentially the same."
            ),
            examTips = listOf(
                "Learn the electron configuration of the first 20 elements; questions often build on them.",
                "Remember A is on top and Z is at the bottom in nuclide notation."
            ),
            practice = listOf(
                q("The particle in the nucleus with no charge is the", listOf("electron", "proton", "neutron", "ion"), 2, "Neutrons are neutral."),
                q("An atom has mass number 40 and atomic number 20. Its number of neutrons is", listOf("20", "40", "60", "10"), 0, "Neutrons = A − Z = 40 − 20 = 20.")
            )
        ),

        "periodic" to LessonTemplate(
            subtopics = listOf("Groups and periods", "The periodic law", "Trends across a period", "Trends down a group"),
            objectives = listOf(
                "Identify groups and periods in the periodic table",
                "Relate group to chemical properties",
                "Describe simple periodic trends"
            ),
            definitions = listOf(
                "Group" to "A vertical column of elements with the same number of valence electrons.",
                "Period" to "A horizontal row of elements whose atomic numbers increase by one from left to right.",
                "Periodic law" to "The properties of elements are periodic functions of their atomic numbers.",
                "Valence electrons" to "The electrons in the outermost shell that determine chemical behaviour."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                WorkedExample(
                    title = "Why sodium and potassium behave alike",
                    problem = "Explain why sodium and potassium react in a similar way with water.",
                    steps = listOf(
                        "Both are in Group 1 of the periodic table.",
                        "Each has one valence electron in its outermost shell.",
                        "This single electron is easily lost to form a +1 ion, so both react vigorously with water.",
                        "Elements in the same group have the same number of valence electrons and therefore similar chemistry."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking atomic number changes randomly across a period — it increases by one each time.",
                "Believing all metals are on the left because of appearance; the metallic character decreases across a period."
            ),
            examTips = listOf(
                "Group 1 = alkali metals, Group 2 = alkaline-earth, Group 7 = halogens, Group 0 = noble gases.",
                "Explain trends using valence electrons, not memorised colour."
            ),
            practice = listOf(
                q("The halogens are found in Group", listOf("1", "2", "7", "0"), 2, "Group 7 (17) contains fluorine, chlorine, bromine and iodine."),
                q("Elements in the same group have the same number of", listOf("neutrons", "shells", "valence electrons", "protons"), 2, "This is why they behave similarly.")
            )
        ),

        "bonding" to LessonTemplate(
            subtopics = listOf("Ionic bonding", "Covalent bonding", "Metallic bonding", "Properties from bonding"),
            objectives = listOf(
                "Describe how ions are formed",
                "Explain ionic and covalent bonding",
                "Relate bond type to physical properties"
            ),
            definitions = listOf(
                "Ionic bond" to "The electrostatic attraction between oppositely charged ions.",
                "Covalent bond" to "A bond formed by the sharing of a pair of electrons between atoms.",
                "Metallic bond" to "The attraction between positive metal ions and a sea of delocalised electrons.",
                "Valency" to "The combining power of an atom, linked to the number of electrons it gains, loses or shares."
            ),
            formulas = listOf(
                "Ionic formation" to "metal loses electrons → cation; non-metal gains electrons → anion"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "How sodium chloride forms",
                    problem = "Explain the bonding in sodium chloride.",
                    steps = listOf(
                        "A sodium atom (2,8,1) loses its single outer electron to form Na⁺.",
                        "A chlorine atom (2,8,7) gains that electron to form Cl⁻.",
                        "The oppositely charged ions attract each other strongly — an ionic bond.",
                        "The compound has a giant ionic lattice and a high melting point."
                    )
                )
            ),
            misconceptions = listOf(
                "Saying covalent bonds involve transfer of electrons — they involve sharing.",
                "Assuming all metal–non-metal pairs are ionic; some, like AlCl₃, show covalent character."
            ),
            examTips = listOf(
                "Metal + non-metal → ionic; non-metal + non-metal → covalent.",
                "Use 'electrostatic attraction between ions' for ionic bonds to gain the mark."
            ),
            practice = listOf(
                q("The bond in a water molecule is", listOf("ionic", "covalent", "metallic", "hydrogen"), 1, "Water is formed by sharing electrons between O and H."),
                q("In magnesium chloride the bonding is", listOf("covalent", "metallic", "ionic", "dative"), 2, "A metal combines with a non-metal to form ions.")
            )
        ),

        "bonding2" to LessonTemplate(
            subtopics = listOf("Simple molecular structures", "Giant covalent structures", "Giant ionic and metallic structures", "Structure and properties"),
            objectives = listOf(
                "Describe simple and giant structures",
                "Relate structure to melting point and conductivity",
                "Compare graphite and diamond"
            ),
            definitions = listOf(
                "Simple molecular" to "A structure of small molecules held together by weak intermolecular forces.",
                "Giant covalent" to "A structure of many atoms joined by strong covalent bonds in a network.",
                "Allotrope" to "A different structural form of the same element in the same physical state."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                WorkedExample(
                    title = "Why graphite conducts but diamond does not",
                    problem = "Explain the difference in electrical conductivity between graphite and diamond.",
                    steps = listOf(
                        "Both are giant covalent structures made only of carbon.",
                        "In diamond every carbon atom is bonded to four others, so all valence electrons are used in bonding.",
                        "In graphite each carbon is bonded to only three others, leaving one delocalised electron per atom.",
                        "Those delocalised electrons can move and carry current, so graphite conducts but diamond does not."
                    )
                )
            ),
            misconceptions = listOf(
                "Confusing intermolecular forces with covalent bonds; only the weak forces break when a simple molecular substance melts.",
                "Thinking all carbon structures are identical in properties."
            ),
            examTips = listOf(
                "Link every property (melting point, conductivity, solubility) to the structure.",
                "State whether electrons are delocalised when explaining conductivity."
            ),
            practice = listOf(
                q("Graphite conducts electricity because it has", listOf("free ions", "delocalised electrons", "weak bonds", "a sea of protons"), 1, "One electron per carbon is delocalised."),
                q("Ionic compounds conduct electricity when", listOf("solid", "molten or dissolved", "frozen", "dry"), 1, "Ions must be free to move.")
            )
        ),

        "nomenclature" to LessonTemplate(
            subtopics = listOf("IUPAC rules", "Naming alkanes", "Naming functional groups", "Homologous series"),
            objectives = listOf(
                "Apply IUPAC naming rules",
                "Name simple organic compounds",
                "Identify homologous series and functional groups"
            ),
            definitions = listOf(
                "Nomenclature" to "The system of rules for naming chemical compounds.",
                "Functional group" to "An atom or group of atoms that gives a compound its characteristic reactions.",
                "Homologous series" to "A family of compounds with the same functional group and general formula differing by CH₂ units."
            ),
            formulas = listOf(
                "Alkane" to "CₙH₂ₙ₊₂",
                "Alcohol" to "suffix –ol",
                "Alkanoic acid" to "suffix –oic acid"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Naming an alcohol",
                    problem = "Name the compound CH₃CH₂OH.",
                    steps = listOf(
                        "Find the longest carbon chain containing the –OH group: 2 carbons → 'eth'.",
                        "The functional group is –OH, an alcohol, giving the suffix '–ol'.",
                        "Combine the parts: ethanol.",
                        "IUPAC names use this stem + suffix pattern."
                    )
                )
            ),
            misconceptions = listOf(
                "Counting the carbon of a functional group twice.",
                "Using common names when IUPAC names are required."
            ),
            examTips = listOf(
                "Learn the stems: meth, eth, prop, but, pent.",
                "Match each suffix to a functional group."
            ),
            practice = listOf(
                q("CH₄ is named", listOf("methane", "ethane", "methene", "methanol"), 0, "One carbon with single bonds is methane."),
                q("The suffix for an alcohol is", listOf("–ane", "–ene", "–ol", "–oic acid"), 2, "Alcohols end in –ol.")
            )
        ),

        "gas" to LessonTemplate(
            subtopics = listOf("Boyle's law", "Charles' law", "The ideal gas equation", "Gas law calculations"),
            objectives = listOf(
                "State Boyle's and Charles' laws",
                "Perform gas law calculations",
                "Use the ideal gas equation PV = nRT"
            ),
            definitions = listOf(
                "Boyle's law" to "At constant temperature the volume of a fixed mass of gas is inversely proportional to its pressure.",
                "Charles' law" to "At constant pressure the volume of a fixed mass of gas is directly proportional to its absolute temperature.",
                "Ideal gas" to "A gas that obeys PV = nRT exactly."
            ),
            formulas = listOf(
                "Boyle's law" to "P₁V₁ = P₂V₂",
                "Charles' law" to "V₁/T₁ = V₂/T₂",
                "Ideal gas" to "PV = nRT"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Charles' law",
                    problem = "A gas occupies 2.0 dm³ at 300 K. What volume does it occupy at 600 K at constant pressure?",
                    steps = listOf(
                        "Use V₁/T₁ = V₂/T₂ because pressure is constant.",
                        "Substitute: 2.0/300 = V₂/600.",
                        "Multiply: V₂ = 2.0 × 600/300 = 4.0 dm³.",
                        "Temperature must always be in kelvin."
                    )
                )
            ),
            misconceptions = listOf(
                "Using degrees Celsius instead of kelvin in gas calculations.",
                "Thinking volume is proportional to pressure — it is inversely proportional (Boyle)."
            ),
            examTips = listOf(
                "Convert °C to K by adding 273.",
                "Check units: temperature in K, volume in dm³ or cm³ consistently."
            ),
            practice = listOf(
                q("At constant temperature, if the pressure of a gas is doubled, its volume", listOf("doubles", "halves", "stays the same", "triples"), 1, "Boyle's law: volume is inversely proportional to pressure."),
                q("Charles' law relates volume to", listOf("pressure", "absolute temperature", "moles", "density"), 1, "V is proportional to T in kelvin at constant pressure.")
            )
        ),

        "mole" to LessonTemplate(
            subtopics = listOf("The mole", "Molar mass", "Avogadro's constant", "Mole calculations and stoichiometry"),
            objectives = listOf(
                "Define the mole and Avogadro's constant",
                "Calculate moles from mass and molar mass",
                "Convert moles to particles",
                "Use mole ratios in equations"
            ),
            definitions = listOf(
                "Mole" to "The amount of substance containing as many particles as there are atoms in 12 g of carbon-12.",
                "Avogadro's constant" to "Approximately 6.022 × 10²³ particles per mole.",
                "Molar mass" to "The mass of one mole of a substance in g/mol."
            ),
            formulas = listOf(
                "Moles from mass" to "n = m ÷ M",
                "Particles" to "N = n × 6.022 × 10²³",
                "Mass from moles" to "m = n × M"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Mass of a number of moles",
                    problem = "Calculate the mass of 0.50 mol of carbon dioxide, CO₂. (C = 12, O = 16)",
                    steps = listOf(
                        "Find the molar mass: M(CO₂) = 12 + 2×16 = 44 g/mol.",
                        "Use m = n × M.",
                        "m = 0.50 × 44 = 22 g.",
                        "Always include the unit, grams."
                    )
                )
            ),
            misconceptions = listOf(
                "Confusing relative molecular mass with molar mass; numerically the same but units differ (g/mol).",
                "Forgetting to multiply by the subscript when finding molar mass."
            ),
            examTips = listOf(
                "Use the triangle n = m/M to rearrange quickly.",
                "Show units at every step; examiners award method marks."
            ),
            practice = listOf(
                q("The number of moles in 36 g of water (M = 18) is", listOf("1", "2", "0.5", "18"), 1, "n = m/M = 36/18 = 2 mol."),
                q("One mole of any substance contains", listOf("6.022 × 10²³ particles", "1 × 10²³ particles", "12 particles", "6.022 particles"), 0, "Avogadro's constant is about 6.022 × 10²³ mol⁻¹.")
            )
        ),

        "separation" to LessonTemplate(
            subtopics = listOf("Filtration", "Distillation", "Chromatography", "Crystallisation"),
            objectives = listOf(
                "Choose a suitable separation technique",
                "Explain filtration and distillation",
                "Use chromatography for mixtures of dyes"
            ),
            definitions = listOf(
                "Filtration" to "Separation of an insoluble solid from a liquid using a filter.",
                "Distillation" to "Separation based on differences in boiling points.",
                "Chromatography" to "Separation based on how fast substances move between a stationary and a mobile phase."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                WorkedExample(
                    title = "Sand and salt",
                    problem = "Describe how to obtain pure salt and dry sand from a mixture of sand and salt.",
                    steps = listOf(
                        "Add water and stir: salt dissolves, sand does not.",
                        "Filter: sand remains as residue, salt solution passes through as filtrate.",
                        "Evaporate/crystallise the filtrate to obtain salt crystals.",
                        "Wash and dry the sand."
                    )
                )
            ),
            misconceptions = listOf(
                "Trying to separate a dissolved solid by filtration — it passes through the filter.",
                "Thinking distillation always gives two liquids; it also works for liquid–solid mixtures."
            ),
            examTips = listOf(
                "Name the property difference that the technique exploits.",
                "Describe apparatus precisely (e.g. 'evaporating basin')."
            ),
            practice = listOf(
                q("The best method to separate dyes in ink is", listOf("filtration", "chromatography", "distillation", "sublimation"), 1, "Chromatography separates dissolved coloured substances."),
                q("Separating salt from a salt solution uses", listOf("filtration", "crystallisation", "fractional distillation", "magnetism"), 1, "Crystallisation recovers dissolved solid.")
            )
        ),

        "acid" to LessonTemplate(
            subtopics = listOf("Properties of acids", "Strong and weak acids", "Common laboratory acids", "Acid reactions"),
            objectives = listOf(
                "Describe the properties of acids",
                "Distinguish strong from weak acids",
                "Name common acids and their reactions"
            ),
            definitions = listOf(
                "Acid" to "A proton (H⁺) donor; in water it increases the concentration of hydrogen ions.",
                "Strong acid" to "An acid that ionises completely in water, e.g. HCl.",
                "Weak acid" to "An acid that ionises only partially in water, e.g. ethanoic acid.",
                "Indicator" to "A substance that changes colour to show whether a solution is acidic or basic."
            ),
            formulas = listOf(
                "Acid + metal" to "salt + hydrogen",
                "Acid + carbonate" to "salt + water + carbon dioxide",
                "pH" to "pH = −log₁₀[H⁺]"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Strong versus weak",
                    problem = "Explain why 0.1 M HCl has a lower pH than 0.1 M ethanoic acid of the same concentration.",
                    steps = listOf(
                        "Both solutions have the same concentration.",
                        "HCl is a strong acid and ionises completely, giving many H⁺ ions.",
                        "Ethanoic acid is weak and only partly ionises, giving fewer H⁺ ions.",
                        "More H⁺ means a lower pH, so the HCl solution is more acidic."
                    )
                )
            ),
            misconceptions = listOf(
                "Confusing 'strong' with 'concentrated' — strength is about ionisation, concentration is about amount per volume.",
                "Thinking all acids are equally dangerous; weak acids still need care."
            ),
            examTips = listOf(
                "Learn the common acids: HCl, H₂SO₄, HNO₃ and the organic ethanoic acid.",
                "Use the word 'ionise' when discussing strong and weak acids."
            ),
            practice = listOf(
                q("Which is a weak acid?", listOf("Hydrochloric acid", "Sulphuric acid", "Ethanoic acid", "Nitric acid"), 2, "Ethanoic acid is a weak acid.")
            )
        ),

        "base" to LessonTemplate(
            subtopics = listOf("Bases and alkalis", "Neutralisation", "Reactions of bases", "Uses of bases"),
            objectives = listOf(
                "Define base and alkali",
                "Explain neutralisation",
                "Write equations for acid–base reactions"
            ),
            definitions = listOf(
                "Base" to "A proton (H⁺) acceptor or a substance that reacts with an acid to give a salt.",
                "Alkali" to "A soluble base that produces hydroxide ions in water.",
                "Neutralisation" to "The reaction of an acid with a base to form a salt and water."
            ),
            formulas = listOf(
                "Neutralisation" to "acid + base → salt + water",
                "Alkalis" to "NaOH, KOH, Ca(OH)₂"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Neutralising sodium hydroxide",
                    problem = "Write the balanced equation for the reaction between hydrochloric acid and sodium hydroxide.",
                    steps = listOf(
                        "Reactants: HCl and NaOH.",
                        "Products: a salt and water — NaCl and H₂O.",
                        "Write: HCl + NaOH → NaCl + H₂O.",
                        "Check balance: 1 Na, 1 Cl, 3 H and 1 O on each side — already balanced."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking all bases are alkalis — only soluble bases are alkalis.",
                "Believing neutralisation always gives a neutral pH of exactly 7."
            ),
            examTips = listOf(
                "Remember alkalis are soluble bases: NaOH, KOH.",
                "For neutralisation the salt name comes from the acid and the metal."
            ),
            practice = listOf(
                q("Which of these is an alkali?", listOf("Copper(II) oxide", "Sodium hydroxide", "Iron(II) oxide", "Zinc carbonate"), 1, "NaOH is a soluble base.")
            )
        ),

        "ph" to LessonTemplate(
            subtopics = listOf("The pH scale", "Indicators and colours", "Calculating pH", "Uses of pH"),
            objectives = listOf(
                "Interpret the pH scale",
                "Describe indicator colour changes",
                "Calculate pH from hydrogen-ion concentration"
            ),
            definitions = listOf(
                "pH" to "A number from 0–14 measuring acidity; pH = −log₁₀[H⁺].",
                "Indicator" to "A substance that changes colour over a pH range.",
                "Neutral solution" to "One with pH 7 at 25 °C, e.g. pure water."
            ),
            formulas = listOf(
                "pH" to "pH = −log₁₀[H⁺]",
                "Concentration" to "[H⁺] = 10^(−pH)"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Finding pH",
                    problem = "A solution has [H⁺] = 1 × 10⁻⁴ mol/dm³. Find its pH and say whether it is acidic or basic.",
                    steps = listOf(
                        "Use pH = −log₁₀[H⁺].",
                        "pH = −log₁₀(1 × 10⁻⁴) = 4.",
                        "A pH below 7 is acidic.",
                        "So the solution is acidic."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking pH 7 is neutral at every temperature — it is only neutral at 25 °C.",
                "Confusing the colour of an indicator in acid with its colour in base."
            ),
            examTips = listOf(
                "Learn: litmus is red in acid and blue in base; phenolphthalein is colourless in acid and pink in base.",
                "Each pH unit means a ten-fold change in [H⁺]."
            ),
            practice = listOf(
                q("The pH of 0.001 M HCl is", listOf("1", "2", "3", "11"), 2, "0.001 = 1×10⁻³, so pH = 3."),
                q("In an acidic solution, methyl orange turns", listOf("yellow", "red", "green", "colourless"), 1, "Methyl orange is red in acid.")
            )
        ),

        "water" to LessonTemplate(
            subtopics = listOf("Water as a solvent", "Hard and soft water", "Temporary hardness", "Water treatment"),
            objectives = listOf(
                "Distinguish hard and soft water",
                "Explain temporary and permanent hardness",
                "Describe methods of water treatment"
            ),
            definitions = listOf(
                "Hard water" to "Water containing dissolved calcium or magnesium ions that lather poorly with soap.",
                "Temporary hardness" to "Hardness caused by calcium hydrogencarbonate, removed by boiling.",
                "Permanent hardness" to "Hardness caused by calcium or magnesium sulphates, not removed by boiling."
            ),
            formulas = listOf(
                "Temporary hardness on boiling" to "Ca(HCO₃)₂ → CaCO₃ + H₂O + CO₂"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Removing temporary hardness",
                    problem = "Explain why boiling removes temporary but not permanent hardness.",
                    steps = listOf(
                        "Temporary hardness is due to dissolved calcium hydrogencarbonate, Ca(HCO₃)₂.",
                        "On boiling it decomposes: Ca(HCO₃)₂ → CaCO₃ + H₂O + CO₂.",
                        "The insoluble CaCO₃ (limescale) is removed, so the water softens.",
                        "Permanent hardness involves sulphates which do not decompose on boiling."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking hard water is unsafe — it is safe but forms limescale and wastes soap.",
                "Believing boiling softens all hard water."
            ),
            examTips = listOf(
                "Give the formula Ca(HCO₃)₂ for temporary hardness.",
                "Mention ion exchange or washing soda for permanent hardness."
            ),
            practice = listOf(
                q("Temporary hardness is caused by", listOf("calcium sulphate", "calcium hydrogencarbonate", "sodium chloride", "pure water"), 1, "Ca(HCO₃)₂ causes temporary hardness."),
                q("Temporary hardness is removed by", listOf("boiling", "filtering", "freezing", "adding salt"), 0, "Boiling decomposes the hydrogencarbonate.")
            )
        ),

        "carbon" to LessonTemplate(
            subtopics = listOf("Allotropes of carbon", "Coal and coke", "Carbon(IV) oxide", "Carbonates"),
            objectives = listOf(
                "Describe the allotropes of carbon",
                "Explain the properties of CO₂",
                "Describe the test for CO₂"
            ),
            definitions = listOf(
                "Allotrope" to "Different structural forms of the same element in the same state.",
                "Diamond" to "A giant covalent allotrope of carbon, hardest natural substance, non-conductor.",
                "Graphite" to "A giant covalent allotrope of carbon, soft and a good conductor."
            ),
            formulas = listOf(
                "Combustion" to "C + O₂ → CO₂",
                "Test for CO₂" to "CO₂ + Ca(OH)₂ → CaCO₃ + H₂O (limewater turns milky)"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Testing for carbon(IV) oxide",
                    problem = "Describe how to test for carbon(IV) oxide gas.",
                    steps = listOf(
                        "Bubble the gas through freshly prepared limewater, Ca(OH)₂.",
                        "The limewater turns milky or cloudy.",
                        "This is due to insoluble calcium carbonate: CO₂ + Ca(OH)₂ → CaCO₃ + H₂O.",
                        "Excess CO₂ can clear the milkiness again by forming calcium hydrogencarbonate."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking diamond and graphite are different elements — both are pure carbon.",
                "Believing CO₂ supports combustion; it extinguishes a flame."
            ),
            examTips = listOf(
                "Diamond: tetrahedral, non-conductor. Graphite: layers, conductor, lubricant.",
                "Learn the limewater test word-for-word."
            ),
            practice = listOf(
                q("Which allotrope of carbon conducts electricity?", listOf("Diamond", "Graphite", "Coke", "Charcoal"), 1, "Graphite has delocalised electrons."),
                q("Limewater turns milky in the presence of", listOf("oxygen", "hydrogen", "carbon(IV) oxide", "nitrogen"), 2, "CO₂ forms calcium carbonate.")
            )
        ),

        "organic" to LessonTemplate(
            subtopics = listOf("Hydrocarbons", "Alkanes, alkenes and alkynes", "Homologous series", "Isomerism and functional groups"),
            objectives = listOf(
                "Define hydrocarbons and homologous series",
                "Use general formulas for alkanes and alkenes",
                "Test for unsaturation",
                "Describe isomerism"
            ),
            definitions = listOf(
                "Hydrocarbon" to "A compound containing only carbon and hydrogen.",
                "Alkane" to "A saturated hydrocarbon with only single C–C bonds.",
                "Alkene" to "An unsaturated hydrocarbon containing a C=C double bond.",
                "Homologous series" to "A family with the same functional group and general formula differing by CH₂."
            ),
            formulas = listOf(
                "Alkane" to "CₙH₂ₙ₊₂",
                "Alkene" to "CₙH₂ₙ",
                "Alkyne" to "CₙH₂ₙ₋₂"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Testing for unsaturation",
                    problem = "Describe how to distinguish ethene from ethane in the laboratory.",
                    steps = listOf(
                        "Add each gas to bromine water (orange-brown).",
                        "Ethene decolourises bromine water rapidly because it is unsaturated (has a C=C).",
                        "Ethane does not decolourise bromine water because it is saturated.",
                        "So the decolourisation test shows the presence of a C=C double bond."
                    )
                )
            ),
            misconceptions = listOf(
                "Confusing saturated (single bonds) with unsaturated (multiple bonds).",
                "Thinking alkenes and alkanes have the same general formula."
            ),
            examTips = listOf(
                "Memorise the three general formulas.",
                "Bromine water decolourisation is the standard test for C=C."
            ),
            practice = listOf(
                q("The general formula of alkanes is", listOf("CₙH₂ₙ", "CₙH₂ₙ₊₂", "CₙH₂ₙ₋₂", "CₙHₙ"), 1, "Alkanes are saturated: CₙH₂ₙ₊₂."),
                q("An unsaturated hydrocarbon will decolourise", listOf("limewater", "bromine water", "sodium chloride", "water"), 1, "Bromine water tests for the C=C bond.")
            )
        ),

        "rate" to LessonTemplate(
            subtopics = listOf("Rate of reaction", "Collision theory", "Factors affecting rate", "Catalysts"),
            objectives = listOf(
                "Define rate of reaction",
                "Explain collision theory",
                "List factors affecting rate",
                "Explain how catalysts work"
            ),
            definitions = listOf(
                "Rate of reaction" to "The change in concentration of a reactant or product per unit time.",
                "Activation energy" to "The minimum energy particles need to react.",
                "Catalyst" to "A substance that increases the rate by lowering activation energy without being used up.",
                "Collision theory" to "Particles must collide with sufficient energy and correct orientation to react."
            ),
            formulas = listOf(
                "Rate" to "rate = change in concentration ÷ time"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Effect of temperature",
                    problem = "Explain why increasing the temperature increases the rate of a reaction.",
                    steps = listOf(
                        "Higher temperature gives particles more kinetic energy.",
                        "Particles move faster and collide more frequently.",
                        "More particles have energy greater than the activation energy.",
                        "Both more frequent and more energetic collisions increase the rate."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a catalyst increases the yield — it speeds up the rate, not the amount of product at equilibrium.",
                "Believing a catalyst is used up; it is regenerated."
            ),
            examTips = listOf(
                "Use collision theory language for every rate question.",
                "Compare rates by quoting concentration–time graphs."
            ),
            practice = listOf(
                q("A catalyst increases the rate of a reaction by", listOf("raising activation energy", "lowering activation energy", "adding product", "increasing mass"), 1, "It provides an alternative path with lower activation energy.")
            )
        ),

        "equilibrium" to LessonTemplate(
            subtopics = listOf("Reversible reactions", "Dynamic equilibrium", "Le Chatelier's principle", "The Haber process"),
            objectives = listOf(
                "Define dynamic equilibrium",
                "State Le Chatelier's principle",
                "Predict the effect of conditions on equilibrium"
            ),
            definitions = listOf(
                "Reversible reaction" to "A reaction in which products can react to reform the reactants.",
                "Dynamic equilibrium" to "A state where forward and reverse reactions occur at equal rates in a closed system.",
                "Le Chatelier's principle" to "If a change is imposed on a system at equilibrium, the position shifts to oppose the change."
            ),
            formulas = listOf(
                "Equilibrium constant" to "Kc = [products] / [reactants] (raised to stoichiometric powers)"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Pressure and the Haber process",
                    problem = "For N₂ + 3H₂ ⇌ 2NH₃, predict the effect of increasing pressure.",
                    steps = listOf(
                        "Count moles of gas: reactants 1 + 3 = 4; products 2.",
                        "Increasing pressure favours the side with fewer gas molecules.",
                        "The forward reaction produces fewer molecules.",
                        "So the equilibrium shifts to the right, making more ammonia."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking reactions stop at equilibrium — both reactions continue at equal rates.",
                "Believing a catalyst shifts the equilibrium position; it only speeds up reaching it."
            ),
            examTips = listOf(
                "Answer equilibrium questions in three parts: direction of shift, reason, effect on yield.",
                "Count gaseous moles carefully."
            ),
            practice = listOf(
                q("At dynamic equilibrium the forward and reverse reaction rates are", listOf("zero", "equal", "unequal", "changing"), 1, "Rates are equal, so concentrations stay constant.")
            )
        ),

        "electrolysis" to LessonTemplate(
            subtopics = listOf("Electrolytes", "The electrolytic cell", "Products at the electrodes", "Industrial electrolysis"),
            objectives = listOf(
                "Define electrolyte and electrolysis",
                "Identify the cathode and anode",
                "Predict products at each electrode"
            ),
            definitions = listOf(
                "Electrolysis" to "The decomposition of a substance by passing an electric current through its molten or aqueous form.",
                "Electrolyte" to "A substance whose molten or aqueous form conducts electricity through ions.",
                "Cathode" to "The negative electrode where reduction (gain of electrons) occurs.",
                "Anode" to "The positive electrode where oxidation (loss of electrons) occurs."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                WorkedExample(
                    title = "Electrolysis of molten sodium chloride",
                    problem = "State the products at each electrode during the electrolysis of molten NaCl.",
                    steps = listOf(
                        "Molten NaCl contains Na⁺ and Cl⁻ ions.",
                        "Cations (Na⁺) move to the cathode (negative electrode).",
                        "At the cathode: Na⁺ + e⁻ → Na (reduction).",
                        "Anions (Cl⁻) move to the anode: 2Cl⁻ → Cl₂ + 2e⁻ (oxidation)."
                    )
                )
            ),
            misconceptions = listOf(
                "Swapping the electrodes — remember CATION goes to CATHODE.",
                "Thinking electrodes are consumed; in inert-electrode electrolysis they are not."
            ),
            examTips = listOf(
                "Always write half-equations for each electrode.",
                "Name the ions present before predicting products."
            ),
            practice = listOf(
                q("Reduction occurs at the", listOf("anode", "cathode", "electrolyte", "burette"), 1, "The cathode is where electrons are gained.")
            )
        ),

        "nuclear" to LessonTemplate(
            subtopics = listOf("Radioactivity", "Alpha, beta and gamma radiation", "Half-life", "Fission and fusion"),
            objectives = listOf(
                "Describe the three types of radiation",
                "Perform half-life calculations",
                "Distinguish fission from fusion"
            ),
            definitions = listOf(
                "Radioactivity" to "The spontaneous emission of radiation from unstable nuclei.",
                "Half-life" to "The time for half the atoms in a radioactive sample to decay.",
                "Fission" to "Splitting a heavy nucleus into lighter nuclei with release of energy.",
                "Fusion" to "Joining light nuclei to form a heavier nucleus with release of energy."
            ),
            formulas = listOf(
                "Half-life" to "remaining fraction = (1/2)^(t ÷ t½)"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Half-life calculation",
                    problem = "An 80 g sample of a radioisotope has a half-life of 5 days. What mass remains after 15 days?",
                    steps = listOf(
                        "Number of half-lives = 15 ÷ 5 = 3.",
                        "Each half-life halves the remaining mass.",
                        "After 1: 40 g, after 2: 20 g, after 3: 10 g.",
                        "So 10 g remains."
                    )
                )
            ),
            misconceptions = listOf(
                "Confusing fission (splitting) with fusion (joining).",
                "Thinking radiation is always harmful; it also has medical and industrial uses."
            ),
            examTips = listOf(
                "Count half-lives first, then divide the mass repeatedly by 2.",
                "Gamma is the most penetrating; alpha the least."
            ),
            practice = listOf(
                q("After two half-lives the fraction of a radioactive sample remaining is", listOf("1/2", "1/4", "1/8", "1/3"), 1, "Each half-life halves the amount: 1/2 × 1/2 = 1/4."),
                q("The most penetrating radiation is", listOf("alpha", "beta", "gamma", "all equal"), 2, "Gamma rays are the most penetrating.")
            )
        ),

        "titration" to LessonTemplate(
            subtopics = listOf("Standard solutions", "The burette and pipette", "Choosing an indicator", "Titration calculations"),
            objectives = listOf(
                "Describe the titration procedure",
                "Choose a suitable indicator",
                "Perform titration calculations"
            ),
            definitions = listOf(
                "Titration" to "A method of finding an unknown concentration by reacting it with a solution of known concentration.",
                "Standard solution" to "A solution of accurately known concentration.",
                "Endpoint" to "The point at which the indicator changes colour.",
                "Indicator" to "A substance that changes colour at the endpoint."
            ),
            formulas = listOf(
                "Moles" to "moles = concentration × volume (dm³)",
                "Concordant results" to "titres within 0.10 cm³ of each other",
                "Acid–base" to "CaVa ÷ CbVb = na ÷ nb"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Finding concentration",
                    problem = "25.0 cm³ of 0.10 mol/dm³ NaOH is neutralised by 25.0 cm³ of HCl. Find the concentration of the acid.",
                    steps = listOf(
                        "Convert volume to dm³: 25.0 cm³ = 0.0250 dm³.",
                        "Moles of NaOH = 0.10 × 0.0250 = 0.00250 mol.",
                        "Reaction is 1:1, so moles of HCl = 0.00250 mol.",
                        "Concentration of HCl = 0.00250 ÷ 0.0250 = 0.10 mol/dm³."
                    )
                )
            ),
            misconceptions = listOf(
                "Reading the top instead of the bottom of the meniscus.",
                "Confusing the endpoint with the equivalence point."
            ),
            examTips = listOf(
                "Use average of concordant titres only.",
                "State the indicator and its colour change."
            ),
            practice = listOf(
                q("The number of moles in 25.0 cm³ of 0.10 mol/dm³ solution is", listOf("0.25", "0.0025", "25", "2.5"), 1, "moles = 0.10 × 0.025 = 0.0025 mol."),
                q("For a strong acid–strong base titration a suitable indicator is", listOf("phenolphthalein", "starch", "litmus only", "universal indicator"), 0, "Phenolphthalein works well for strong acid–strong base.")
            )
        ),

        "industry" to LessonTemplate(
            subtopics = listOf("The chemical industry", "The Haber process", "The Contact process", "Raw materials and by-products"),
            objectives = listOf(
                "Describe a major industrial process",
                "State the conditions used",
                "Explain the choice of conditions using equilibrium ideas"
            ),
            definitions = listOf(
                "Raw material" to "A substance used as a starting input in a manufacturing process.",
                "By-product" to "A secondary product formed in addition to the main product.",
                "Catalyst" to "A substance that speeds a reaction by lowering activation energy."
            ),
            formulas = listOf(
                "Contact process" to "2SO₂ + O₂ ⇌ 2SO₃ (catalyst: V₂O₅)",
                "Haber process" to "N₂ + 3H₂ ⇌ 2NH₃ (catalyst: iron)"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Choosing Haber conditions",
                    problem = "Explain the conditions used in the Haber process to make ammonia.",
                    steps = listOf(
                        "The reaction N₂ + 3H₂ ⇌ 2NH₃ is exothermic and reduces gas moles.",
                        "High pressure (about 200 atm) shifts equilibrium to the right for more ammonia.",
                        "A moderately high temperature (about 450 °C) balances rate against yield.",
                        "An iron catalyst speeds up the reaction without changing the yield."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking industry uses very high temperature only — that lowers yield for exothermic reactions.",
                "Believing catalysts change the yield; they change the rate."
            ),
            examTips = listOf(
                "Quote the catalyst, temperature and pressure for each named process.",
                "Explain condition choices with Le Chatelier's principle."
            ),
            practice = listOf(
                q("The catalyst used in the Haber process is", listOf("vanadium(V) oxide", "iron", "platinum", "nickel"), 1, "Iron is the catalyst for ammonia synthesis."),
                q("The Contact process manufactures", listOf("ammonia", "sulphuric acid", "nitric acid", "sodium hydroxide"), 1, "The Contact process makes sulphuric acid.")
            )
        ),

        "redox" to LessonTemplate(
            subtopics = listOf("Oxidation and reduction", "Oxidation numbers", "Oxidising and reducing agents", "Redox in cells"),
            objectives = listOf(
                "Define oxidation and reduction in terms of electrons",
                "Assign oxidation numbers to atoms in a species",
                "Identify oxidising and reducing agents",
                "Balance simple redox half-equations"
            ),
            definitions = listOf(
                "Oxidation" to "The loss of electrons (or increase in oxidation number) by a species.",
                "Reduction" to "The gain of electrons (or decrease in oxidation number) by a species.",
                "Oxidising agent" to "A species that accepts electrons and is itself reduced.",
                "Reducing agent" to "A species that donates electrons and is itself oxidised."
            ),
            formulas = listOf(
                "Electron mnemonic" to "OIL RIG — Oxidation Is Loss, Reduction Is Gain of electrons",
                "Oxidation numbers" to "Sum of oxidation numbers = overall charge of the species",
                "Reduction half-equation" to "Fe³⁺ + e⁻ → Fe²⁺"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Assigning an oxidation number",
                    problem = "Find the oxidation number of manganese in the permanganate ion MnO₄⁻.",
                    steps = listOf(
                        "Oxygen is normally −2, so four oxygen atoms contribute −8.",
                        "The overall charge of the ion is −1.",
                        "Let the oxidation number of Mn be x: x + (−8) = −1.",
                        "Therefore x = +7, so manganese is +7 in MnO₄⁻."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking oxidation always needs oxygen — it is defined by loss of electrons.",
                "Believing the oxidising agent is itself oxidised; it is reduced as it accepts electrons."
            ),
            examTips = listOf(
                "Justify oxidation and reduction with OIL RIG: name the electron loss or gain.",
                "Balance half-equations for both atoms and charge, then combine them."
            ),
            practice = listOf(
                q("Oxidation is the", listOf("gain of electrons", "loss of electrons", "gain of protons", "loss of neutrons"), 1, "Oxidation is loss of electrons (OIL RIG)."),
                q("The oxidising agent in a redox reaction is the species that", listOf("loses electrons", "gains electrons", "gains protons", "forms a precipitate"), 1, "The oxidising agent accepts electrons and is reduced.")
            )
        ),

        "energetics" to LessonTemplate(
            subtopics = listOf("Exothermic and endothermic reactions", "Enthalpy change", "Heat of neutralisation", "Bond breaking and forming"),
            objectives = listOf(
                "Distinguish exothermic from endothermic reactions",
                "Define enthalpy change",
                "Calculate the heat of neutralisation from experimental data",
                "Relate bond breaking and bond forming to enthalpy change"
            ),
            definitions = listOf(
                "Enthalpy change (ΔH)" to "The heat energy transferred at constant pressure during a reaction.",
                "Exothermic reaction" to "A reaction that releases heat to the surroundings (ΔH is negative).",
                "Endothermic reaction" to "A reaction that absorbs heat from the surroundings (ΔH is positive).",
                "Heat of neutralisation" to "The enthalpy change when one mole of water is formed from an acid and a base."
            ),
            formulas = listOf(
                "Heat released" to "Q = mcΔT",
                "Moles of water formed" to "n = c × V",
                "Molar enthalpy change" to "ΔH = −Q / n"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Heat of neutralisation from a temperature rise",
                    problem = "25.0 cm³ of 1.0 mol/dm³ HCl is mixed with 25.0 cm³ of 1.0 mol/dm³ NaOH; the temperature rises by 6.0 °C. Calculate the heat of neutralisation. (c = 4.2 J g⁻¹ °C⁻¹, density of solution = 1.0 g/cm³.)",
                    steps = listOf(
                        "Total volume = 50.0 cm³, so the mass of solution = 50.0 g.",
                        "Heat released Q = mcΔT = 50.0 × 4.2 × 6.0 = 1260 J.",
                        "Moles of water formed = c × V = 1.0 × 0.025 = 0.025 mol.",
                        "ΔH = −Q / n = −1260 / 0.025 = −50400 J/mol = −50.4 kJ/mol."
                    )
                )
            ),
            misconceptions = listOf(
                "Mixing up the signs of ΔH for exothermic and endothermic changes.",
                "Forgetting to divide by the number of moles when finding a molar enthalpy change."
            ),
            examTips = listOf(
                "Use the total mass of solution (not just the water) in Q = mcΔT.",
                "Quote the answer in kJ mol⁻¹ with the correct sign."
            ),
            practice = listOf(
                q("A reaction that releases heat to the surroundings is", listOf("endothermic", "exothermic", "neutral", "catalytic"), 1, "Exothermic reactions release heat."),
                q("In Q = mcΔT, the symbol c stands for the", listOf("number of moles", "specific heat capacity", "concentration", "mass of water"), 1, "c is the specific heat capacity.")
            )
        ),

        "qualitative" to LessonTemplate(
            subtopics = listOf("Flame tests", "Tests for cations", "Tests for anions", "Identifying an unknown sample"),
            objectives = listOf(
                "Describe tests for common cations and anions",
                "Interpret the colour and solubility of precipitates",
                "Identify an unknown salt from its test results"
            ),
            definitions = listOf(
                "Qualitative analysis" to "The identification of substances present in a sample, without measuring amounts.",
                "Cation" to "A positively charged ion.",
                "Anion" to "A negatively charged ion.",
                "Precipitate" to "An insoluble solid formed when two solutions react."
            ),
            formulas = listOf(
                "Test for CO₃²⁻" to "Add dilute acid → effervescence; gas turns limewater milky",
                "Test for SO₄²⁻" to "Add BaCl₂ solution → white precipitate",
                "Test for Cl⁻" to "Add AgNO₃ solution → white precipitate, soluble in ammonia",
                "Test for Cu²⁺" to "Add NaOH solution → pale blue precipitate"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Identifying the anions in a sample",
                    problem = "A solution gives a white precipitate with AgNO₃ that dissolves in ammonia, and a white precipitate with BaCl₂. Identify the anions present.",
                    steps = listOf(
                        "A white precipitate with AgNO₃ that dissolves in ammonia indicates chloride ions.",
                        "A white precipitate with BaCl₂ indicates sulfate ions.",
                        "Different reagents give different precipitates, so both tests are independent.",
                        "The sample therefore contains both chloride and sulfate ions."
                    )
                )
            ),
            misconceptions = listOf(
                "Confusing the carbonate test (dilute acid) with the sulfate test (barium chloride).",
                "Ignoring the colour and solubility of a precipitate when identifying an ion."
            ),
            examTips = listOf(
                "For every test state the reagent, the observation and the conclusion.",
                "Note where a syllabus requires solubility in excess reagent."
            ),
            practice = listOf(
                q("A white precipitate with silver nitrate that dissolves in ammonia indicates", listOf("sulfate", "chloride", "carbonate", "nitrate"), 1, "Silver chloride is white and soluble in ammonia."),
                q("The gas that turns limewater milky in a carbonate test is", listOf("oxygen", "hydrogen", "carbon dioxide", "ammonia"), 2, "Carbon dioxide turns limewater milky.")
            )
        ),

        "practical" to LessonTemplate(
            subtopics = listOf("Apparatus and its uses", "Measurement and accuracy", "Planning a fair test", "Recording observations safely"),
            objectives = listOf(
                "Choose suitable apparatus for a task",
                "Measure volume, mass and temperature accurately",
                "Plan a safe, fair procedure",
                "Record reliable observations and results"
            ),
            definitions = listOf(
                "Accuracy" to "How close a measurement is to the true value.",
                "Precision" to "How close repeated measurements are to one another.",
                "Control variable" to "A quantity kept constant so that a test is fair.",
                "Titration" to "A volumetric procedure measuring the volume of one solution that reacts exactly with another."
            ),
            formulas = listOf(
                "Accurate fixed volume" to "Use a pipette for a fixed volume and a burette for a variable volume",
                "Reading a burette" to "Read the bottom of the meniscus at eye level"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "Planning a fair test",
                    problem = "Plan an experiment to find how temperature affects the rate of reaction between sodium thiosulfate solution and dilute acid.",
                    steps = listOf(
                        "Choose the reaction and decide to follow a fixed volume and concentration of each reactant.",
                        "Vary only the temperature as the independent variable.",
                        "Measure the time for a fixed mark to become obscured as the dependent variable.",
                        "Keep volumes, concentrations and the observer constant, and repeat each temperature for reliability."
                    )
                )
            ),
            misconceptions = listOf(
                "Assuming more decimal places always means a more accurate result.",
                "Reading a burette or pipette at the wrong eye level."
            ),
            examTips = listOf(
                "Name apparatus precisely — burette, pipette, conical flask.",
                "In a plan, state the variable changed, the variable measured and the variable controlled."
            ),
            practice = listOf(
                q("The apparatus used to deliver a small fixed volume accurately is a", listOf("beaker", "measuring cylinder", "pipette", "test tube"), 2, "A pipette delivers an accurate fixed volume."),
                q("A quantity kept constant in an experiment is the", listOf("dependent variable", "independent variable", "control variable", "anomaly"), 2, "The control variable is held constant for a fair test.")
            )
        ),

        "environment" to LessonTemplate(
            subtopics = listOf("Composition of air", "Air pollution", "Water pollution", "Greenhouse gases and waste"),
            objectives = listOf(
                "State the composition of clean air",
                "Describe common air pollutants and their sources",
                "Explain the effects of pollutants",
                "Describe ways of reducing pollution"
            ),
            definitions = listOf(
                "Pollutant" to "A substance present in the environment in a harmful amount.",
                "Greenhouse gas" to "A gas that absorbs and re-emits infrared radiation, warming the atmosphere.",
                "Acid rain" to "Rain made acidic by dissolved sulfur dioxide and nitrogen oxides."
            ),
            formulas = listOf(
                "Acid rain from sulfur dioxide" to "SO₂ + H₂O + ½O₂ → H₂SO₄",
                "Incomplete combustion" to "2C + O₂ → 2CO"
            ),
            workedExamples = listOf(
                WorkedExample(
                    title = "How sulfur dioxide causes acid rain",
                    problem = "Explain how burning a sulfur-containing fossil fuel can cause acid rain, and give two harmful effects.",
                    steps = listOf(
                        "Sulfur in the fuel burns in oxygen to form sulfur dioxide.",
                        "Sulfur dioxide dissolves in rain water and is oxidised to sulfuric acid.",
                        "The acidic rain lowers the pH of soils and lakes.",
                        "It can damage plants, harm fish and corrode limestone buildings."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking carbon dioxide is the only greenhouse gas.",
                "Confusing the greenhouse effect with the ozone hole."
            ),
            examTips = listOf(
                "For each pollutant give its source and at least one effect.",
                "Balance equations for the formation of acid rain."
            ),
            practice = listOf(
                q("The gas mainly responsible for acid rain when fossil fuels are burned is", listOf("oxygen", "sulfur dioxide", "nitrogen", "argon"), 1, "Sulfur dioxide forms sulfuric acid in rain."),
                q("Which gas is a product of incomplete combustion?", listOf("carbon dioxide", "carbon monoxide", "nitrogen", "helium"), 1, "Incomplete combustion produces carbon monoxide.")
            )
        ),

        "revision" to LessonTemplate(
            subtopics = listOf("Planning revision", "Using past questions", "Command words", "Managing examination time"),
            objectives = listOf(
                "Plan an effective revision timetable",
                "Interpret command words in questions",
                "Apply good examination technique",
                "Manage time in an examination"
            ),
            definitions = listOf(
                "Command word" to "A verb in a question (define, explain, calculate) that shows how detailed the answer must be.",
                "Revision" to "The systematic review of learned material in preparation for an assessment."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                WorkedExample(
                    title = "Interpreting command words",
                    problem = "Contrast what is required by the command words 'state', 'explain' and 'calculate'.",
                    steps = listOf(
                        "'State' asks for a brief fact with no reason.",
                        "'Explain' asks for a reason or a mechanism.",
                        "'Calculate' asks for working and an answer with units.",
                        "Match the depth of your answer to the command word and the marks available."
                    )
                )
            ),
            misconceptions = listOf(
                "Writing a long answer for a question worth only one mark.",
                "Failing to show working in a calculation question."
            ),
            examTips = listOf(
                "Allocate time in proportion to the marks for each question.",
                "Read the whole paper before you start writing."
            ),
            practice = listOf(
                q("The command word 'explain' requires you to", listOf("give a single word", "give a reason", "draw a diagram", "calculate a value"), 1, "Explain means give reasons."),
                q("Before starting an examination you should", listOf("answer question 1 first", "read the whole paper", "ignore the instructions", "guess the topics"), 1, "Reading the whole paper first helps you plan.")
            )
        )
    )
}
