package com.chemai.learn.chem.content.curriculum

/**
 * Topic-specific lessons for SS3 Second Term, one entry per syllabus topic.
 * Keys follow the stable `"<LEVEL>|<Term>|<Title>"` form used by [TopicLessons].
 */
internal object TopicLessonsSS3T2 {

    val all: Map<String, LessonTemplate> = mapOf(

        "SS3|Second Term|Nuclear Chemistry" to LessonTemplate(
            subtopics = listOf(
                "The structure of the nucleus",
                "Protons, neutrons and nuclide notation",
                "Isotopes and relative atomic mass",
                "Forces inside the nucleus",
                "Stability of nuclides"
            ),
            objectives = listOf(
                "Describe the composition of the atomic nucleus in terms of protons and neutrons",
                "Write nuclide symbols using mass number and atomic number",
                "Explain what isotopes are and why some nuclei are unstable",
                "Relate nuclear stability to the ratio of neutrons to protons"
            ),
            definitions = listOf(
                "Nucleon" to "A proton or a neutron, that is, a particle found in the nucleus of an atom.",
                "Nuclide" to "A particular atomic species defined by a given number of protons and neutrons in its nucleus.",
                "Isotopes" to "Atoms of the same element with the same number of protons but different numbers of neutrons.",
                "Mass number" to "The total number of protons and neutrons (nucleons) in the nucleus of an atom."
            ),
            formulas = listOf(
                "Nuclide notation" to "ᴬ_Z X, where A = mass number and Z = atomic number",
                "Neutron number" to "N = A − Z",
                "Relative atomic mass" to "Ar = Σ(abundance × mass number) ÷ 100"
            ),
            workedExamples = listOf(
                we(
                    "Counting nucleons in a nuclide",
                    "For the nuclide ²³⁵_92 U, state the number of protons, neutrons and electrons.",
                    listOf(
                        "The lower number, 92, is the atomic number, so there are 92 protons.",
                        "The upper number, 235, is the mass number, so protons plus neutrons equal 235.",
                        "The number of neutrons is 235 − 92 = 143.",
                        "A neutral atom has equal numbers of protons and electrons, so there are also 92 electrons."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the mass number equals the number of neutrons only — it counts protons as well.",
                "Believing isotopes of an element have different chemical properties; their chemistry is nearly identical.",
                "Confusing atomic number (protons) with mass number (protons plus neutrons)."
            ),
            examTips = listOf(
                "Always put the mass number at the top and the atomic number at the bottom of a nuclide symbol.",
                "Remember atoms of the same element always have the same atomic number, even when isotopes differ."
            ),
            practice = listOf(
                pq("The nucleus of an atom is made up of", listOf("protons and electrons", "protons and neutrons", "neutrons and electrons", "electrons only"), 1, "The nucleus contains protons and neutrons."),
                pq("Isotopes of the same element differ in the number of", listOf("protons", "electrons", "neutrons", "ions"), 2, "Isotopes have the same protons but different neutrons."),
                pq("For the nuclide ¹⁴_6 C, the number of neutrons is", listOf("6", "8", "14", "20"), 1, "Neutrons = mass number − atomic number = 14 − 6 = 8."),
                pq("The nucleon number of an atom is the total number of", listOf("protons only", "neutrons only", "protons and neutrons", "protons and electrons"), 2, "The nucleon (mass) number is protons plus neutrons.")
            ),
            introduction = "Nuclear chemistry begins with the tiny, dense centre of the atom, the nucleus, where protons and neutrons are packed together. Understanding how these particles are arranged explains everything from isotopes to radioactivity.",
            detailedExplanation = "The nucleus of an atom contains protons, which carry a positive charge, and neutrons, which carry no charge; together these are called nucleons. The number of protons is the atomic number, Z, and it decides which element the atom is, while the total number of protons and neutrons is the mass number, A. A nuclide is written with its mass number at the top and its atomic number at the bottom, so ²³⁵_92 U tells us there are 92 protons and 143 neutrons. Isotopes are atoms of the same element that have the same number of protons but different numbers of neutrons, which changes only the mass and not the chemical behaviour. The relative atomic mass of an element is the weighted average of the masses of its isotopes, which is why it is often not a whole number. Inside the nucleus, the strong nuclear force holds the nucleons together against the electrostatic repulsion of the protons, and the balance of neutrons to protons determines whether a nuclide is stable or tends to decay."
        ),

        "SS3|Second Term|Radioactivity" to LessonTemplate(
            subtopics = listOf(
                "Meaning and discovery of radioactivity",
                "Alpha, beta and gamma radiation",
                "Properties of the three radiations",
                "Penetrating and ionising powers",
                "Dangers and safe handling of radioactive materials"
            ),
            objectives = listOf(
                "Explain what radioactivity is and name the three types of radiation",
                "State the charge, mass and nature of alpha, beta and gamma rays",
                "Compare the penetrating and ionising powers of the three radiations",
                "Describe the hazards of radiation and precautions for handling sources"
            ),
            definitions = listOf(
                "Radioactivity" to "The spontaneous disintegration of unstable nuclei with the emission of alpha, beta or gamma radiation.",
                "Alpha particle" to "A helium nucleus, ⁴_2 He, made of two protons and two neutrons, carrying a 2+ charge.",
                "Beta particle" to "A fast-moving electron emitted when a neutron changes into a proton in the nucleus.",
                "Gamma ray" to "A high-energy electromagnetic wave with no charge and no mass, emitted when a nucleus loses surplus energy."
            ),
            formulas = listOf(
                "Alpha emission" to "ᴬ_Z X → ᴬ⁻⁴_(Z−2) Y + ⁴_2 He",
                "Beta emission" to "ᴬ_Z X → ᴬ_(Z+1) Y + ⁰_(−1) e",
                "Gamma emission" to "ᴬ_Z X* → ᴬ_Z X + γ"
            ),
            workedExamples = listOf(
                we(
                    "Writing an alpha decay equation",
                    "Radium-226 emits an alpha particle. Write the balanced nuclear equation.",
                    listOf(
                        "Start with the parent nuclide, ²²⁶_88 Ra, and the alpha particle, ⁴_2 He.",
                        "Balance the mass numbers: 226 − 4 = 222, so the daughter has mass number 222.",
                        "Balance the atomic numbers: 88 − 2 = 86, which is the element radon.",
                        "The balanced equation is ²²⁶_88 Ra → ²²²_86 Rn + ⁴_2 He."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking gamma rays are particles — they are electromagnetic waves with no mass or charge.",
                "Believing beta particles come from the electron shells; they are produced inside the nucleus.",
                "Assuming all radiation is equally dangerous regardless of type and shielding."
            ),
            examTips = listOf(
                "Remember the order of penetrating power: gamma > beta > alpha.",
                "In decay equations, always balance both the mass numbers (top) and atomic numbers (bottom)."
            ),
            practice = listOf(
                pq("An alpha particle is identical to a", listOf("hydrogen nucleus", "helium nucleus", "free electron", "photon"), 1, "An alpha particle is a helium nucleus, ⁴_2 He."),
                pq("Which radiation has the greatest penetrating power?", listOf("Alpha", "Beta", "Gamma", "All are equal"), 2, "Gamma rays penetrate most because they have no charge or mass."),
                pq("When a nucleus emits a beta particle, its atomic number", listOf("decreases by 2", "increases by 1", "stays the same", "decreases by 1"), 1, "A neutron becomes a proton, so the atomic number rises by one."),
                pq("Alpha radiation has the strongest ionising power because it", listOf("is a wave", "has a large mass and 2+ charge", "has no charge", "travels fastest"), 1, "The large mass and double charge make alpha particles ionise strongly.")
            ),
            introduction = "Some atomic nuclei are naturally unstable and break down on their own, releasing particles and energy in a process called radioactivity. This spontaneous emission, discovered by Henri Becquerel and studied by the Curies, is the foundation of nuclear science.",
            detailedExplanation = "Radioactivity is the spontaneous disintegration of unstable nuclei, during which they emit alpha particles, beta particles or gamma rays. An alpha particle is a helium nucleus of two protons and two neutrons, so it is heavy and carries a 2+ charge, giving it strong ionising power but very little penetrating power, as it is stopped by a sheet of paper. A beta particle is a fast-moving electron produced when a neutron in the nucleus changes into a proton, so emission raises the atomic number by one; beta particles penetrate further than alpha but are stopped by a few millimetres of aluminium. Gamma rays are high-energy electromagnetic waves with no mass and no charge; they are the most penetrating and need thick lead or concrete to reduce them, but they ionise weakly. All three types of radiation can damage living cells by ionising molecules, so sources must be handled with tongs, kept in lead-lined containers and never pointed at people. The decay is random and cannot be predicted for a single nucleus, yet for a large sample the rate is measured by the half-life."
        ),

        "SS3|Second Term|Nuclear Fission and Fusion" to LessonTemplate(
            subtopics = listOf(
                "The meaning of nuclear fission",
                "The meaning of nuclear fusion",
                "Energy released in nuclear reactions",
                "The chain reaction and nuclear reactors",
                "Fission versus fusion"
            ),
            objectives = listOf(
                "Define nuclear fission and nuclear fusion",
                "Describe how a chain reaction is sustained in a nuclear reactor",
                "Explain the origin of the large energy released in nuclear reactions",
                "Compare the conditions and products of fission and fusion"
            ),
            definitions = listOf(
                "Nuclear fission" to "The splitting of a heavy nucleus into two lighter nuclei with the release of a large amount of energy.",
                "Nuclear fusion" to "The joining of two light nuclei to form a heavier nucleus with the release of a large amount of energy.",
                "Chain reaction" to "A self-sustaining series of fissions in which the neutrons released trigger further fissions.",
                "Mass defect" to "The difference between the mass of a nucleus and the sum of the masses of its separate nucleons, converted to energy."
            ),
            formulas = listOf(
                "Fission example" to "²³⁵_92 U + ¹_0 n → ¹⁴¹_56 Ba + ⁹²_36 Kr + 3 ¹_0 n",
                "Fusion example" to "²_1 H + ³_1 H → ⁴_2 He + ¹_0 n",
                "Mass–energy relation" to "E = mc²"
            ),
            workedExamples = listOf(
                we(
                    "Understanding a fission chain reaction",
                    "Explain how the fission of uranium-235 can lead to a chain reaction.",
                    listOf(
                        "A slow neutron is absorbed by a ²³⁵_92 U nucleus, making it unstable.",
                        "The nucleus splits into two lighter nuclei and releases about three neutrons.",
                        "Each released neutron can be absorbed by another uranium-235 nucleus.",
                        "If on average at least one neutron causes further fission, the reaction sustains itself as a chain reaction."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking fission and fusion are the same — fission splits nuclei, fusion joins them.",
                "Believing energy is created from nothing; a small mass is converted to energy, E = mc².",
                "Assuming nuclear power plants work by fusion, when they use controlled fission."
            ),
            examTips = listOf(
                "State clearly that fission is the splitting of a heavy nucleus and fusion joins light nuclei.",
                "Quote E = mc² to explain the conversion of mass defect into energy."
            ),
            practice = listOf(
                pq("Nuclear fission involves", listOf("joining two light nuclei", "splitting a heavy nucleus", "emitting an electron", "gaining an electron"), 1, "Fission is the splitting of a heavy nucleus into lighter ones."),
                pq("The energy released in a nuclear reaction comes from", listOf("burning the fuel", "a small loss of mass converted to energy", "the movement of electrons", "the formation of ions"), 1, "Mass defect is converted to energy according to E = mc²."),
                pq("Nuclear fusion is the process that powers", listOf("nuclear reactors on Earth", "the Sun and other stars", "coal-fired power stations", "batteries"), 1, "Fusion of hydrogen nuclei powers the Sun and stars."),
                pq("In a fission chain reaction, the particles that trigger further fissions are", listOf("protons", "electrons", "neutrons", "alpha particles"), 2, "Neutrons released in fission cause further fission reactions.")
            ),
            introduction = "The enormous energy locked inside atomic nuclei can be released in two opposite ways: by splitting heavy nuclei apart, called fission, or by joining light nuclei together, called fusion. Both power the modern world in very different ways.",
            detailedExplanation = "Nuclear fission is the splitting of a heavy, unstable nucleus such as uranium-235 into two lighter nuclei, together with neutrons and a large release of energy. When a slow neutron strikes a uranium-235 nucleus, the nucleus becomes unstable and breaks apart, giving fragments such as barium and krypton and about three fresh neutrons. These neutrons can go on to split other uranium nuclei, setting up a self-sustaining chain reaction that is controlled in a nuclear reactor by control rods that absorb surplus neutrons. Nuclear fusion is the opposite process: two light nuclei, usually isotopes of hydrogen, join to form a heavier nucleus such as helium, releasing even more energy per unit mass than fission. Fusion requires extremely high temperature and pressure to overcome the repulsion between nuclei, which is why it occurs naturally in the core of the Sun and stars but is very hard to achieve on Earth. In both processes the energy comes from a tiny loss of mass, called the mass defect, which is converted into energy according to Einstein's relation E = mc². Fission is used in power stations today, while controlled fusion remains an active research goal because its fuel is abundant and its waste is short-lived."
        ),

        "SS3|Second Term|Organic Chemistry Revision" to LessonTemplate(
            subtopics = listOf(
                "Homologous series and functional groups",
                "Alkanes, alkenes and alkynes",
                "Alkanols, alkanals and alkanoic acids",
                "Naming and isomerism",
                "Reactions that link the families together"
            ),
            objectives = listOf(
                "Recognise the main homologous series and their functional groups",
                "Name members of the alkane, alkene and alkanol families",
                "Describe the key reactions that convert one family into another",
                "Explain isomerism in simple organic compounds"
            ),
            definitions = listOf(
                "Homologous series" to "A family of organic compounds with the same functional group and general formula, differing by CH₂ units.",
                "Functional group" to "The atom or group of atoms that gives a compound its characteristic chemical reactions.",
                "Isomers" to "Compounds with the same molecular formula but different arrangements of atoms.",
                "Unsaturated compound" to "A compound that contains at least one carbon–carbon double or triple bond."
            ),
            formulas = listOf(
                "Alkanes" to "CnH2n+2",
                "Alkenes" to "CnH2n",
                "Alkanols" to "CnH2n+1OH",
                "Alkanoic acids" to "CnH2n+1COOH"
            ),
            workedExamples = listOf(
                we(
                    "Linking an alkene to an alcohol",
                    "Describe how ethene can be converted to ethanol and state the reagent and conditions.",
                    listOf(
                        "Ethene, CH₂=CH₂, is an unsaturated hydrocarbon with a double bond.",
                        "Water adds across the double bond in a reaction called hydration.",
                        "The reagent is steam with a phosphoric acid catalyst at high temperature and pressure.",
                        "The product is ethanol: CH₂=CH₂ + H₂O → CH₃CH₂OH."
                    )
                )
            ),
            misconceptions = listOf(
                "Mixing up the general formulas of alkanes and alkenes — alkenes have two fewer hydrogens.",
                "Thinking all alcohols are the same; primary, secondary and tertiary alcohols react differently.",
                "Assuming isomers always have the same physical properties despite different structures."
            ),
            examTips = listOf(
                "Learn the general formula and functional group of each series; examiners test these together.",
                "When naming, always find the longest chain and number from the end nearest the functional group."
            ),
            practice = listOf(
                pq("The general formula of the alkenes is", listOf("CnH2n+2", "CnH2n", "CnH2n+1OH", "CnH2n+1COOH"), 1, "Alkenes contain one double bond and follow CnH2n."),
                pq("The functional group of an alkanol is", listOf("−COOH", "−OH", "−CHO", "C=C"), 1, "Alkanols contain the hydroxyl group, −OH."),
                pq("Compounds with the same molecular formula but different structures are", listOf("isotopes", "isomers", "allotropes", "polymers"), 1, "Isomers share a molecular formula but differ in structure."),
                pq("Ethene is described as unsaturated because it contains", listOf("only single bonds", "a carbon–carbon double bond", "an OH group", "a carboxyl group"), 1, "A carbon–carbon double bond makes ethene unsaturated.")
            ),
            introduction = "Organic chemistry is easier to revise when you see it as a few families of compounds linked by a handful of reactions. This lesson pulls together the homologous series, their functional groups and the conversions between them.",
            detailedExplanation = "Organic compounds are organised into homologous series, families that share a functional group and general formula and differ by CH₂ units. Alkanes, with formula CnH2n+2, are saturated and react mainly by substitution with halogens in sunlight. Alkenes, CnH2n, contain a carbon–carbon double bond, are unsaturated and readily undergo addition reactions, such as adding hydrogen, water or bromine across the double bond. Alkanols, CnH2n+1OH, contain the hydroxyl group and are made industrially by hydrating alkenes; they can be oxidised to aldehydes and then to alkanoic acids, and react with acids to form esters. Alkanoic acids, CnH2n+1COOH, carry the carboxyl group and react with metals, bases and carbonates. Beyond the families lies isomerism, where compounds with the same molecular formula have different structures and therefore different properties. Mastering the naming rules and these linking reactions lets you predict the product of almost any organic conversion in the examination."
        ),

        "SS3|Second Term|Inorganic Chemistry Revision" to LessonTemplate(
            subtopics = listOf(
                "Periodic table trends",
                "Reactions of metals and non-metals",
                "Acids, bases and salts",
                "Oxides and their classification",
                "Extraction and uses of common elements"
            ),
            objectives = listOf(
                "Recall the main periodic trends across periods and down groups",
                "Describe typical reactions of metals and non-metals with oxygen, water and acids",
                "Classify oxides as acidic, basic, amphoteric or neutral",
                "Explain the extraction of a metal such as iron or aluminium"
            ),
            definitions = listOf(
                "Electronegativity" to "The tendency of an atom to attract a shared pair of electrons in a covalent bond.",
                "Amphoteric oxide" to "An oxide that reacts with both acids and alkalis, such as aluminium oxide.",
                "Displacement reaction" to "A reaction in which a more reactive element replaces a less reactive one from its compound.",
                "Neutral oxide" to "An oxide that reacts with neither acid nor alkali, such as water or carbon monoxide."
            ),
            formulas = listOf(
                "Metal + acid" to "metal + acid → salt + hydrogen",
                "Metal oxide + acid" to "metal oxide + acid → salt + water",
                "Amphoteric example" to "Al₂O₃ + 2NaOH → 2NaAlO₂ + H₂O"
            ),
            workedExamples = listOf(
                we(
                    "Classifying an oxide",
                    "Explain why aluminium oxide is described as amphoteric.",
                    listOf(
                        "An amphoteric oxide reacts with both acids and alkalis.",
                        "With acid, aluminium oxide behaves as a base: Al₂O₃ + 6HCl → 2AlCl₃ + 3H₂O.",
                        "With alkali, it behaves as an acid: Al₂O₃ + 2NaOH → 2NaAlO₂ + H₂O.",
                        "Because it reacts with both, aluminium oxide is classified as amphoteric."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking reactivity increases across a period; it generally decreases from left to right.",
                "Believing all metal oxides are basic — some, like aluminium oxide, are amphoteric.",
                "Assuming a less reactive metal can displace a more reactive one; the reverse is true."
            ),
            examTips = listOf(
                "Use the reactivity series to predict displacement reactions and metal extraction methods.",
                "Remember the four oxide classes: acidic, basic, amphoteric and neutral, with an example of each."
            ),
            practice = listOf(
                pq("Across a period from left to right, metallic character", listOf("increases", "decreases", "stays the same", "varies randomly"), 1, "Metallic character decreases across a period as atoms become more non-metallic."),
                pq("Which oxide is amphoteric?", listOf("Na₂O", "CO₂", "Al₂O₃", "H₂O"), 2, "Aluminium oxide reacts with both acids and alkalis, so it is amphoteric."),
                pq("A metal reacts with a dilute acid to give a salt and", listOf("oxygen", "hydrogen", "carbon dioxide", "water"), 1, "Reactive metals displace hydrogen from dilute acids."),
                pq("In the reactivity series, a metal can displace from solution any metal", listOf("above it", "below it", "equal to it", "not in the series"), 1, "A metal displaces ions of less reactive metals that are below it.")
            ),
            introduction = "Inorganic chemistry ties together the periodic table, the behaviour of metals and non-metals, and the reactions of acids and bases. This revision lesson gathers the patterns that let you predict how elements and their compounds behave.",
            detailedExplanation = "Inorganic chemistry is built on the periodic table, where properties vary in regular ways: atomic size decreases and electronegativity increases across a period, while down a group metallic character rises and ionisation energy falls. Metals react with oxygen to form basic oxides, with water or steam according to their reactivity, and with dilute acids to give a salt and hydrogen; the reactivity series lets us predict displacement and choose an extraction method. Non-metals form acidic oxides that dissolve in water to give acids. Oxides fall into four classes: acidic, basic, amphoteric, and neutral, with aluminium oxide as the classic amphoteric example that reacts with both acids and alkalis. Acids neutralise bases to give salt and water, and the reaction of an acid with a carbonate releases carbon dioxide. Important elements such as iron and aluminium are extracted by reduction from their oxides, and their uses follow from their properties, completing the picture of how structure, reactivity and application connect."
        ),

        "SS3|Second Term|Chemical Calculations" to LessonTemplate(
            subtopics = listOf(
                "The mole and Avogadro's constant",
                "Molar mass and amount of substance",
                "Calculations from balanced equations",
                "Concentration and molar solutions",
                "Gas volumes at standard conditions"
            ),
            objectives = listOf(
                "Define the mole and use Avogadro's constant",
                "Calculate the amount of substance from mass and molar mass",
                "Use balanced equations to find reacting masses and volumes",
                "Calculate the concentration of a solution in mol dm⁻³"
            ),
            definitions = listOf(
                "Mole" to "The amount of substance that contains as many elementary particles as there are atoms in 12 g of carbon-12.",
                "Avogadro's constant" to "The number of particles in one mole, approximately 6.02 × 10²³.",
                "Molar mass" to "The mass of one mole of a substance, in grams per mole, numerically equal to its relative formula mass.",
                "Molar volume" to "The volume occupied by one mole of any gas, about 22.4 dm³ at standard temperature and pressure."
            ),
            formulas = listOf(
                "Amount of substance" to "n = m ÷ M",
                "Number of particles" to "N = n × 6.02 × 10²³",
                "Concentration" to "c = n ÷ V",
                "Gas volume at s.t.p." to "volume = n × 22.4 dm³"
            ),
            workedExamples = listOf(
                we(
                    "Calculating moles from mass",
                    "Calculate the number of moles in 11.0 g of carbon dioxide, CO₂ (M = 44 g mol⁻¹).",
                    listOf(
                        "Write the formula: n = m ÷ M.",
                        "Substitute the mass and molar mass: n = 11.0 ÷ 44.",
                        "Carry out the division to get 0.25.",
                        "There are 0.25 moles of carbon dioxide."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the mole is a mass rather than an amount of substance.",
                "Forgetting to balance equations before using mole ratios.",
                "Mixing up grams and moles in concentration calculations."
            ),
            examTips = listOf(
                "Always convert mass to moles first, apply the mole ratio from the balanced equation, then convert back.",
                "Quote units clearly and quote molar volume as 22.4 dm³ at s.t.p."
            ),
            practice = listOf(
                pq("One mole of any substance contains", listOf("6.02 × 10²³ particles", "12 particles", "22.4 particles", "1 particle"), 0, "Avogadro's constant is 6.02 × 10²³ particles per mole."),
                pq("The number of moles in 36 g of water (M = 18 g mol⁻¹) is", listOf("0.5", "1", "2", "18"), 2, "n = 36 ÷ 18 = 2 moles."),
                pq("Concentration in mol dm⁻³ is calculated as", listOf("moles × volume", "moles ÷ volume", "mass ÷ volume", "volume ÷ moles"), 1, "Concentration equals amount of solute divided by volume."),
                pq("At s.t.p., the volume of 1 mole of any gas is", listOf("11.2 dm³", "22.4 dm³", "24.0 dm³", "1 dm³"), 1, "The molar volume of a gas at s.t.p. is 22.4 dm³.")
            ),
            introduction = "Chemical calculations let us move confidently between masses, moles, volumes and concentrations. The mole is the bridge that turns a balanced equation into useful numerical answers.",
            detailedExplanation = "The mole is the chemist's counting unit: one mole of any substance contains Avogadro's number of particles, about 6.02 × 10²³. The mass of one mole is its molar mass, obtained by adding the relative atomic masses, so 18 g of water is one mole. The central formula n = m ÷ M converts a mass into moles, and multiplying by Avogadro's constant gives the number of particles. From a balanced equation the coefficients give the mole ratio, allowing reacting masses or gas volumes to be found: for gases, one mole occupies about 22.4 dm³ at standard temperature and pressure. For solutions, concentration in mol dm⁻³ is found by dividing the moles of solute by the volume in dm³. Because these relationships all pass through the mole, the reliable method is to convert whatever is given into moles, use the equation's ratio, and then convert to the required unit while keeping track of units throughout."
        ),

        "SS3|Second Term|Practical Chemistry" to LessonTemplate(
            subtopics = listOf(
                "Choosing and using apparatus",
                "Measurement and accuracy",
                "Separation techniques",
                "Safety in the school laboratory",
                "Recording observations and results"
            ),
            objectives = listOf(
                "Select suitable apparatus for heating, measuring and mixing",
                "Explain how to read a burette, thermometer and balance accurately",
                "Describe techniques for filtration, distillation and crystallisation",
                "State laboratory safety rules and how to record reliable results"
            ),
            definitions = listOf(
                "Filtrate" to "The clear liquid that passes through the filter paper during filtration.",
                "Decantation" to "Separating a liquid from a settled solid by carefully pouring off the liquid.",
                "Distillate" to "The liquid collected after condensation during distillation.",
                "Standard solution" to "A solution of accurately known concentration, prepared using a volumetric flask."
            ),
            formulas = listOf(
                "Heating a solid safely" to "use a test tube or crucible over a Bunsen burner",
                "Measuring a liquid accurately" to "read the burette at the bottom of the meniscus, eye level",
                "Preparing a solution" to "dissolve solute in a volumetric flask and make up to the mark"
            ),
            workedExamples = listOf(
                we(
                    "Separating sand and salt",
                    "Describe how to obtain pure dry salt from a mixture of sand and salt.",
                    listOf(
                        "Add water and stir so the salt dissolves but the sand does not.",
                        "Filter the mixture; the sand stays on the paper as the residue and salt solution passes through as the filtrate.",
                        "Evaporate the filtrate slowly over a water bath to concentrate it.",
                        "Leave it to crystallise and dry the crystals between filter papers to get pure salt."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the meniscus should be read from the top — always read the bottom curve at eye level.",
                "Believing evaporation to dryness is best for all salts; some decompose on strong heating.",
                "Ignoring parallax error when reading scales and thermometers."
            ),
            examTips = listOf(
                "Name the exact apparatus for each task, such as burette for volumes and volumetric flask for standard solutions.",
                "Record results as a clear table with headers, units and consistent decimal places."
            ),
            practice = listOf(
                pq("The clear liquid that passes through a filter paper is called the", listOf("residue", "filtrate", "distillate", "solvent"), 1, "The liquid passing through the filter is the filtrate."),
                pq("To read a burette accurately you should", listOf("look from above", "read the top of the meniscus", "read the bottom of the meniscus at eye level", "shake the burette first"), 2, "The bottom of the meniscus is read at eye level to avoid parallax."),
                pq("A standard solution is best prepared using a", listOf("beaker", "test tube", "volumetric flask", "conical flask"), 2, "A volumetric flask gives an accurately known volume."),
                pq("Separating a liquid from a dissolved solid is usually done by", listOf("filtration", "evaporation and crystallisation", "decantation", "using a magnet"), 1, "Evaporation followed by crystallisation recovers the dissolved solid.")
            ),
            introduction = "Practical chemistry is about handling apparatus safely and measuring carefully so that results can be trusted. Good technique and honest recording are as important as the theory behind an experiment.",
            detailedExplanation = "Practical work begins with choosing the right apparatus: a burette for accurate titration volumes, a volumetric flask for standard solutions, a crucible for strong heating of solids, and a thermometer positioned correctly for temperature readings. Accuracy depends on careful technique, such as reading the bottom of the meniscus at eye level to avoid parallax error and using a balance that has been zeroed. Mixtures can be separated in many ways: filtration removes an insoluble solid, decantation pours off a liquid from a settled solid, evaporation and crystallisation recover a dissolved solid, and distillation separates liquids with different boiling points. Safety must never be forgotten: wear goggles, tie back hair, point test tubes away from people, and know where the fire blanket and eyewash are. Results should be recorded at once in a neat table with headings and units, and repeated readings help you spot errors. Reliable conclusions follow only from careful measurement and honest reporting."
        ),

        "SS3|Second Term|Qualitative Analysis" to LessonTemplate(
            subtopics = listOf(
                "Purpose of qualitative analysis",
                "Tests for cations using sodium hydroxide and ammonia",
                "Tests for anions in solution",
                "The flame test and its uses",
                "Confirmatory tests and deduction of unknowns"
            ),
            objectives = listOf(
                "State the purpose of qualitative analysis",
                "Describe tests that identify common cations such as Cu²⁺, Fe²⁺, Fe³⁺ and Zn²⁺",
                "Identify common anions such as carbonate, sulphate and chloride",
                "Use results of tests to deduce the ions present in an unknown"
            ),
            definitions = listOf(
                "Qualitative analysis" to "The branch of analysis that identifies what substances are present, without measuring how much.",
                "Precipitate" to "An insoluble solid formed when two solutions are mixed.",
                "Flame test" to "A test in which a clean wire is dipped in a sample and held in a flame to give a characteristic colour.",
                "Confirmatory test" to "A test that proves positively which ion is present after an initial observation."
            ),
            formulas = listOf(
                "Copper(II) with NaOH" to "Cu²⁺ + 2OH⁻ → Cu(OH)₂ (blue precipitate)",
                "Iron(II) with NaOH" to "Fe²⁺ + 2OH⁻ → Fe(OH)₂ (dirty green precipitate)",
                "Sulphate test" to "Ba²⁺ + SO₄²⁻ → BaSO₄ (white precipitate, insoluble in acid)"
            ),
            workedExamples = listOf(
                we(
                    "Identifying iron(II) ions",
                    "A solution gives a dirty green precipitate with sodium hydroxide that turns brown on standing. Identify the cation and justify your answer.",
                    listOf(
                        "Note the colour of the precipitate: dirty green, not the rust-brown of iron(III).",
                        "A dirty green precipitate with NaOH is characteristic of iron(II) hydroxide.",
                        "The change to brown on standing is the oxidation of Fe(OH)₂ to Fe(OH)₃ in air.",
                        "Therefore the cation present is iron(II), Fe²⁺."
                    )
                )
            ),
            misconceptions = listOf(
                "Confusing iron(II) and iron(III) precipitates — one is dirty green and the other rust-brown.",
                "Thinking a precipitate is always soluble; many are insoluble and confirm the ion.",
                "Believing the flame test identifies anions, when it actually identifies certain metal cations."
            ),
            examTips = listOf(
                "Learn the colour of each hydroxide precipitate with NaOH and whether it dissolves in excess.",
                "For anions, state the reagent, the observation and the confirmatory test in full."
            ),
            practice = listOf(
                pq("A blue precipitate with sodium hydroxide indicates the presence of", listOf("Fe²⁺", "Cu²⁺", "Zn²⁺", "Ca²⁺"), 1, "Copper(II) hydroxide is a blue precipitate."),
                pq("Adding barium chloride to a solution gives a white precipitate insoluble in dilute acid, showing", listOf("chloride", "sulphate", "carbonate", "nitrate"), 1, "Barium sulphate is a white precipitate insoluble in acid, confirming sulphate."),
                pq("A dirty green precipitate with sodium hydroxide that turns brown in air shows", listOf("iron(III)", "iron(II)", "copper(II)", "aluminium"), 1, "Dirty green turning brown is characteristic of iron(II) ions."),
                pq("The white precipitate formed when silver nitrate is added to a solution shows the presence of", listOf("sulphate", "chloride", "carbonate", "hydroxide"), 1, "Silver chloride is a white precipitate that confirms chloride ions.")
            ),
            introduction = "Qualitative analysis is the detective work of chemistry: using simple tests to work out which ions are present in a sample. Knowing the colour of each precipitate and the reaction of each anion turns an unknown into a solved puzzle.",
            detailedExplanation = "Qualitative analysis aims to identify the ions present in a substance rather than measure their amounts. For cations, adding sodium hydroxide solution gives characteristic precipitates: copper(II) gives a pale blue one, iron(II) a dirty green one that turns brown in air, iron(III) a rust-brown one, and zinc a white one that dissolves in excess alkali. Ammonia solution gives similar precipitates and also helps distinguish ions such as copper, which dissolves in excess ammonia to a deep blue solution. Anions are identified by specific tests: dilute acid makes a carbonate fizz and turn limewater milky, barium chloride gives a white precipitate with a sulphate that is insoluble in acid, and acidified silver nitrate gives a white precipitate with a chloride. The flame test uses the characteristic colour given by some metal ions, such as a brick-red flame for calcium. By combining these tests and their confirmatory steps, you can deduce the cations and anions in an unknown and hence identify the compound."
        ),

        "SS3|Second Term|Volumetric Analysis" to LessonTemplate(
            subtopics = listOf(
                "The principle of titration",
                "Acid–base titrations and indicators",
                "Using the pipette and burette",
                "Calculating concentration from titration data",
                "Sources of error and choosing indicators"
            ),
            objectives = listOf(
                "Explain the purpose and steps of a titration",
                "Select a suitable indicator for an acid–base titration",
                "Use titration results to calculate unknown concentrations",
                "Identify and reduce common sources of error in titration"
            ),
            definitions = listOf(
                "Titration" to "A procedure for finding the concentration of a solution by adding a standard solution until the reaction is just complete.",
                "Standard solution" to "A solution of accurately known concentration used in a titration.",
                "End point" to "The point at which the indicator changes colour, ideally at the equivalence point.",
                "Indicator" to "A substance that changes colour to show when the reaction is complete."
            ),
            formulas = listOf(
                "Titration relation" to "c₁V₁ ÷ n₁ = c₂V₂ ÷ n₂",
                "Moles from titration" to "n = c × V (V in dm³)",
                "Acid–base example" to "HCl + NaOH → NaCl + H₂O"
            ),
            workedExamples = listOf(
                we(
                    "Finding the concentration of an acid",
                    "25.0 cm³ of 0.10 mol dm⁻³ NaOH is neutralised by 20.0 cm³ of HCl. Find the concentration of the acid.",
                    listOf(
                        "Calculate moles of NaOH: n = 0.10 × 25.0/1000 = 2.5 × 10⁻³ mol.",
                        "The equation HCl + NaOH has a 1:1 ratio, so moles of HCl are also 2.5 × 10⁻³ mol.",
                        "Convert the acid volume to dm³: 20.0 cm³ = 0.0200 dm³.",
                        "Concentration of HCl = 2.5 × 10⁻³ ÷ 0.0200 = 0.125 mol dm⁻³."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the end point and equivalence point are always identical — the indicator must be chosen to make them close.",
                "Forgetting to convert cm³ to dm³ before using the concentration formula.",
                "Believing the rough titration can be used in the average; only accurate readings are averaged."
            ),
            examTips = listOf(
                "Always convert volumes to dm³ and use the mole ratio from the balanced equation.",
                "Rinse the pipette with the solution to be measured and the burette with the solution it will hold."
            ),
            practice = listOf(
                pq("In a titration, the solution of accurately known concentration is called the", listOf("analyte", "standard solution", "indicator", "filtrate"), 1, "The standard solution has an accurately known concentration."),
                pq("Phenolphthalein changes colour at the end point from", listOf("yellow to blue", "colourless to pink", "red to green", "blue to black"), 1, "Phenolphthalein is colourless in acid and pink in alkali."),
                pq("30.0 cm³ of 0.10 mol dm⁻³ NaOH is neutralised by 30.0 cm³ of HCl. The concentration of HCl is", listOf("0.05", "0.10", "0.20", "0.30"), 1, "Equal volumes and a 1:1 ratio give the same concentration, 0.10 mol dm⁻³."),
                pq("A source of error in titration is", listOf("using the same indicator", "reading the burette at eye level", "an air bubble in the burette tip", "rinsing the burette with its solution"), 2, "An air bubble in the burette tip leads to an incorrect volume.")
            ),
            introduction = "Volumetric analysis uses accurate measurement of volumes to find the concentration of a solution. The titration, in which one solution is added to another until the reaction is just complete, is its most important technique.",
            detailedExplanation = "Volumetric analysis determines the concentration of a solution by measuring volumes accurately. In a titration a measured volume of one solution, taken with a pipette, is placed in a conical flask and a solution of known concentration is added from a burette until the reaction is complete. An indicator such as phenolphthalein or methyl orange changes colour at the end point, which should coincide as closely as possible with the equivalence point where the reactants have reacted exactly in their mole ratio. A rough titration is done first to find the approximate volume, then accurate titrations are repeated until concordant results are obtained and averaged. The results are used with the relation c₁V₁ ÷ n₁ = c₂V₂ ÷ n₂ or by converting everything to moles. Accuracy depends on careful technique: rinsing the pipette with the solution to be measured and the burette with the solution it will hold, removing air bubbles, reading the meniscus at eye level, and choosing an indicator suited to the strength of the acid and base involved."
        ),

        "SS3|Second Term|Revision and Examination" to LessonTemplate(
            subtopics = listOf(
                "Planning a revision timetable",
                "Key definitions and formulas to memorise",
                "Command words in examination questions",
                "Structuring written answers",
                "Common examination mistakes and how to avoid them"
            ),
            objectives = listOf(
                "Organise revision to cover all the main chemistry topics",
                "Recall essential definitions, formulas and equations accurately",
                "Interpret examination command words such as state, explain and describe",
                "Apply strategies that improve marks in theory and calculation questions"
            ),
            definitions = listOf(
                "Command word" to "The instruction in a question, such as state, describe, explain or calculate, that tells you how to answer.",
                "Revision" to "The systematic review of work already covered to strengthen understanding and recall.",
                "Mark scheme" to "The official guide showing how marks are awarded for each part of a question.",
                "Active recall" to "Testing yourself from memory rather than only rereading notes."
            ),
            formulas = listOf(
                "Moles" to "n = m ÷ M",
                "Concentration" to "c = n ÷ V",
                "Percentage yield" to "(actual ÷ theoretical) × 100"
            ),
            workedExamples = listOf(
                we(
                    "Answering a command-word question",
                    "A question asks you to 'explain' why a solution of a weak acid has a higher pH than the same concentration of a strong acid. Plan your answer.",
                    listOf(
                        "Recognise that 'explain' needs a reason, not just a statement.",
                        "State the key idea: a weak acid ionises only partly in water.",
                        "Link this to hydrogen ion concentration: fewer H⁺ ions are released.",
                        "Conclude that a lower concentration of H⁺ gives a higher pH."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking rereading notes is enough; self-testing gives much better recall.",
                "Ignoring command words and writing everything you know instead of answering precisely.",
                "Assuming calculations have no method marks; always show each step clearly."
            ),
            examTips = listOf(
                "Underline the command word and the number of marks to decide how much to write.",
                "In calculations, show your working and quote units so you still gain method marks if the final answer slips."
            ),
            practice = listOf(
                pq("The command word 'state' usually requires", listOf("a long explanation", "a brief factual answer", "a calculation", "a diagram"), 1, "State requires a short, factual answer without explanation."),
                pq("The best way to strengthen recall during revision is", listOf("rereading notes", "highlighting text", "self-testing from memory", "copying notes"), 2, "Active recall through self-testing strengthens memory most effectively."),
                pq("For a calculation question, always", listOf("write only the answer", "show your working and units", "skip the equation", "round off early"), 1, "Showing working and units earns method marks."),
                pq("The number of marks for a question tells you", listOf("the time of day", "how much to write", "the colour of ink", "nothing useful"), 1, "Marks indicate the depth of answer expected.")
            ),
            introduction = "The final term is about bringing everything together and performing well under examination conditions. Smart revision and careful reading of questions can raise your mark as much as more knowledge.",
            detailedExplanation = "Revision for chemistry examinations works best when it is active and organised. Build a timetable that covers every major topic, and rather than just rereading notes, test yourself from memory on definitions, formulas and equations, since active recall strengthens long-term remembering. Learn the essential formulas such as n = m ÷ M, c = n ÷ V and the percentage yield expression, and make sure you can recall the general formulas of the main homologous series. In the examination, the command word tells you what is required: state needs a brief fact, describe needs details of what happens, explain needs reasons, and calculate needs working with units. Structure written answers so the key point comes first, then the supporting detail. Show every step in calculations to earn method marks, quote units, and avoid rounding too early. Finally, check common mistakes such as misreading the question, missing the mole ratio, or leaving blanks, since attempting every part usually gains partial marks."
        ),

        "SS3|Second Term|Half-equations and Redox Cells" to LessonTemplate(
            subtopics = listOf(
                "Oxidation and reduction in terms of electrons",
                "Writing half-equations",
                "Combining half-equations to give full equations",
                "The electrochemical (redox) cell",
                "Standard electrode potentials"
            ),
            objectives = listOf(
                "Define oxidation and reduction in terms of loss and gain of electrons",
                "Write balanced half-equations for common electrode reactions",
                "Combine two half-equations to obtain a full ionic equation",
                "Describe the working of a simple redox cell and the meaning of electrode potential"
            ),
            definitions = listOf(
                "Oxidation" to "The loss of electrons by a species, which increases its oxidation number.",
                "Reduction" to "The gain of electrons by a species, which decreases its oxidation number.",
                "Half-equation" to "An equation that shows either the loss or the gain of electrons by one species.",
                "Standard electrode potential" to "The potential of a half-cell measured against the standard hydrogen electrode under standard conditions."
            ),
            formulas = listOf(
                "Reduction half-equation (Cu)" to "Cu²⁺ + 2e⁻ → Cu",
                "Oxidation half-equation (Zn)" to "Zn → Zn²⁺ + 2e⁻",
                "Overall cell reaction" to "Zn + Cu²⁺ → Zn²⁺ + Cu"
            ),
            workedExamples = listOf(
                we(
                    "Combining two half-equations",
                    "Combine the half-equations Zn → Zn²⁺ + 2e⁻ and Cu²⁺ + 2e⁻ → Cu into a full redox equation.",
                    listOf(
                        "Confirm the electrons lost equal the electrons gained: 2e⁻ on each side.",
                        "The zinc half-equation is the oxidation; the copper half-equation is the reduction.",
                        "Add the two equations and cancel the electrons that appear on both sides.",
                        "The full equation is Zn + Cu²⁺ → Zn²⁺ + Cu."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking oxidation always involves oxygen; loss of electrons counts as oxidation too.",
                "Confusing which species is oxidised and which is reduced in a cell.",
                "Forgetting that electrons must balance before combining half-equations."
            ),
            examTips = listOf(
                "Use OIL RIG: Oxidation Is Loss, Reduction Is Gain of electrons.",
                "Balance the number of electrons in each half-equation before adding them together."
            ),
            practice = listOf(
                pq("Oxidation is best defined as", listOf("gain of electrons", "loss of electrons", "gain of protons", "loss of neutrons"), 1, "Oxidation is the loss of electrons."),
                pq("In the reaction Zn + Cu²⁺ → Zn²⁺ + Cu, the substance reduced is", listOf("Zn", "Cu²⁺", "Zn²⁺", "Cu"), 1, "Cu²⁺ gains electrons to form Cu, so it is reduced."),
                pq("The half-equation Cu²⁺ + 2e⁻ → Cu represents", listOf("oxidation", "reduction", "neutralisation", "precipitation"), 1, "Gain of electrons is reduction."),
                pq("In a redox cell, electrons flow from the", listOf("cathode to anode", "anode to cathode", "solution to the electrode", "electrode to the solution"), 1, "Electrons flow through the external circuit from anode to cathode.")
            ),
            introduction = "Redox reactions are at the heart of batteries and corrosion, and they are best understood through half-equations that track electrons. Learning to write and combine these equations lets you describe exactly what is oxidised and what is reduced.",
            detailedExplanation = "A redox reaction involves two changes that happen together: oxidation, which is the loss of electrons, and reduction, which is the gain of electrons, remembered as OIL RIG. Each change can be written as a half-equation; for example, zinc loses two electrons to form zinc ions, Zn → Zn²⁺ + 2e⁻, while copper ions gain two electrons to form copper, Cu²⁺ + 2e⁻ → Cu. To obtain the full ionic equation, the number of electrons lost must equal the number gained, so the half-equations are balanced in electrons and then added, with the electrons cancelling. In an electrochemical cell the two half-reactions occur in separate compartments joined by a wire and a salt bridge; the oxidation happens at the anode and the reduction at the cathode, and electrons flow from anode to cathode through the external circuit. The driving force is the difference in standard electrode potentials of the two half-cells, and the cell with the more positive potential gains electrons. This framework explains how batteries deliver current and why some metals corrode more readily than others."
        ),

        "SS3|Second Term|Radioactive Decay and Half-life" to LessonTemplate(
            subtopics = listOf(
                "Spontaneous and random decay",
                "The meaning of half-life",
                "Calculating the half-life of a source",
                "Decay curves and their interpretation",
                "Uses of half-life in dating and medicine"
            ),
            objectives = listOf(
                "Explain that radioactive decay is spontaneous and random",
                "Define half-life and describe how it is measured",
                "Calculate the mass or activity remaining after a number of half-lives",
                "Interpret decay curves and state applications of half-life"
            ),
            definitions = listOf(
                "Half-life" to "The time taken for half the nuclei in a radioactive sample to decay, or for its activity to fall to half its initial value.",
                "Activity" to "The rate of decay of a radioactive source, measured in counts per second or becquerels.",
                "Decay curve" to "A graph of activity or mass against time that falls exponentially.",
                "Carbon dating" to "Estimating the age of once-living material from the amount of carbon-14 remaining."
            ),
            formulas = listOf(
                "Remaining mass" to "N = N₀ × (1/2)ⁿ, where n = number of half-lives",
                "Number of half-lives" to "n = total time ÷ half-life",
                "Activity" to "A = A₀ × (1/2)ⁿ"
            ),
            workedExamples = listOf(
                we(
                    "Calculating remaining mass",
                    "A radioactive sample of 80 g has a half-life of 5 years. How much remains after 20 years?",
                    listOf(
                        "Find the number of half-lives: 20 ÷ 5 = 4 half-lives.",
                        "Each half-life halves the mass, so multiply by 1/2 four times.",
                        "80 → 40 → 20 → 10 → 5 g.",
                        "After 20 years, 5 g of the sample remains."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking all the sample disappears after one half-life; only half decays.",
                "Believing half-life depends on the amount of substance, when it is a constant for a given isotope.",
                "Assuming decay is regular like a clock; it is random and statistical."
            ),
            examTips = listOf(
                "Use the number of whole half-lives first, then apply (1/2)ⁿ to the starting mass or activity.",
                "Remember half-life is unaffected by temperature, pressure or the mass of the sample."
            ),
            practice = listOf(
                pq("Half-life is the time for", listOf("all the nuclei to decay", "half the nuclei to decay", "a quarter of the nuclei to decay", "the sample to melt"), 1, "Half-life is the time for half the nuclei to decay."),
                pq("A sample has a half-life of 10 days. After 30 days, the fraction remaining is", listOf("1/2", "1/4", "1/8", "1/16"), 2, "30 days is three half-lives, so 1/2 cubed = 1/8 remains."),
                pq("Radioactive decay is described as random because", listOf("it happens at fixed times", "we cannot predict which nucleus decays next", "it stops and starts", "it depends on temperature"), 1, "Decay is random; the exact moment a nucleus decays cannot be predicted."),
                pq("Carbon-14 dating is used to estimate the age of", listOf("rocks only", "once-living materials", "metals", "pure water"), 1, "Carbon-14 dating estimates the age of once-living material.")
            ),
            introduction = "Radioactive decay is spontaneous and random, yet across a large sample it follows a very reliable pattern measured by the half-life. This idea lets scientists date ancient remains and manage radioactive sources safely.",
            detailedExplanation = "Radioactive decay is spontaneous because it happens without any external trigger, and random because it is impossible to predict which particular nucleus will decay next or exactly when. Although single decays are unpredictable, in a large sample the activity falls in a regular way described by the half-life, the time taken for half the nuclei to decay or for the activity to halve. The number of half-lives is the total time divided by the half-life, and the fraction remaining is (1/2) raised to that power, so a mass of 80 g becomes 40, 20, 10 then 5 g after four half-lives. A graph of activity against time is an exponential decay curve that flattens out but never quite reaches zero. Half-life is a fixed property of each isotope and is not changed by temperature, pressure or the amount of the sample. It is put to practical use in carbon dating of once-living material, in medical tracers and treatments, and in estimating the age of rocks."
        ),

        "SS3|Second Term|Organic Qualitative Tests" to LessonTemplate(
            subtopics = listOf(
                "Tests for saturation and unsaturation",
                "The flame test for organic compounds",
                "Tests for alcohols and carbonyl compounds",
                "Tests for carboxylic acids",
                "Distinguishing one functional group from another"
            ),
            objectives = listOf(
                "Describe tests that distinguish saturated from unsaturated compounds",
                "Use the flame characteristics to recognise organic compounds",
                "Identify alcohols, aldehydes, ketones and acids using simple tests",
                "Select the correct sequence of tests to identify an unknown organic liquid"
            ),
            definitions = listOf(
                "Bromine water test" to "A test in which unsaturated compounds decolourise orange bromine water while saturated ones do not.",
                "Tollens' reagent" to "An ammoniacal silver nitrate solution used to test for aldehydes, giving a silver mirror.",
                "Fehling's solution" to "An alkaline copper(II) solution that turns from blue to brick-red with an aldehyde on warming.",
                "Litmus test" to "A test in which a carboxylic acid turns blue litmus paper red."
            ),
            formulas = listOf(
                "Unsaturation test" to "alkene + bromine water (orange) → colourless",
                "Aldehyde with Tollens'" to "aldehyde + Ag⁺ → silver mirror",
                "Acid test" to "alkanoic acid + Na₂CO₃ → salt + water + CO₂"
            ),
            workedExamples = listOf(
                we(
                    "Telling an alkene from an alkane",
                    "Describe a single test that distinguishes ethene from ethane.",
                    listOf(
                        "Use bromine water, which is orange-brown.",
                        "Shake the gas with the bromine water in a test tube.",
                        "Ethene, being unsaturated, decolourises the bromine water.",
                        "Ethane, being saturated, leaves the orange colour unchanged, so the two are distinguished."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking bromine water is decolourised by all hydrocarbons; only unsaturated ones react.",
                "Confusing Tollens' and Fehling's tests, though both detect aldehydes.",
                "Believing ketones also give a silver mirror; only aldehydes reduce Tollens' reagent."
            ),
            examTips = listOf(
                "State the reagent, the initial and final colours, and the functional group responsible.",
                "Remember the classic sequence: test for unsaturation, then for the carbonyl and acid groups."
            ),
            practice = listOf(
                pq("Decolourisation of bromine water indicates that a compound is", listOf("saturated", "unsaturated", "acidic", "an alcohol"), 1, "Unsaturated compounds decolourise bromine water."),
                pq("A compound that gives a silver mirror with Tollens' reagent is an", listOf("ketone", "aldehyde", "alkane", "alkanoic acid"), 1, "Aldehydes reduce Tollens' reagent to give a silver mirror."),
                pq("Which reagent would confirm a carboxylic acid by releasing carbon dioxide?", listOf("bromine water", "sodium carbonate", "Tollens' reagent", "Fehling's solution"), 1, "An acid with sodium carbonate releases carbon dioxide, turning limewater milky."),
                pq("Fehling's solution turns from blue to brick-red when warmed with", listOf("an alkane", "an aldehyde", "a ketone", "an alkene"), 1, "Aldehydes reduce Fehling's solution to a brick-red precipitate.")
            ),
            introduction = "Organic qualitative tests use colour changes and characteristic reactions to identify functional groups. With a few reliable tests you can tell an alkane from an alkene, an alcohol from an acid, and an aldehyde from a ketone.",
            detailedExplanation = "Organic qualitative analysis uses simple reagents to reveal which functional groups are present. Shaking a substance with orange bromine water distinguishes unsaturated compounds, which decolourise it, from saturated ones, which do not. Organic compounds generally burn in air with a smoky or clean flame, unlike inorganic solids, and a sodium fusion or careful flame test can reveal halogens. Alcohols react with sodium to give hydrogen and can be oxidised, while carboxylic acids turn blue litmus red and liberate carbon dioxide from sodium carbonate with brisk effervescence. To detect the carbonyl group, Tollens' reagent gives a silver mirror with an aldehyde but not with a ketone, and Fehling's solution turns from blue to a brick-red precipitate with an aldehyde on warming. Ketones, which are not easily oxidised in this way, give no such change, so these tests separate the two carbonyl types. By applying tests in a sensible order and recording each observation, an unknown organic liquid can usually be identified with confidence."
        ),

        "SS3|Second Term|Percentage Yield and Atom Economy" to LessonTemplate(
            subtopics = listOf(
                "Theoretical and actual yield",
                "Calculating percentage yield",
                "The meaning of atom economy",
                "Calculating atom economy from an equation",
                "Relating yield and atom economy to green chemistry"
            ),
            objectives = listOf(
                "Distinguish between theoretical yield and actual yield",
                "Calculate the percentage yield of a reaction",
                "Define atom economy and calculate it from a balanced equation",
                "Explain why high yield and high atom economy are desirable in industry"
            ),
            definitions = listOf(
                "Theoretical yield" to "The maximum mass of product predicted by the balanced equation if the reaction went to completion.",
                "Actual yield" to "The mass of product actually obtained in an experiment or industrial process.",
                "Percentage yield" to "The actual yield expressed as a percentage of the theoretical yield.",
                "Atom economy" to "A measure of how much of the total mass of reactants ends up in the desired product."
            ),
            formulas = listOf(
                "Percentage yield" to "(actual yield ÷ theoretical yield) × 100",
                "Atom economy" to "(mass of desired product ÷ total mass of reactants) × 100",
                "Molar mass route" to "atom economy = (M of product ÷ Σ M of reactants) × 100"
            ),
            workedExamples = listOf(
                we(
                    "Calculating percentage yield",
                    "A reaction should produce 50 g of product but only 40 g is obtained. Calculate the percentage yield.",
                    listOf(
                        "Write the formula: percentage yield = (actual ÷ theoretical) × 100.",
                        "Substitute the values: percentage yield = (40 ÷ 50) × 100.",
                        "Carry out the division to get 0.80.",
                        "The percentage yield is 80%."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking percentage yield can exceed 100%; a value above 100% means the product is impure or wet.",
                "Confusing percentage yield with atom economy — they measure different things.",
                "Assuming a high yield always means a green process even if much waste is produced."
            ),
            examTips = listOf(
                "For atom economy, divide the molar mass of the desired product by the total molar mass of all reactants.",
                "Remember percentage yield compares actual and theoretical masses, while atom economy depends only on the equation."
            ),
            practice = listOf(
                pq("The theoretical yield is the", listOf("actual mass obtained", "maximum mass predicted by the equation", "mass of reactants used", "mass of catalyst"), 1, "The theoretical yield is the maximum mass predicted by the balanced equation."),
                pq("If the theoretical yield is 20 g and the actual yield is 15 g, the percentage yield is", listOf("60%", "75%", "80%", "133%"), 1, "Percentage yield = (15 ÷ 20) × 100 = 75%."),
                pq("Atom economy measures", listOf("the speed of a reaction", "how much reactant mass ends up in the desired product", "the energy released", "the colour change"), 1, "Atom economy compares the mass of the desired product with the total reactant mass."),
                pq("A process with high atom economy produces", listOf("more waste", "less waste", "no product", "more catalyst"), 1, "High atom economy means more of the reactant atoms end up in the useful product, so less waste.")
            ),
            introduction = "Chemists judge a reaction not only by how much product it makes but also by how efficiently it uses its atoms. Percentage yield and atom economy are the two measures that capture this efficiency.",
            detailedExplanation = "The theoretical yield of a reaction is the maximum mass of product predicted by the balanced equation, assuming every reactant is converted, while the actual yield is what is really obtained. Percentage yield expresses the actual mass as a percentage of the theoretical mass, and it is almost always below 100% because of incomplete reactions, side reactions, loss during transfer or impurities. Atom economy looks at the reaction from a different angle: it measures how much of the total mass of the reactants ends up in the desired product, using the formula (mass of desired product ÷ total mass of reactants) × 100. A reaction with high atom economy produces little waste even if its percentage yield is high, which makes it attractive for green chemistry and industrial economics. Comparing the two ideas shows that the best processes combine a high yield with a high atom economy, so that almost all of the starting materials become the useful product, saving raw materials and reducing waste that must be treated or disposed of."
        )
    )
}
