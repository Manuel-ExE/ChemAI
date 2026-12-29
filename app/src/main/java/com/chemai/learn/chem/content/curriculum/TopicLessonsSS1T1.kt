package com.chemai.learn.chem.content.curriculum

/**
 * Topic-specific lessons for SS1, First Term. Keys are the stable strings
 * "<LEVEL>|<Term>|<Title>" used by [TopicLessons]. Every entry carries its own
 * subtopics, objectives, definitions, formulas, worked examples, misconceptions,
 * exam tips, practice items and original introduction / explanation.
 */
internal object TopicLessonsSS1T1 {

    val all: Map<String, LessonTemplate> = mapOf(

        "SS1|First Term|Introduction to Chemistry" to LessonTemplate(
            subtopics = listOf("What chemistry is", "Branches of chemistry", "Chemistry and everyday life", "The scientific method", "Careers in chemistry"),
            objectives = listOf(
                "Define chemistry and matter",
                "Name the main branches of chemistry",
                "Relate chemistry to everyday life",
                "Outline the steps of the scientific method",
                "Give examples of careers that use chemistry"
            ),
            definitions = listOf(
                "Chemistry" to "The branch of science that studies the composition, structure, properties and changes of matter.",
                "Matter" to "Anything that has mass and occupies space.",
                "Scientific method" to "A systematic approach of observation, hypothesis, experiment and conclusion used to gain knowledge.",
                "Hypothesis" to "A testable explanation proposed to account for an observation."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Using the scientific method",
                    "A pupil observes that iron nails rust faster near the coast than inland. Describe how the scientific method could be used to investigate this.",
                    listOf(
                        "Propose a hypothesis, for example that salt in the air speeds up rusting.",
                        "Plan a fair test using two identical iron nails, one kept in ordinary air and one exposed to salty air, with all other conditions the same.",
                        "Observe and record how long each nail takes to show rust.",
                        "Compare the results and draw a conclusion about the effect of salt.",
                        "Repeat the test to make the conclusion more reliable."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking chemistry only deals with dangerous or artificial substances; it also explains cooking, cleaning and rusting.",
                "Believing a hypothesis is just a guess; it is a testable explanation based on observation."
            ),
            examTips = listOf(
                "Learn the definitions of chemistry and matter word for word.",
                "Use a named everyday example whenever you describe a branch of chemistry."
            ),
            practice = listOf(
                pq("The branch of chemistry that studies carbon-containing compounds is", listOf("Physical chemistry", "Inorganic chemistry", "Organic chemistry", "Analytical chemistry"), 2, "Organic chemistry is the study of carbon compounds."),
                pq("Which of these is NOT a branch of chemistry?", listOf("Physical chemistry", "Organic chemistry", "Geometry", "Analytical chemistry"), 2, "Geometry is a branch of mathematics, not chemistry."),
                pq("A testable explanation put forward to account for an observation is called a", listOf("conclusion", "theory", "law", "hypothesis"), 3, "A hypothesis is a testable suggested explanation.")
            ),
            introduction = "Chemistry is the science that studies matter: what things are made of, how they behave and how they change. It touches every part of daily life, from the food we cook to the medicine we take. Studying it also teaches the careful, evidence-based thinking of science.",
            detailedExplanation = "Everything around you is matter, because it has mass and occupies space. Chemistry looks at the composition of matter, its properties and the changes it undergoes. The subject is usually divided into physical, inorganic, organic and analytical chemistry, each with its own focus. Chemists work by the scientific method: they observe, ask a question, form a hypothesis, test it by experiment and draw a conclusion. A good experiment changes only one factor at a time so that results are fair. Chemistry is closely linked with biology, physics, agriculture and industry, which is why it is called a central science. Learning the basic vocabulary now makes later topics such as bonding and the mole much easier to follow."
        ),

        "SS1|First Term|Chemical Industries" to LessonTemplate(
            subtopics = listOf("Major chemical industries", "Raw materials and products", "The Haber process", "The Contact process", "Siting of industries"),
            objectives = listOf(
                "Identify major chemical industries and their products",
                "List raw materials for a named industrial process",
                "Describe the Haber and Contact processes",
                "Explain factors considered when siting an industry"
            ),
            definitions = listOf(
                "Chemical industry" to "The sector that uses chemical reactions to turn raw materials into useful products on a large scale.",
                "Raw material" to "The starting substance fed into an industrial process.",
                "By-product" to "A secondary substance formed alongside the main product of a process.",
                "Catalyst" to "A substance that increases the rate of a reaction without being used up."
            ),
            formulas = listOf(
                "Haber process" to "N₂ + 3H₂ ⇌ 2NH₃  (catalyst: finely divided iron)",
                "Contact process" to "2SO₂ + O₂ ⇌ 2SO₃  (catalyst: vanadium(V) oxide)",
                "Ammonia oxidation" to "4NH₃ + 5O₂ → 4NO + 6H₂O"
            ),
            workedExamples = listOf(
                we(
                    "Conditions in the Haber process",
                    "Explain the temperature, pressure and catalyst used in the Haber process.",
                    listOf(
                        "The reaction N₂ + 3H₂ ⇌ 2NH₃ is exothermic and reduces the number of gas molecules.",
                        "High pressure of about 200 atmospheres shifts the equilibrium towards ammonia, which has fewer gas molecules.",
                        "A moderately high temperature of about 450 °C is a compromise because a lower temperature gives a better yield but a much slower rate.",
                        "Finely divided iron is used as the catalyst to speed up the reaction.",
                        "Ammonia formed is removed by liquefaction so that the reaction keeps moving to the right."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a higher temperature always gives more product; for an exothermic reaction a lower temperature favours a higher yield.",
                "Believing a catalyst increases the yield of an industrial reaction; it only makes the reaction reach equilibrium faster."
            ),
            examTips = listOf(
                "Quote the catalyst, temperature and pressure whenever you describe a named process.",
                "Explain the choice of conditions using equilibrium ideas, not just memory."
            ),
            practice = listOf(
                pq("The catalyst used in the Haber process is", listOf("vanadium(V) oxide", "iron", "platinum", "nickel"), 1, "Iron catalyses the formation of ammonia."),
                pq("The Contact process is used mainly to manufacture", listOf("ammonia", "nitric acid", "sodium hydroxide", "sulphuric acid"), 3, "The Contact process produces sulphuric acid."),
                pq("The raw materials for the Haber process are", listOf("nitrogen and hydrogen", "sulphur and oxygen", "sodium and chlorine", "carbon and oxygen"), 0, "Nitrogen from air and hydrogen combine to make ammonia.")
            ),
            introduction = "Chemical industries turn cheap raw materials into the products people use every day, such as fertilisers, fuels, soap and plastics. They are built around a few large processes, each chosen for its speed, cost and safety. Understanding these processes links school chemistry to the real economy.",
            detailedExplanation = "A chemical industry takes raw materials and carries out controlled reactions to make useful products on a large scale. The Haber process combines nitrogen from the air with hydrogen to make ammonia for fertilisers. The Contact process burns sulphur to sulphur(IV) oxide and then oxidises it to sulphur(VI) oxide, which is used to make sulphuric acid. Industries also consider the cost of energy, the availability of raw materials, transport links and the effect on the environment when they choose a location. Catalysts are used widely because they allow reactions to run faster at lower temperatures and so save energy. Many processes also produce by-products, which are either sold or recycled to reduce waste. Recycling and treating waste gases are important because industry must protect the environment as well as make a profit."
        ),

        "SS1|First Term|Particulate Nature of Matter" to LessonTemplate(
            subtopics = listOf("Atoms, molecules and ions", "Kinetic theory of matter", "Diffusion", "Brownian motion", "Evidence for particles"),
            objectives = listOf(
                "Describe matter as made up of tiny particles",
                "State the assumptions of the kinetic theory",
                "Explain diffusion using particle movement",
                "Give evidence that matter is particulate"
            ),
            definitions = listOf(
                "Atom" to "The smallest particle of an element that can take part in a chemical reaction.",
                "Molecule" to "The smallest particle of a substance that can exist on its own, made of two or more atoms chemically combined.",
                "Ion" to "An atom or group of atoms that has gained or lost electrons and now carries a charge.",
                "Diffusion" to "The movement of particles from a region of higher concentration to a region of lower concentration."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Explaining diffusion in gases",
                    "Explain why the smell of a gas cooker is noticed across a kitchen shortly after it is turned on.",
                    listOf(
                        "The gas particles are in rapid, random motion.",
                        "They spread out from where the concentration is high towards places where it is low.",
                        "This spreading is diffusion, and the particles travel through the spaces between the air particles.",
                        "Because gas particles move quickly and are far apart, the smell reaches across the room in a short time."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking particles in a solid do not move at all; they vibrate about fixed positions.",
                "Believing particles expand when matter is heated; the particles stay the same size and only move faster and spread further apart."
            ),
            examTips = listOf(
                "Use the phrase 'particles in constant random motion' when explaining kinetic theory.",
                "Compare diffusion rates as gas > liquid > solid and give a reason."
            ),
            practice = listOf(
                pq("The smallest particle of an element that can take part in a chemical reaction is called", listOf("an atom", "a molecule", "an ion", "a compound"), 0, "An atom is the smallest particle that takes part in a chemical change."),
                pq("Which state of matter has particles that are far apart and move rapidly?", listOf("Solid", "Liquid", "Gas", "All are the same"), 2, "Gas particles are far apart with rapid, random motion."),
                pq("The random jiggling of smoke particles in air is evidence for", listOf("chemical change", "Brownian motion", "combustion", "filtration"), 1, "Brownian motion shows that fluid particles are in constant motion.")
            ),
            introduction = "All matter is built from very small particles, and the way these particles are arranged and move explains the behaviour of solids, liquids and gases. The kinetic theory describes this movement. Ideas about particles also explain why a drop of ink spreads through water on its own.",
            detailedExplanation = "Matter is made up of tiny particles called atoms, which may join to form molecules or gain and lose electrons to form ions. The kinetic theory states that these particles are in constant, random motion and that the amount of motion increases with temperature. In a solid the particles are closely packed and vibrate about fixed positions, in a liquid they are close but can slide past one another, and in a gas they are far apart and move rapidly. Diffusion is the spreading of particles from a region of higher concentration to one of lower concentration, and it happens fastest in gases because their particles move quickest. Brownian motion, the random jiggling of tiny smoke or pollen particles in a fluid, gives direct evidence that the fluid particles are moving. Heating a substance increases the average kinetic energy of its particles, so they move faster and spread further apart. These ideas explain melting, evaporation, gas pressure and the mixing of gases without any chemical reaction taking place."
        ),

        "SS1|First Term|Symbols, Formulae and Equations" to LessonTemplate(
            subtopics = listOf("Chemical symbols", "Chemical formulae", "Word and symbol equations", "Balancing equations", "State symbols"),
            objectives = listOf(
                "Write the symbols of common elements",
                "Write formulae for simple compounds",
                "Change a word equation into a symbol equation",
                "Balance simple chemical equations"
            ),
            definitions = listOf(
                "Chemical symbol" to "A short one- or two-letter notation that represents an element, such as Na or Fe.",
                "Chemical formula" to "A notation that shows the elements in a substance and the ratio of their atoms.",
                "Coefficient" to "A number placed before a formula in an equation showing how many units take part.",
                "State symbol" to "A letter in brackets, s, l, g or aq, that shows the physical state of a substance in an equation."
            ),
            formulas = listOf(
                "Word equation" to "reactants → products",
                "Balancing rule" to "the number of each type of atom is equal on both sides"
            ),
            workedExamples = listOf(
                we(
                    "Balancing a simple equation",
                    "Balance the equation: H₂ + O₂ → H₂O.",
                    listOf(
                        "Count the atoms on each side: the left has 2 H and 2 O, the right has 2 H and 1 O.",
                        "Oxygen is unbalanced, so place a coefficient 2 before H₂O to give 2 O atoms.",
                        "Now hydrogen is unbalanced, so place a coefficient 2 before H₂.",
                        "The balanced equation is 2H₂ + O₂ → 2H₂O, with 4 H and 2 O on each side.",
                        "Only the coefficients were changed, never the subscripts."
                    )
                )
            ),
            misconceptions = listOf(
                "Changing a subscript to balance an equation, which alters the substance and is wrong.",
                "Thinking the arrow means 'equals'; it shows that reactants change into products in one direction."
            ),
            examTips = listOf(
                "Balance the equation one element at a time and finish by checking every atom.",
                "Write state symbols when the question asks you to write a full chemical equation."
            ),
            practice = listOf(
                pq("The correct formula of calcium chloride is", listOf("CaCl", "Ca₂Cl", "CaCl₂", "Ca₂Cl₃"), 2, "Ca²⁺ needs two Cl⁻ ions, giving CaCl₂."),
                pq("The number 2 in CO₂ shows that one molecule contains", listOf("two carbon atoms", "two oxygen atoms", "two molecules", "two ions"), 1, "The subscript applies only to the oxygen atom it follows."),
                pq("An equation is balanced when", listOf("it has an arrow", "both sides look the same", "the number of each type of atom is equal on both sides", "the coefficients are all 1"), 2, "Balancing means equal numbers of each kind of atom on both sides.")
            ),
            introduction = "Chemists use symbols, formulae and equations as a short, universal language. A symbol names an element, a formula shows the atoms in a substance, and an equation describes a reaction. Learning to write and balance them is the first step to solving almost every chemistry problem.",
            detailedExplanation = "A chemical symbol is a one- or two-letter shorthand for an element, such as C for carbon or Na for sodium. A chemical formula shows which elements a substance contains and the ratio of their atoms, for example H₂O or CaCO₃. A word equation names the reactants and products, while a symbol equation replaces the names with formulae and uses an arrow to show the direction of the reaction. State symbols can be added in brackets to show whether each substance is solid (s), liquid (l), gas (g) or dissolved in water (aq). Chemical equations must be balanced so that the number of each type of atom is the same on both sides, which reflects the law of conservation of mass. Only the large numbers called coefficients may be changed when balancing; changing a subscript would change the substance itself. Checking the atom count for every element is the surest way to confirm that an equation is balanced."
        ),

        "SS1|First Term|Chemical Combination" to LessonTemplate(
            subtopics = listOf("Laws of chemical combination", "Law of conservation of mass", "Law of definite proportions", "Law of multiple proportions", "Combination and compounds"),
            objectives = listOf(
                "State the law of conservation of mass",
                "Explain the law of definite proportions",
                "Describe the law of multiple proportions",
                "Use these laws to solve simple problems"
            ),
            definitions = listOf(
                "Law of conservation of mass" to "The total mass of the reactants equals the total mass of the products in a chemical reaction.",
                "Law of definite proportions" to "A chemical compound always contains its elements in a fixed ratio by mass, however it is made.",
                "Law of multiple proportions" to "When two elements form more than one compound, the masses of one element combining with a fixed mass of the other are in simple whole-number ratios.",
                "Compound" to "A substance made of two or more elements chemically combined in fixed proportions."
            ),
            formulas = listOf(
                "Conservation of mass" to "mass of reactants = mass of products",
                "Definite proportions (water)" to "mass of H : mass of O = 1 : 8"
            ),
            workedExamples = listOf(
                we(
                    "Applying conservation of mass",
                    "When 12 g of carbon burns completely in oxygen, 44 g of carbon(IV) oxide is formed. What mass of oxygen reacted?",
                    listOf(
                        "Write the conservation of mass: mass of reactants = mass of products.",
                        "The reactants are carbon and oxygen, and the product is carbon(IV) oxide.",
                        "So 12 g + mass of oxygen = 44 g.",
                        "mass of oxygen = 44 g − 12 g = 32 g."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the mass of a product may differ from the reactants because a gas escapes; in a closed system the masses are equal.",
                "Believing different samples of a compound can have different compositions; a compound always has a fixed composition."
            ),
            examTips = listOf(
                "Name the law you are using when you explain a mass relationship.",
                "Show the subtraction or addition clearly when solving a conservation of mass question."
            ),
            practice = listOf(
                pq("The law that states the total mass of reactants equals the total mass of products is the law of", listOf("multiple proportions", "definite proportions", "conservation of mass", "partial pressure"), 2, "That is the law of conservation of mass."),
                pq("A compound was found to contain iron and sulphur in the ratio 7 : 4 by mass. This illustrates the law of", listOf("definite proportions", "conservation of mass", "partial pressure", "multiple proportions"), 0, "A fixed composition by mass is the law of definite proportions."),
                pq("In water the elements hydrogen and oxygen are always combined in the mass ratio", listOf("8 : 1", "2 : 1", "1 : 8", "1 : 16"), 2, "Water always has hydrogen and oxygen in the ratio 1 : 8 by mass.")
            ),
            introduction = "When elements join together they obey certain fixed laws, and these laws form the basis of quantitative chemistry. They explain why a compound always has the same composition and why mass is conserved in a reaction. Understanding them prepares you for calculations with formulae and equations.",
            detailedExplanation = "Chemical combination is governed by a small set of laws that were discovered from careful measurements. The law of conservation of mass states that the total mass of the reactants equals the total mass of the products because atoms are only rearranged, never created or destroyed. The law of definite proportions states that a given compound always contains the same elements in the same ratio by mass, whatever its source. The law of multiple proportions describes the case where two elements form more than one compound, showing that the masses of one element combining with a fixed mass of the other form simple whole-number ratios. These laws are explained by the idea that elements are made of atoms that combine in fixed ratios. They allow chemists to predict the mass of a product from a known mass of reactant. For example, in water the hydrogen and oxygen are always present in the mass ratio 1 to 8 by these laws."
        ),

        "SS1|First Term|States of Matter" to LessonTemplate(
            subtopics = listOf("The three states of matter", "Melting and boiling", "Evaporation and condensation", "Sublimation", "Heating and cooling curves"),
            objectives = listOf(
                "Describe solids, liquids and gases in terms of particles",
                "Explain melting and boiling",
                "Distinguish evaporation from boiling",
                "Interpret a heating curve"
            ),
            definitions = listOf(
                "Melting" to "The change of a substance from solid to liquid at its melting point.",
                "Boiling" to "The change from liquid to gas at a fixed temperature throughout the liquid.",
                "Evaporation" to "The change from liquid to gas that occurs only at the surface, at any temperature.",
                "Sublimation" to "The direct change from solid to gas without passing through the liquid state."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Interpreting a heating curve",
                    "Ice at −10 °C is heated steadily until it becomes steam at 110 °C. Explain the shape of the heating curve.",
                    listOf(
                        "The temperature rises as the ice warms from −10 °C to 0 °C.",
                        "At 0 °C the curve is flat because the ice is melting at a constant temperature.",
                        "The temperature rises again as the water warms from 0 °C to 100 °C.",
                        "At 100 °C the curve is flat again because the water is boiling at a constant temperature.",
                        "The flat portions show heat energy being used to overcome the forces between particles instead of raising the temperature."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the temperature rises while a substance melts; it stays constant until melting is complete.",
                "Confusing evaporation with boiling; evaporation occurs at the surface at any temperature while boiling occurs throughout the liquid at a fixed temperature."
            ),
            examTips = listOf(
                "Label the flat parts of a heating curve as melting or boiling.",
                "Say that heat energy breaks the forces between particles, not the particles themselves."
            ),
            practice = listOf(
                pq("The change from solid directly to gas is called", listOf("condensation", "sublimation", "melting", "freezing"), 1, "Sublimation is the direct change from solid to gas."),
                pq("During melting the temperature of a pure substance", listOf("rises steadily", "falls steadily", "remains constant", "becomes zero"), 2, "The temperature stays constant while the substance melts."),
                pq("Which state of matter can be compressed easily?", listOf("Gas", "Liquid", "Solid", "None of them"), 0, "Gas particles are far apart, leaving space for compression.")
            ),
            introduction = "Substances can exist as solids, liquids or gases, and the difference lies in how their particles are arranged and how much they move. Changing state is a physical change because no new substance is formed. Studying these changes explains melting, boiling and why wet clothes dry.",
            detailedExplanation = "In a solid the particles are closely packed in a regular pattern and vibrate about fixed positions, which gives a solid a fixed shape and volume. In a liquid the particles are still close together but can slide past one another, so a liquid has a fixed volume but takes the shape of its container. In a gas the particles are widely spaced and move rapidly and randomly, so a gas fills any container and can be compressed. Melting is the change from solid to liquid at the melting point, and boiling is the change from liquid to gas at a fixed temperature throughout the liquid. Evaporation is a slower change from liquid to gas that happens only at the surface and at any temperature. Sublimation is the direct change from solid to gas without passing through the liquid state, as in dry ice. A heating curve shows temperature rising steadily while a substance warms, then staying flat while it changes state because the heat energy is used to overcome the forces between particles rather than to raise the temperature."
        ),

        "SS1|First Term|Atomic Structure" to LessonTemplate(
            subtopics = listOf("Subatomic particles", "Atomic number and mass number", "Isotopes", "Electron configuration", "The nucleus"),
            objectives = listOf(
                "Describe the particles found in an atom",
                "Use atomic number and mass number to find the number of particles",
                "Define isotopes and give an example",
                "Write the electron configuration of the first twenty elements"
            ),
            definitions = listOf(
                "Proton" to "A positively charged particle in the nucleus, whose number is the atomic number.",
                "Neutron" to "A neutral particle in the nucleus with about the same mass as a proton.",
                "Electron" to "A negatively charged particle that moves in shells or energy levels around the nucleus.",
                "Isotopes" to "Atoms of the same element with the same number of protons but different numbers of neutrons."
            ),
            formulas = listOf(
                "Mass number" to "A = number of protons + number of neutrons",
                "Neutrons" to "neutrons = mass number − atomic number",
                "Neutral atom" to "number of electrons = number of protons"
            ),
            workedExamples = listOf(
                we(
                    "Finding the particles in an atom",
                    "An atom of sodium-23 has atomic number 11. Find its number of protons, neutrons and electrons and write its electron configuration.",
                    listOf(
                        "The atomic number is 11, so there are 11 protons.",
                        "In a neutral atom the number of electrons equals the number of protons, so there are 11 electrons.",
                        "Number of neutrons = mass number − atomic number = 23 − 11 = 12.",
                        "Fill the shells 2, 8, 1, so the electron configuration is 2, 8, 1."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking electrons travel in fixed circular paths like planets; they occupy regions called shells or energy levels.",
                "Believing isotopes of an element have different chemical properties; their chemistry is essentially the same."
            ),
            examTips = listOf(
                "Remember that in a neutral atom the number of electrons equals the number of protons.",
                "Write the electron configuration shell by shell, filling 2 then 8 then 8 for the first twenty elements."
            ),
            practice = listOf(
                pq("The particle in the nucleus that carries no charge is the", listOf("electron", "proton", "neutron", "ion"), 2, "Neutrons are neutral particles."),
                pq("An atom has mass number 40 and atomic number 20. The number of neutrons is", listOf("60", "20", "40", "10"), 1, "Neutrons = 40 − 20 = 20."),
                pq("Isotopes of an element have the same number of", listOf("neutrons", "nucleons", "protons and neutrons", "protons but different neutrons"), 3, "Isotopes have the same protons but different neutrons.")
            ),
            introduction = "The atom is the building block of matter, and it is itself made of even smaller particles. Knowing how protons, neutrons and electrons are arranged explains atomic number, isotopes and the periodic table. This topic provides the foundation for all later work on bonding and reactions.",
            detailedExplanation = "An atom consists of a small, dense, positively charged nucleus surrounded by negatively charged electrons. The nucleus contains protons, which are positively charged, and neutrons, which are neutral; together these make up almost all the mass of the atom. The atomic number is the number of protons and it decides the identity of the element. The mass number is the total number of protons and neutrons in the nucleus. In a neutral atom the number of electrons equals the number of protons, so the charges balance. Electrons occupy shells or energy levels around the nucleus, and they are filled in a fixed order, two in the first shell, then eight, then eight for the first twenty elements. Isotopes are atoms of the same element with the same number of protons but different numbers of neutrons, which is why they have the same chemical properties but slightly different masses."
        ),

        "SS1|First Term|Periodic Table Basics" to LessonTemplate(
            subtopics = listOf("Rows and columns", "Groups and periods", "The periodic law", "Groups 1, 2, 7 and 0", "Trends across and down the table"),
            objectives = listOf(
                "Identify groups and periods in the periodic table",
                "State the modern periodic law",
                "Relate a group number to the number of valence electrons",
                "Describe simple trends in the periodic table"
            ),
            definitions = listOf(
                "Group" to "A vertical column of the periodic table whose elements have the same number of valence electrons.",
                "Period" to "A horizontal row of the periodic table in which the atomic number increases by one.",
                "Periodic law" to "The properties of elements are periodic functions of their atomic numbers.",
                "Valence electrons" to "The electrons in the outermost shell that determine the chemical behaviour of an element."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Explaining similar behaviour in a group",
                    "Explain why sodium and potassium react in a similar way with water.",
                    listOf(
                        "Both elements are in Group 1 of the periodic table.",
                        "Each has one valence electron in its outermost shell.",
                        "This single electron is easily lost to form a +1 ion.",
                        "So both metals react vigorously with water, releasing hydrogen, because they share the same outer-electron arrangement."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the atomic number changes randomly across a period; it increases by one for each element.",
                "Believing elements in the same period behave alike; it is elements in the same group that share similar chemistry."
            ),
            examTips = listOf(
                "Learn the family names: Group 1 alkali metals, Group 2 alkaline-earth metals, Group 7 halogens, Group 0 noble gases.",
                "Explain trends using valence electrons rather than colour or position alone."
            ),
            practice = listOf(
                pq("The halogens are found in Group", listOf("7", "1", "2", "0"), 0, "Group 7 contains fluorine, chlorine, bromine and iodine."),
                pq("Elements in the same group have the same number of", listOf("neutrons", "shells", "protons", "valence electrons"), 3, "This is why elements in a group behave similarly."),
                pq("A horizontal row of the periodic table is called a", listOf("group", "family", "period", "block"), 2, "A horizontal row is a period.")
            ),
            introduction = "The periodic table arranges all the elements in order of increasing atomic number so that their patterns become clear. Elements in the same column behave alike because they have the same number of outer electrons. Reading the table helps you predict how an element will react.",
            detailedExplanation = "The periodic table lists elements in order of increasing atomic number and arranges them in rows and columns. A horizontal row is called a period, and each step to the right increases the atomic number by one. A vertical column is called a group, and all the elements in a group have the same number of electrons in their outermost shell, which is why they share similar chemical properties. The modern periodic law states that the properties of elements are periodic functions of their atomic numbers. Group 1 contains the reactive alkali metals, Group 2 the alkaline-earth metals, Group 7 the halogens and Group 0 the unreactive noble gases. Across a period the elements change from metals on the left to non-metals on the right, while down a group the metallic character increases. These trends allow chemists to predict the behaviour of an element from its position in the table."
        ),

        "SS1|First Term|Chemical Bonding" to LessonTemplate(
            subtopics = listOf("Why atoms combine", "Ionic bonding", "Covalent bonding", "Metallic bonding", "Properties related to bonding"),
            objectives = listOf(
                "Explain why atoms form bonds",
                "Describe ionic bonding using an example",
                "Describe covalent bonding using an example",
                "Relate the type of bonding to physical properties"
            ),
            definitions = listOf(
                "Ionic bond" to "The strong electrostatic attraction between oppositely charged ions.",
                "Covalent bond" to "A bond formed when two atoms share a pair of electrons.",
                "Metallic bond" to "The attraction between positive metal ions and a sea of delocalised electrons.",
                "Electrovalency" to "The number of electrons that an atom loses or gains when it forms an ion."
            ),
            formulas = listOf(
                "Metal + non-metal" to "transfer of electrons → ionic bond",
                "Non-metal + non-metal" to "sharing of electrons → covalent bond"
            ),
            workedExamples = listOf(
                we(
                    "Bonding in sodium chloride",
                    "Explain how sodium chloride is formed and describe its bonding.",
                    listOf(
                        "A sodium atom (2, 8, 1) loses its single outer electron to form a Na⁺ ion.",
                        "A chlorine atom (2, 8, 7) gains that electron to form a Cl⁻ ion.",
                        "The oppositely charged ions attract each other strongly, forming an ionic bond.",
                        "Many such ions pack together into a giant ionic lattice, which gives sodium chloride a high melting point."
                    )
                )
            ),
            misconceptions = listOf(
                "Saying a covalent bond involves transfer of electrons; it involves sharing them.",
                "Thinking all compounds of a metal and a non-metal are fully ionic; a few, such as aluminium chloride, show some covalent character."
            ),
            examTips = listOf(
                "Use the rule: metal plus non-metal gives ionic bonding, non-metal plus non-metal gives covalent bonding.",
                "For an ionic bond, quote 'electrostatic attraction between oppositely charged ions' to gain the mark."
            ),
            practice = listOf(
                pq("The bond formed by sharing a pair of electrons is", listOf("ionic", "metallic", "dative", "covalent"), 3, "A covalent bond involves sharing electrons."),
                pq("Magnesium chloride is held together by", listOf("covalent bonds", "metallic bonds", "ionic bonds", "hydrogen bonds"), 2, "A metal and a non-metal combine to form ions."),
                pq("Metals conduct electricity because they have", listOf("delocalised electrons", "free protons", "mobile ions only", "weak bonds"), 0, "Delocalised electrons carry the current in metals.")
            ),
            introduction = "Atoms combine because the resulting arrangement of electrons is more stable than the atoms on their own. The way atoms join together is called bonding, and it decides the properties of the substance formed. Ionic, covalent and metallic bonding explain why salts melt at high temperatures, why some gases are volatile and why metals conduct.",
            detailedExplanation = "Atoms form bonds to achieve a stable, usually full, outer shell of electrons like that of a noble gas. In ionic bonding a metal atom transfers one or more electrons to a non-metal atom, giving a positive cation and a negative anion that attract each other strongly. In covalent bonding two non-metal atoms share one or more pairs of electrons, which holds the atoms together in a molecule. In metallic bonding positive metal ions are held in a regular lattice by a sea of delocalised electrons, which explains why metals conduct electricity and heat. The type of bonding affects the physical properties of a substance: ionic compounds form giant lattices with high melting points and conduct when molten or dissolved, while simple molecular substances have low melting points because only weak forces between molecules are overcome. Metals are malleable and ductile because their layers of ions can slide over one another without breaking the metallic bond. Recognising whether a pair of elements is metal plus non-metal or non-metal plus non-metal is the quickest way to predict the type of bond."
        ),

        "SS1|First Term|IUPAC Nomenclature" to LessonTemplate(
            subtopics = listOf("Rules of IUPAC naming", "Naming simple inorganic compounds", "Naming organic compounds", "Functional groups and suffixes", "Homologous series"),
            objectives = listOf(
                "State the general IUPAC naming rules",
                "Name simple inorganic compounds correctly",
                "Name alkanes, alkenes and alcohols",
                "Identify a functional group from a name"
            ),
            definitions = listOf(
                "Nomenclature" to "The system of rules used to name chemical compounds.",
                "Functional group" to "An atom or group of atoms that gives a compound its characteristic chemical reactions.",
                "Homologous series" to "A family of organic compounds with the same functional group and general formula, differing by CH₂ units.",
                "Suffix" to "The ending of a name that shows the functional group present in a compound."
            ),
            formulas = listOf(
                "Alkane" to "CₙH₂ₙ₊₂",
                "Alkene" to "CₙH₂ₙ",
                "Alkanol" to "suffix –ol"
            ),
            workedExamples = listOf(
                we(
                    "Naming an alcohol",
                    "Give the IUPAC name of the compound CH₃CH₂OH.",
                    listOf(
                        "Find the longest carbon chain containing the –OH group: it has two carbon atoms, so the root is 'eth'.",
                        "The functional group is –OH, an alcohol, which gives the suffix '–ol'.",
                        "Combine the root and the suffix to get ethanol.",
                        "Always use the IUPAC name rather than a common name when the systematic name is required."
                    )
                )
            ),
            misconceptions = listOf(
                "Counting the carbon atom of a functional group twice when working out the root.",
                "Using common names such as 'wood spirit' when the IUPAC name methanol is required."
            ),
            examTips = listOf(
                "Memorise the roots meth, eth, prop, but and pent.",
                "Match each suffix to its functional group before you begin to name a compound."
            ),
            practice = listOf(
                pq("The IUPAC name of CH₄ is", listOf("methane", "ethane", "methene", "methanol"), 0, "One carbon with single bonds is named methane."),
                pq("A compound whose name ends in –ol belongs to the", listOf("alkanes", "alcohols", "alkenes", "acids"), 1, "The suffix –ol shows an alcohol."),
                pq("The suffix used for a carboxylic acid is", listOf("–ane", "–ene", "–oic acid", "–ol"), 2, "Carboxylic acids are named with the suffix –oic acid.")
            ),
            introduction = "The IUPAC system gives every chemical compound a single, agreed name so that chemists everywhere understand each other. Names are built from a few simple parts that show the number of carbon atoms and the functional group present. Learning these rules lets you name a compound from its formula and write its formula from its name.",
            detailedExplanation = "Nomenclature is the system of rules used for naming chemical compounds, and the international set of rules is called the IUPAC system. An organic name is built from a root that shows the number of carbon atoms in the longest chain and a suffix that shows the functional group, with prefixes used for other groups and for their positions. The roots are meth, eth, prop, but and pent for one to five carbon atoms, and common suffixes include –ane for alkanes, –ene for alkenes, –ol for alcohols and –oic acid for carboxylic acids. A functional group is an atom or group of atoms that gives a compound its characteristic reactions, and compounds with the same functional group form a homologous series with the same general formula. Inorganic compounds are named by stating the positive ion first and the negative ion second, using Roman numerals where a metal can have more than one valency. Applying the rules in a fixed order, first the longest chain, then the functional group, then the position numbers, gives the correct systematic name."
        ),

        "SS1|First Term|Revision and Examination" to LessonTemplate(
            subtopics = listOf("Review of first term topics", "Common examination question types", "Answering technique", "Managing examination time", "Avoiding common errors"),
            objectives = listOf(
                "Summarise the key ideas of first term chemistry",
                "Identify common examination question types",
                "Apply good examination technique",
                "Manage time during an examination"
            ),
            definitions = listOf(
                "Revision" to "The planned review of what has been learnt so that it is fixed firmly in memory.",
                "Examination technique" to "The set of habits used to read, plan and answer questions under time pressure.",
                "Syllabus" to "The official list of topics and objectives that an examination covers.",
                "Command word" to "A word in a question, such as state or explain, that tells you how to answer."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Answering a calculation question",
                    "A question asks you to calculate the number of moles in 20 g of sodium hydroxide, NaOH, given Na = 23, O = 16 and H = 1. Show how to answer it well.",
                    listOf(
                        "Read the question and note the command word 'calculate', which needs a worked numerical answer.",
                        "Find the molar mass: M = 23 + 16 + 1 = 40 g/mol.",
                        "Use the formula n = m ÷ M.",
                        "Substitute: n = 20 ÷ 40 = 0.5 mol.",
                        "Give the answer with its unit and briefly state what was done, so that method marks are earned."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a single long revision session is best; short regular sessions are more effective.",
                "Believing you can leave a question blank if you are unsure; always write something relevant to earn part marks."
            ),
            examTips = listOf(
                "Underline the command word in each question before you start to answer.",
                "Show every step in a calculation and give the final answer with its unit."
            ),
            practice = listOf(
                pq("The word in a question that tells you how to answer is called the", listOf("noun", "title", "command word", "suffix"), 2, "A command word such as state or explain directs the kind of answer needed."),
                pq("In calculation questions, writing the working is important because", listOf("it makes the answer longer", "method marks may be awarded", "it is always required by law", "the units become unnecessary"), 1, "Examiners often give method marks for correct working."),
                pq("The most effective way to revise is to", listOf("read notes once the night before", "memorise without practising", "have short regular sessions and practise questions", "only read past questions"), 2, "Spaced revision with practice is the most effective.")
            ),
            introduction = "This lesson pulls together the main ideas of first term and shows how to present them well in an examination. Good revision is active and regular, and good technique turns knowledge into marks. The aim is to walk into the examination calm and prepared.",
            detailedExplanation = "Revision means going over what you have learnt in a planned way so that it stays firmly in memory, and it works best when it is spread over several short sessions rather than all in one night. Start by listing the topics in the syllabus and giving each one a short summary of its key definitions, formulae and examples. Practise past questions under timed conditions so you get used to the speed and style the examination expects. In the examination, read each question twice, notice the command words such as state, explain and calculate, and answer exactly what is asked. Show your working in calculation questions because method marks are often awarded even if the final answer is wrong. Write clearly, use the correct chemical terms and leave a few minutes at the end to check your answers. Mistakes often come from misreading questions, omitting units and confusing similar words such as mass number and atomic number."
        ),

        "SS1|First Term|Laboratory Safety and Hazard Symbols" to LessonTemplate(
            subtopics = listOf("Laboratory rules", "Hazard warning symbols", "Handling chemicals safely", "First aid and emergencies", "Personal protective equipment"),
            objectives = listOf(
                "State key laboratory safety rules",
                "Interpret common hazard symbols",
                "Describe how to handle chemicals safely",
                "Outline first-aid steps for common laboratory accidents"
            ),
            definitions = listOf(
                "Hazard symbol" to "A standard picture on a container that warns of a particular danger.",
                "Corrosive" to "A substance that attacks and destroys living tissue or materials on contact.",
                "Flammable" to "A substance that catches fire easily.",
                "Toxic" to "A substance that is poisonous and harmful if swallowed, inhaled or absorbed through the skin."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Dealing with an acid spill on the skin",
                    "A pupil accidentally spills dilute hydrochloric acid on their hand. Describe the correct response.",
                    listOf(
                        "Stay calm and tell the teacher immediately.",
                        "Wash the affected skin with plenty of running water for several minutes.",
                        "Remove any contaminated clothing or jewellery while continuing to wash.",
                        "Do not try to neutralise the acid with another chemical on the skin.",
                        "Report the incident so that it can be recorded and further first aid given if needed."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking water should be added to concentrated acid; the acid must always be added slowly to water.",
                "Believing it is safe to taste or directly smell a chemical to identify it; you should waft the vapour towards you or read the label."
            ),
            examTips = listOf(
                "Learn the meaning of the main hazard symbols: corrosive, flammable, toxic, oxidising and harmful.",
                "When describing first aid, mention washing with plenty of water and informing the teacher."
            ),
            practice = listOf(
                pq("A substance that catches fire easily carries the hazard symbol for", listOf("flammable", "corrosive", "toxic", "oxidising"), 0, "A flammable substance catches fire easily."),
                pq("When diluting a concentrated acid, you should pour", listOf("water into the acid", "the acid into water", "acid into acid", "water into water"), 1, "Acid is added slowly to water to avoid violent splashing."),
                pq("The first thing to do when a chemical splashes on the skin is to", listOf("ignore it", "cover it with a cloth", "wash it with plenty of water", "add another chemical"), 2, "Copious water dilutes and removes the chemical quickly.")
            ),
            introduction = "The laboratory is a safe place to work only when everyone follows the rules and respects the chemicals. Hazard symbols warn us about the dangers of substances at a glance. Knowing how to act in an accident can prevent a small problem from becoming a serious injury.",
            detailedExplanation = "Laboratory safety begins with a set of rules that every student must follow, such as wearing goggles and a laboratory coat, tying back long hair and never eating or drinking in the laboratory. Hazard warning symbols are printed on containers to show the kind of danger a substance presents, for example corrosive, flammable, toxic, oxidising and harmful. Corrosive substances attack and destroy skin and materials, while flammable substances catch fire easily and toxic substances are poisonous if swallowed, inhaled or absorbed. Chemicals should always be handled carefully: pour acids into water and never water into acid, use a fume cupboard for harmful vapours, and never taste or smell a chemical directly. In an accident you should act quickly: wash a spill or splash off the skin with plenty of water, turn off flames, and inform the teacher at once. A first-aid box and a fire extinguisher should be kept in a known place, and everyone should know how to use them. Careful preparation and attention before starting an experiment prevents most accidents."
        ),

        "SS1|First Term|Physical and Chemical Changes" to LessonTemplate(
            subtopics = listOf("Physical changes", "Chemical changes", "Reversible and irreversible changes", "Signs of a chemical change", "Everyday examples"),
            objectives = listOf(
                "Define physical and chemical changes",
                "Distinguish physical from chemical changes",
                "Give examples of each type of change",
                "Decide whether a change is reversible"
            ),
            definitions = listOf(
                "Physical change" to "A change in which no new substance is formed and the change is usually reversible.",
                "Chemical change" to "A change in which one or more new substances with different properties are formed.",
                "Reversible change" to "A change that can be undone so that the original substance is recovered.",
                "Irreversible change" to "A change that cannot easily be reversed to recover the original substance."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Classifying everyday changes",
                    "Classify each change as physical or chemical: (a) melting ice, (b) burning a candle, (c) dissolving sugar in water.",
                    listOf(
                        "Ask whether a new substance is formed.",
                        "Melting ice gives liquid water, which is the same substance, so it is a physical change.",
                        "Burning a candle forms carbon dioxide and water vapour, which are new substances, so it is a chemical change.",
                        "Dissolving sugar gives a mixture that can be separated by evaporation, so it is a physical change."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking every change is chemical; state changes and dissolving are physical changes.",
                "Believing a change in appearance always means a new substance; a change in shape or state usually does not."
            ),
            examTips = listOf(
                "Ask yourself whether a new substance is formed to decide between physical and chemical.",
                "Quote at least one sign of a chemical change, such as gas or precipitate formation, to justify your answer."
            ),
            practice = listOf(
                pq("Which of these is a chemical change?", listOf("Melting ice", "Boiling water", "Dissolving salt", "Rusting iron"), 3, "Rusting forms a new substance, hydrated iron(III) oxide."),
                pq("A change that can easily be reversed to recover the original substance is described as", listOf("reversible", "irreversible", "permanent", "chemical"), 0, "A reversible change can be undone."),
                pq("The formation of a gas, a precipitate or a change in colour is a sign of a", listOf("physical change only", "chemical change", "change of state", "mixture"), 1, "These signs indicate that a new substance has formed.")
            ),
            introduction = "Changes happen around us all the time, and chemists sort them into two types: physical and chemical. A physical change alters only the form of a substance, while a chemical change produces a new substance. Telling the two apart is a basic skill used throughout chemistry.",
            detailedExplanation = "A physical change alters the state, shape or size of a substance without forming a new one, and it is usually reversible. Melting, boiling, dissolving and cutting are examples of physical changes because the substance at the end is the same as at the start. A chemical change produces one or more new substances with different properties, and it is usually difficult to reverse. Signs of a chemical change include a change in colour, the formation of a gas, the formation of a precipitate, the release or absorption of heat or light, and a change in smell. Burning, rusting, and the reaction of an acid with a carbonate are chemical changes. Chemical changes are described by chemical equations, which show the reactants changing into products. Because the arrangement of atoms changes in a chemical change but not in a physical change, the two types can always be distinguished by asking whether a new substance has been formed."
        ),

        "SS1|First Term|Mixtures and Pure Substances" to LessonTemplate(
            subtopics = listOf("Pure substances and impurities", "Elements and compounds", "Mixtures", "Separation techniques", "Testing for purity"),
            objectives = listOf(
                "Distinguish pure substances from mixtures",
                "Describe the properties of a pure substance",
                "Choose a suitable method to separate a mixture",
                "Use melting and boiling points to test for purity"
            ),
            definitions = listOf(
                "Pure substance" to "A single substance made of only one kind of particle, with fixed melting and boiling points.",
                "Mixture" to "A combination of two or more substances that are not chemically combined and can be separated by physical means.",
                "Impurity" to "A substance present in small amount that lowers the melting point and raises the boiling point of a pure substance.",
                "Element" to "A pure substance made of only one kind of atom that cannot be split into simpler substances by chemical means."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Separating a mixture of sand and salt",
                    "Describe how to obtain pure salt and dry sand from a mixture of sand and salt.",
                    listOf(
                        "Add water and stir: the salt dissolves while the sand does not.",
                        "Filter the mixture: the sand remains as the residue and the salt solution passes through as the filtrate.",
                        "Evaporate the filtrate to the point of crystallisation to obtain salt crystals.",
                        "Wash and dry the sand that was left on the filter paper."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a dissolved solid can be collected by filtration; it passes through the filter paper.",
                "Believing impure substances have sharp melting points; impurities make the melting point lower and spread over a range."
            ),
            examTips = listOf(
                "Name the property difference that each separation method makes use of.",
                "Quote the effect of an impurity on melting and boiling points when the question asks about purity."
            ),
            practice = listOf(
                pq("A pure substance is one that", listOf("has a fixed melting point", "contains several substances", "can always be filtered", "has no fixed boiling point"), 0, "A pure substance has a sharp, fixed melting point."),
                pq("The best method to separate the coloured substances in ink is", listOf("filtration", "magnetism", "evaporation", "chromatography"), 3, "Chromatography separates dissolved coloured substances."),
                pq("An impurity in a solid generally", listOf("raises the melting point", "causes no change", "lowers the melting point", "removes the melting point"), 2, "An impurity lowers the melting point and widens its range.")
            ),
            introduction = "Matter can be classified as pure substances or mixtures, and the difference explains why some substances melt sharply and others over a range. Pure substances have fixed properties, while mixtures can vary in composition. This topic also links to the separation techniques used to obtain pure substances.",
            detailedExplanation = "A pure substance is made of only one kind of particle and has fixed melting and boiling points, while a mixture contains two or more substances that are not chemically combined and can be separated by physical means. Pure substances may be elements, which cannot be split into simpler substances by chemical means, or compounds, which contain two or more elements chemically combined in fixed proportions. A mixture, by contrast, can contain its components in any proportion and each substance keeps its own properties. An impurity is a small amount of a foreign substance present in a pure substance; it lowers the melting point and raises the boiling point and makes the substance melt or boil over a range of temperature. Mixtures are separated using methods chosen to match the difference in the properties of their components, such as filtration, evaporation, distillation, chromatography and the use of a magnet. Because a pure substance melts at a single sharp temperature, measuring the melting point is a good way to test for purity. In industry and in the laboratory, obtaining a pure product is often as important as making it."
        ),

        "SS1|First Term|Valency and Simple Formula Writing" to LessonTemplate(
            subtopics = listOf("Valency of elements", "Valencies of common ions", "Writing formulae using valencies", "Radicals and their valencies", "Naming compounds from formulae"),
            objectives = listOf(
                "Define valency",
                "State the valencies of common elements and radicals",
                "Write the formula of a simple compound from its ions",
                "Name a compound given its formula"
            ),
            definitions = listOf(
                "Valency" to "The combining power of an element or radical, shown by the number of hydrogen atoms it can combine with or replace.",
                "Radical" to "A group of atoms that behaves as a single unit with its own valency, such as SO₄²⁻.",
                "Empirical formula" to "A formula giving the simplest whole-number ratio of the atoms in a compound.",
                "Molecular formula" to "A formula showing the actual number of atoms of each element in one molecule of a compound."
            ),
            formulas = listOf(
                "Crossover rule" to "swap the valencies as subscripts, without the signs",
                "Charge balance" to "total positive charge = total negative charge"
            ),
            workedExamples = listOf(
                we(
                    "Writing the formula of magnesium oxide",
                    "Write the formula of magnesium oxide given that magnesium has valency 2 and oxygen has valency 2.",
                    listOf(
                        "Write the two ions with their valencies: Mg²⁺ and O²⁻.",
                        "Swap the valencies to become the subscripts of the other ion: Mg₂O₂.",
                        "Reduce the ratio to its simplest whole numbers: MgO.",
                        "Check the charge balance: (+2) + (−2) = 0, so the formula is neutral and correct."
                    )
                )
            ),
            misconceptions = listOf(
                "Keeping the charge signs when writing subscripts; only the size of the valency is used as a subscript.",
                "Forgetting to reduce the formula to its simplest ratio, for example writing Mg₂O₂ instead of MgO."
            ),
            examTips = listOf(
                "Learn the valencies of common ions such as OH⁻, NO₃⁻, SO₄²⁻ and CO₃²⁻.",
                "Always check the total positive and negative charges to confirm that the formula is neutral."
            ),
            practice = listOf(
                pq("The valency of an element is best described as its", listOf("atomic mass", "combining power", "number of neutrons", "boiling point"), 1, "Valency is the combining power of an element."),
                pq("The formula of calcium chloride, given Ca²⁺ and Cl⁻, is", listOf("CaCl₂", "CaCl", "Ca₂Cl", "Ca₂Cl₂"), 0, "Ca²⁺ needs two Cl⁻ ions, giving CaCl₂."),
                pq("The radical present in sulphuric acid is", listOf("OH⁻", "NO₃⁻", "SO₄²⁻", "CO₃²⁻"), 2, "Sulphuric acid contains the sulphate radical SO₄²⁻.")
            ),
            introduction = "Valency is the combining power of an atom, and it is the key to writing formulae correctly. Once you know the valencies of the ions involved, you can build the formula of almost any simple compound. This skill is used constantly in writing equations and solving problems.",
            detailedExplanation = "Valency is the combining power of an element or radical and is shown by the number of hydrogen atoms it can combine with or replace. Metals usually have positive valencies because they lose electrons, while non-metals usually have negative valencies because they gain electrons. A radical is a group of atoms that behaves as a single unit with its own valency, such as sulphate SO₄²⁻ or nitrate NO₃⁻. To write the formula of a compound, write the two ions with their valencies and then swap the valencies, without their signs, to become the subscripts of the other ion. The resulting formula is reduced to its simplest whole-number ratio and the total positive charge is made equal to the total negative charge. For example, aluminium (valency 3) and oxide (valency 2) give Al₂O₃, which is neutral because (2 × 3) balances (3 × 2). Practice with the common valencies makes formula writing quick and reliable."
        )
    )
}
