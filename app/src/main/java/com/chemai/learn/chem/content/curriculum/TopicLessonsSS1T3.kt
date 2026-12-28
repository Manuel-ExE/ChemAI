package com.chemai.learn.chem.content.curriculum

/**
 * Topic-specific lessons for SS1 Third Term, one entry per syllabus topic.
 * Keys are stable strings of the form `"<LEVEL>|<Term>|<Title>"`, matching
 * [ChemTopic.level], [ChemTopic.term] and [ChemTopic.title] exactly.
 */
internal object TopicLessonsSS1T3 {

    val all: Map<String, LessonTemplate> = mapOf(

        "SS1|Third Term|Carbon and its Compounds" to LessonTemplate(
            subtopics = listOf("Occurrence of carbon", "Tetravalency of carbon", "Catenation and the variety of carbon compounds", "The carbon cycle"),
            objectives = listOf(
                "State where carbon occurs in nature",
                "Explain why carbon is described as tetravalent",
                "Describe how catenation leads to the many carbon compounds",
                "Outline the main steps of the carbon cycle"
            ),
            definitions = listOf(
                "Carbon" to "A non-metal element of atomic number 6 that forms four covalent bonds and occurs in several forms.",
                "Tetravalency" to "The ability of an atom of carbon to form four covalent bonds with other atoms.",
                "Catenation" to "The ability of carbon atoms to link to one another to form long chains, branches and rings.",
                "Carbon cycle" to "The continuous movement of carbon between the atmosphere, living things, the oceans and rocks."
            ),
            formulas = listOf(
                "Complete combustion of carbon" to "C + O₂ → CO₂",
                "Incomplete combustion of carbon" to "2C + O₂ → 2CO"
            ),
            workedExamples = listOf(
                we(
                    "Why carbon forms so many compounds",
                    "Explain why the number of known carbon compounds is far greater than that of any other element.",
                    listOf(
                        "Carbon is tetravalent, so each atom can form four strong covalent bonds.",
                        "Carbon atoms can join to one another in long chains and rings, a property called catenation.",
                        "The bonds carbon forms are strong, so large and stable molecules are possible.",
                        "Because chains can be long, branched or ring-shaped and can carry many other atoms, an enormous number of compounds is possible."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking carbon is only charcoal; carbon also occurs as diamond, graphite and in all living things.",
                "Believing carbon compounds are rare, when in fact they are the basis of all living matter and of fuels."
            ),
            examTips = listOf(
                "Use the words tetravalent and catenation when asked why carbon forms many compounds.",
                "Remember that carbon is a non-metal even though graphite conducts electricity."
            ),
            practice = listOf(
                pq("The number of covalent bonds formed by one carbon atom is", listOf("two", "three", "four", "six"), 2, "Carbon is tetravalent and forms four covalent bonds."),
                pq("The linking of carbon atoms into long chains is called", listOf("catenation", "ionisation", "polymerisation", "sublimation"), 0, "Catenation is the joining of carbon atoms into chains and rings."),
                pq("Which of these is NOT a form in which carbon occurs?", listOf("Diamond", "Graphite", "Charcoal", "Common salt"), 3, "Common salt is sodium chloride and contains no carbon."),
                pq("In the carbon cycle, carbon is returned to the atmosphere mainly as", listOf("carbon(II) oxide", "carbon(IV) oxide", "methane only", "oxygen"), 1, "Respiration and combustion release carbon(IV) oxide into the atmosphere.")
            ),
            introduction = "Carbon is a very special non-metal: it is the element found in all living things and in fuels such as coal, petroleum and natural gas. Its unusual bonding explains why it forms more compounds than any other element.",
            detailedExplanation = "Carbon occurs in nature as the free element in diamond, graphite and coal, and as carbonates and hydrocarbons in rocks and fuels. Each carbon atom has four electrons in its outer shell, so it is tetravalent and forms four strong covalent bonds. Carbon atoms can also bond to one another to build long chains, branches and rings, a property called catenation. Together, tetravalency and catenation allow carbon to form an enormous range of compounds, from simple methane to the complex molecules of living cells. Carbon is constantly recycled between the atmosphere, living things, the oceans and rocks in the carbon cycle. Respiration and combustion of fuels add carbon(IV) oxide to the atmosphere, while photosynthesis and dissolving in the sea remove it."
        ),

        "SS1|Third Term|Allotropes of Carbon" to LessonTemplate(
            subtopics = listOf("Meaning of allotropy", "Diamond", "Graphite", "Amorphous forms and fullerenes"),
            objectives = listOf(
                "Define allotropy",
                "Describe the structures of diamond and graphite",
                "Relate the properties of each allotrope to its structure",
                "State the uses of the main allotropes of carbon"
            ),
            definitions = listOf(
                "Allotropy" to "The existence of an element in two or more different structural forms in the same physical state.",
                "Diamond" to "A giant covalent structure of carbon in which each atom is joined to four others in a tetrahedral arrangement.",
                "Graphite" to "A form of carbon in which the atoms are arranged in layers of hexagonal rings held together by weak forces.",
                "Fullerene" to "A molecular form of carbon in which the atoms are arranged in a closed cage, such as C₆₀."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Relating structure to properties",
                    "Diamond is the hardest natural substance, whereas graphite is soft and slippery. Explain this using their structures.",
                    listOf(
                        "In diamond each carbon atom is bonded to four others by strong covalent bonds in a rigid three-dimensional network.",
                        "This rigid network has no layers that can slide, so diamond is extremely hard.",
                        "In graphite the carbon atoms form flat layers of hexagonal rings.",
                        "The layers are held together by weak forces, so they slide over one another easily, making graphite soft and slippery."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking diamond and graphite are different elements; both are made of pure carbon.",
                "Believing graphite is soft because its covalent bonds are weak; its bonds are strong, but the layers slide."
            ),
            examTips = listOf(
                "Always connect a property to the structure, for example graphite conducts because of delocalised electrons.",
                "Remember the uses: diamond in cutting tools and jewellery, graphite in pencils and lubricants."
            ),
            practice = listOf(
                pq("Allotropy is the existence of an element in", listOf("one form only", "two or more different structural forms", "a liquid state", "a mixture"), 1, "Allotropes are different structural forms of the same element in the same state."),
                pq("Graphite conducts electricity because it has", listOf("strong ionic bonds", "free protons", "loose hydrogen atoms", "delocalised electrons"), 3, "Each carbon in graphite uses only three of its four outer electrons in bonding, so a delocalised electron is free to move."),
                pq("In diamond, each carbon atom is bonded to how many others?", listOf("four", "three", "two", "one"), 0, "Each carbon in diamond forms four covalent bonds in a tetrahedral network."),
                pq("Which allotrope of carbon is used as a lubricant?", listOf("diamond", "fullerene", "graphite", "charcoal"), 2, "The slippery layers of graphite make it a good dry lubricant.")
            ),
            introduction = "The same element, carbon, can exist in several different forms with very different properties. These forms, called allotropes, differ only in the way the carbon atoms are arranged.",
            detailedExplanation = "Allotropy is the existence of an element in two or more structural forms in the same physical state. In diamond, every carbon atom is covalently bonded to four others, forming a rigid three-dimensional network, which makes diamond the hardest natural substance and an electrical insulator. In graphite, each carbon atom is bonded to only three others, giving flat layers of hexagonal rings that are held together by weak forces and can slide, so graphite is soft and used in pencils and lubricants. Because the fourth electron is delocalised, graphite also conducts electricity. Other forms such as charcoal are described as amorphous because their atoms are not arranged in a regular crystal. Fullerenes are molecular forms of carbon in which the atoms form closed cages, the best known being the football-shaped C₆₀."
        ),

        "SS1|Third Term|Coal and Coke" to LessonTemplate(
            subtopics = listOf("Formation of coal", "Types of coal", "Destructive distillation of coal", "Products and uses of coal"),
            objectives = listOf(
                "Describe how coal was formed",
                "List the types of coal in order of quality",
                "Explain the destructive distillation of coal",
                "State the uses of the products of coal"
            ),
            definitions = listOf(
                "Coal" to "A fossil fuel formed from the remains of ancient plants that were compressed and heated over millions of years.",
                "Destructive distillation" to "The heating of a substance in the absence of air to obtain useful products.",
                "Coke" to "The almost pure carbon residue left behind when coal is destructively distilled.",
                "Coal gas" to "A mixture of gases, mainly hydrogen and methane, produced during the destructive distillation of coal."
            ),
            formulas = listOf(
                "Burning of coke" to "C + O₂ → CO₂"
            ),
            workedExamples = listOf(
                we(
                    "The destructive distillation of coal",
                    "Describe what happens when coal is heated strongly in the absence of air, and name the products.",
                    listOf(
                        "The coal is heated strongly in a closed retort so that no air can enter.",
                        "Four products are obtained: coke, coal tar, coal gas and ammoniacal liquor.",
                        "Coke is the solid residue of almost pure carbon and is used as a fuel and reducing agent.",
                        "Coal tar is a source of many organic chemicals, coal gas is used as a fuel, and ammoniacal liquor yields ammonia."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking coal is a pure element; it is a mixture of carbon with other substances.",
                "Confusing destructive distillation with ordinary burning; no air is allowed in destructive distillation."
            ),
            examTips = listOf(
                "Name all four products of the destructive distillation of coal for full marks.",
                "Remember that coke is almost pure carbon and is widely used in the blast furnace."
            ),
            practice = listOf(
                pq("Coke is obtained from coal by", listOf("destructive distillation", "fractional distillation", "filtration", "sublimation"), 0, "Heating coal in the absence of air leaves coke behind."),
                pq("Which is NOT a product of the destructive distillation of coal?", listOf("Coal gas", "Coal tar", "Oxygen", "Ammoniacal liquor"), 2, "Oxygen is not produced; the four products are coke, coal tar, coal gas and ammoniacal liquor."),
                pq("Coke is mainly", listOf("calcium oxide", "carbon", "hydrogen", "silica"), 1, "Coke is the almost pure carbon residue from coal."),
                pq("Coal is described as a fossil fuel because it", listOf("burns without air", "is a pure element", "is made in factories", "was formed from the remains of ancient plants"), 3, "Fossil fuels were formed from the remains of living things over millions of years.")
            ),
            introduction = "Coal is one of the most important fossil fuels and has been used for centuries for heating and industry. When it is heated without air it yields several valuable products.",
            detailedExplanation = "Coal was formed over millions of years from the remains of ancient plants that were buried, compressed and heated under layers of rock. Depending on how much it was compressed, coal ranges from soft brown lignite to hard anthracite, which has the highest carbon content. When coal is heated strongly in the absence of air it undergoes destructive distillation, giving four main products. Coke is the solid residue of almost pure carbon and is used as a fuel and as a reducing agent in metallurgy. Coal tar is a thick liquid that is a rich source of organic chemicals such as benzene, and coal gas is a mixture of hydrogen and methane used as a fuel. Ammoniacal liquor contains ammonia and is a source of nitrogen compounds."
        ),

        "SS1|Third Term|Carbon Oxides and Carbonates" to LessonTemplate(
            subtopics = listOf("Carbon(IV) oxide", "Carbon(II) oxide", "Carbonates and their reactions", "Tests for carbon(IV) oxide"),
            objectives = listOf(
                "Describe the properties of carbon(IV) oxide and carbon(II) oxide",
                "Explain the formation of the two carbon oxides",
                "State the reaction of carbonates with acids",
                "Describe the test for carbon(IV) oxide"
            ),
            definitions = listOf(
                "Carbon(IV) oxide" to "A colourless, odourless acidic gas, CO₂, formed when carbon burns in plenty of oxygen.",
                "Carbon(II) oxide" to "A colourless, odourless and poisonous gas, CO, formed during the incomplete combustion of carbon.",
                "Carbonate" to "A salt that contains the carbonate ion, CO₃²⁻.",
                "Limewater" to "A solution of calcium hydroxide, Ca(OH)₂, used to test for carbon(IV) oxide."
            ),
            formulas = listOf(
                "Carbonate with acid" to "CaCO₃ + 2HCl → CaCl₂ + H₂O + CO₂",
                "Limewater test" to "CO₂ + Ca(OH)₂ → CaCO₃ + H₂O",
                "Incomplete combustion" to "2C + O₂ → 2CO"
            ),
            workedExamples = listOf(
                we(
                    "Testing for carbon(IV) oxide",
                    "A gas is passed through limewater and the limewater turns milky. Explain this observation and state what the gas is.",
                    listOf(
                        "Limewater is a solution of calcium hydroxide.",
                        "Carbon(IV) oxide reacts with it to form insoluble calcium carbonate, which appears as a white precipitate.",
                        "The equation is CO₂ + Ca(OH)₂ → CaCO₃ + H₂O.",
                        "The milky appearance shows that the gas is carbon(IV) oxide."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking carbon(II) oxide can be smelt; it is odourless, which makes it especially dangerous.",
                "Believing all carbonates are insoluble; sodium and potassium carbonates dissolve in water."
            ),
            examTips = listOf(
                "State that limewater turns milky as the test for carbon(IV) oxide.",
                "Write the balanced equation for a carbonate reacting with an acid; the products are a salt, water and carbon(IV) oxide."
            ),
            practice = listOf(
                pq("The gas that turns limewater milky is", listOf("oxygen", "hydrogen", "carbon(II) oxide", "carbon(IV) oxide"), 3, "Carbon(IV) oxide forms insoluble calcium carbonate with limewater."),
                pq("Which gas is poisonous and formed by the incomplete combustion of carbon?", listOf("carbon(IV) oxide", "carbon(II) oxide", "oxygen", "nitrogen"), 1, "Incomplete combustion gives carbon(II) oxide, which is dangerous because it binds to haemoglobin."),
                pq("The formula of the carbonate ion is", listOf("CO₂", "HCO₃⁻", "CO₃²⁻", "OH⁻"), 2, "The carbonate ion has the formula CO₃²⁻."),
                pq("The products of the reaction between calcium carbonate and dilute hydrochloric acid do NOT include", listOf("hydrogen", "calcium chloride", "water", "carbon(IV) oxide"), 0, "A carbonate and an acid give a salt, water and carbon(IV) oxide, but no hydrogen.")
            ),
            introduction = "Carbon forms two important oxides: carbon(IV) oxide, which is used by plants in photosynthesis, and carbon(II) oxide, a dangerous poison. Carbonates are salts of carbonic acid and occur widely in rocks such as limestone.",
            detailedExplanation = "Carbon(IV) oxide is formed when carbon or carbon compounds burn in an excess of oxygen, and it is a colourless, odourless gas that turns limewater milky. Because it dissolves in water to give a weak acid, it is described as an acidic oxide, and it is used in fizzy drinks and fire extinguishers. Carbon(II) oxide is formed when carbon burns in a limited supply of oxygen; it is also colourless and odourless but is highly poisonous because it combines with haemoglobin and prevents the blood carrying oxygen. Carbonates are salts containing the carbonate ion, CO₃²⁻, and they react with dilute acids to give a salt, water and carbon(IV) oxide. Limestone, chalk and marble are all forms of calcium carbonate, and heating it strongly gives quicklime, CaO, with the release of carbon(IV) oxide. The simplest test for carbon(IV) oxide is bubbling the gas through limewater and watching for the milky precipitate."
        ),

        "SS1|Third Term|Hydrocarbons" to LessonTemplate(
            subtopics = listOf("Meaning of a hydrocarbon", "Saturated and unsaturated hydrocarbons", "Alkanes and alkenes", "The homologous series"),
            objectives = listOf(
                "Define a hydrocarbon",
                "Distinguish saturated from unsaturated hydrocarbons",
                "State the general formulae of alkanes and alkenes",
                "Explain what is meant by a homologous series"
            ),
            definitions = listOf(
                "Hydrocarbon" to "A compound that contains only the elements carbon and hydrogen.",
                "Saturated hydrocarbon" to "A hydrocarbon in which all the carbon-carbon bonds are single bonds.",
                "Unsaturated hydrocarbon" to "A hydrocarbon that contains at least one double or triple carbon-carbon bond.",
                "Homologous series" to "A family of compounds with the same general formula and similar chemical properties, in which each member differs from the next by CH₂."
            ),
            formulas = listOf(
                "General formula of alkanes" to "CₙH₂ₙ₊₂",
                "General formula of alkenes" to "CₙH₂ₙ"
            ),
            workedExamples = listOf(
                we(
                    "Classifying a hydrocarbon",
                    "Decide whether the hydrocarbon C₂H₄ is saturated or unsaturated, and justify your answer.",
                    listOf(
                        "Write the general formulae: alkanes are CₙH₂ₙ₊₂ and alkenes are CₙH₂ₙ.",
                        "For C₂H₄ the number of hydrogen atoms is twice the number of carbon atoms, which fits CₙH₂ₙ.",
                        "This is the formula of an alkene, which contains a carbon-carbon double bond.",
                        "A hydrocarbon with a double bond is unsaturated."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking every hydrocarbon is a fuel that burns to give only carbon(IV) oxide and water cleanly; incomplete combustion gives carbon(II) oxide and soot.",
                "Believing all hydrocarbons are saturated; alkenes and alkynes are unsaturated."
            ),
            examTips = listOf(
                "Quote the general formula CₙH₂ₙ₊₂ for alkanes and CₙH₂ₙ for alkenes to justify your answer.",
                "Draw out the structure when a question asks whether a hydrocarbon is saturated."
            ),
            practice = listOf(
                pq("A hydrocarbon contains only the elements", listOf("carbon and oxygen", "hydrogen and oxygen", "carbon and hydrogen", "carbon, hydrogen and oxygen"), 2, "By definition a hydrocarbon contains only carbon and hydrogen."),
                pq("Which of these is a saturated hydrocarbon?", listOf("ethane", "ethene", "ethyne", "benzene"), 0, "Ethane, C₂H₆, has only single bonds and is saturated."),
                pq("The general formula CₙH₂ₙ₊₂ belongs to the", listOf("alkenes", "alkynes", "alcohols", "alkanes"), 3, "Alkanes, the saturated hydrocarbons, have the general formula CₙH₂ₙ₊₂."),
                pq("Members of the same homologous series differ from each other by", listOf("CH₄", "CH₂", "C₂H₂", "H₂O"), 1, "Consecutive members of a homologous series differ by one CH₂ unit.")
            ),
            introduction = "Hydrocarbons are the simplest organic compounds and the main constituents of fuels such as petrol and natural gas. They are grouped into families according to the bonds between their carbon atoms.",
            detailedExplanation = "A hydrocarbon is a compound containing only carbon and hydrogen, and the many hydrocarbons are arranged into families called homologous series. In a saturated hydrocarbon every carbon-carbon bond is single, so the compound holds as many hydrogen atoms as possible; the alkanes are the best examples, with the general formula CₙH₂ₙ₊₂. An unsaturated hydrocarbon contains at least one double or triple carbon-carbon bond, so it holds fewer hydrogen atoms; the alkenes, with the general formula CₙH₂ₙ, each contain one double bond. Members of a homologous series share the same general formula and similar chemical properties, and each member differs from the next by a CH₂ unit, so their physical properties change gradually along the series. Saturated hydrocarbons mainly undergo substitution, whereas unsaturated hydrocarbons readily undergo addition reactions. These differences make it possible to tell the two families apart with simple tests."
        ),

        "SS1|Third Term|Crude Oil and Natural Gas" to LessonTemplate(
            subtopics = listOf("Origin of crude oil", "Fractional distillation of crude oil", "Fractions and their uses", "Natural gas and cracking"),
            objectives = listOf(
                "Describe the origin of crude oil",
                "Explain how crude oil is separated by fractional distillation",
                "Match the main fractions to their uses",
                "State the purpose of cracking and the composition of natural gas"
            ),
            definitions = listOf(
                "Crude oil" to "A mixture of many hydrocarbons found naturally underground and separated into fractions by fractional distillation.",
                "Fractional distillation" to "The separation of a mixture of liquids into fractions according to their different boiling points.",
                "Fraction" to "A group of hydrocarbons collected over a particular range of boiling points.",
                "Cracking" to "The breaking down of large hydrocarbon molecules into smaller, more useful ones."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Separating crude oil",
                    "Explain how the hydrocarbons in crude oil are separated in a refinery.",
                    listOf(
                        "Crude oil is first heated in a furnace so that most of it becomes a vapour.",
                        "The vapour enters a tall fractionating column that is hot at the bottom and cooler at the top.",
                        "Hydrocarbons with high boiling points condense near the bottom, while those with low boiling points rise higher before condensing.",
                        "Each condensed fraction is drawn off and used for a different purpose."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking fractional distillation separates crude oil into pure compounds; it gives mixtures called fractions.",
                "Believing fractions with low boiling points are found at the bottom of the column; they rise to the top."
            ),
            examTips = listOf(
                "Name a fraction and its use, for example refinery gas for cooking and bitumen for road surfacing.",
                "State that molecules with larger molecules have higher boiling points and collect lower in the column."
            ),
            practice = listOf(
                pq("The main method of separating crude oil into its fractions is", listOf("filtration", "fractional distillation", "crystallisation", "sublimation"), 1, "Fractional distillation separates the hydrocarbons by boiling point."),
                pq("Which fraction has the lowest boiling point?", listOf("diesel", "lubricating oil", "bitumen", "refinery gas"), 3, "Refinery gas has the smallest molecules and the lowest boiling point."),
                pq("Cracking is used to", listOf("join small molecules", "remove water", "break large molecules into smaller ones", "colour the oil"), 2, "Cracking breaks large hydrocarbons into smaller, more useful ones."),
                pq("Natural gas consists mainly of", listOf("methane", "ethane", "propane", "butane"), 0, "Natural gas is mostly methane, CH₄.")
            ),
            introduction = "Crude oil is a dark, sticky liquid that lies trapped in rocks and is the source of petrol, diesel and many other fuels. It is a mixture, so it must be separated before it can be used.",
            detailedExplanation = "Crude oil was formed over millions of years from the remains of tiny sea organisms buried under mud and rock, where heat and pressure slowly turned them into a mixture of hydrocarbons. Because it is a mixture, crude oil is separated in a refinery by fractional distillation, in which the oil is vaporised and passed into a tall column that is hot at the bottom and cooler at the top. Hydrocarbons with high boiling points condense near the bottom while the lighter ones rise further before condensing, so the oil is divided into fractions such as refinery gas, petrol, kerosene, diesel, lubricating oil and bitumen. Each fraction is a mixture of hydrocarbons rather than a pure compound, and each has its own uses, from fuel for cars to waxes and road-surfacing material. Demand for the lighter, more valuable fractions is higher than their natural supply, so large molecules are broken down by cracking. Natural gas, which is found with crude oil, is mainly methane and is used as a clean-burning fuel."
        ),

        "SS1|Third Term|Chemical Industries" to LessonTemplate(
            subtopics = listOf("Importance of chemical industries", "Raw materials and feedstocks", "The Haber process", "The Contact process"),
            objectives = listOf(
                "Explain why chemical industries are important",
                "Identify the raw materials used in industry",
                "Describe the Haber process for making ammonia",
                "Describe the Contact process for making sulphuric acid"
            ),
            definitions = listOf(
                "Chemical industry" to "An industry that uses chemical reactions to change raw materials into useful products.",
                "Raw material" to "A naturally occurring substance used as the starting material in an industrial process.",
                "Haber process" to "The industrial manufacture of ammonia by combining nitrogen and hydrogen.",
                "Contact process" to "The industrial manufacture of sulphuric acid from sulphur."
            ),
            formulas = listOf(
                "Haber process" to "N₂ + 3H₂ ⇌ 2NH₃",
                "Contact process" to "2SO₂ + O₂ ⇌ 2SO₃"
            ),
            workedExamples = listOf(
                we(
                    "The Haber process",
                    "Describe how ammonia is manufactured in the Haber process and state the conditions used.",
                    listOf(
                        "Nitrogen is obtained from the air and hydrogen is obtained from natural gas.",
                        "The gases are mixed in the ratio of one volume of nitrogen to three volumes of hydrogen.",
                        "The mixture is passed over an iron catalyst at about 450 °C under high pressure of about 200 atmospheres.",
                        "The reaction is reversible, so unconverted gases are recycled and the ammonia formed is cooled and removed."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the chemical industry only makes harmful substances; it also makes fertilizers, medicines and soap.",
                "Believing the reactions go to completion; the Haber and Contact reactions are reversible."
            ),
            examTips = listOf(
                "Give the equation, catalyst and conditions when describing an industrial process.",
                "State that nitrogen comes from the air and hydrogen from natural gas in the Haber process."
            ),
            practice = listOf(
                pq("The Haber process is used to manufacture", listOf("ammonia", "sulphuric acid", "quicklime", "oxygen"), 0, "The Haber process combines nitrogen and hydrogen to make ammonia."),
                pq("The raw materials for the Haber process are nitrogen and", listOf("oxygen", "hydrogen", "chlorine", "sulphur"), 1, "Ammonia is made from nitrogen and hydrogen."),
                pq("The Contact process is used to make", listOf("ammonia", "cement", "soap", "sulphuric acid"), 3, "The Contact process manufactures sulphuric acid from sulphur."),
                pq("In the Haber process, the catalyst used is", listOf("platinum", "vanadium(V) oxide", "iron", "nickel"), 2, "Iron is the catalyst in the Haber process.")
            ),
            introduction = "Chemical industries change cheap raw materials into valuable products such as fertilizers, fuels, medicines and plastics. Two of the most important processes are the Haber process for ammonia and the Contact process for sulphuric acid.",
            detailedExplanation = "A chemical industry uses chemical reactions to turn naturally occurring raw materials into products that society needs, such as fertilizers, detergents, plastics and drugs. A raw material is the starting substance for a process, and many industries are built near their raw materials or near cheap energy to reduce costs. In the Haber process, nitrogen from the air is combined with hydrogen from natural gas to make ammonia, which is used mainly for fertilizers. The reaction N₂ + 3H₂ ⇌ 2NH₃ is reversible, so an iron catalyst, a temperature of about 450 °C and a high pressure of about 200 atmospheres are used to obtain a good yield, and unreacted gases are recycled. In the Contact process, sulphur is burned to give sulphur dioxide, which is then oxidised to sulphur trioxide over a vanadium(V) oxide catalyst; the trioxide is dissolved in concentrated sulphuric acid to form more sulphuric acid. Sulphuric acid is one of the most widely used industrial chemicals, employed in fertilizers, batteries and cleaning metals."
        ),

        "SS1|Third Term|Fertilizers and Plastics" to LessonTemplate(
            subtopics = listOf("Plant nutrients", "Types of fertilizers", "Meaning of a polymer", "Addition and condensation polymers"),
            objectives = listOf(
                "State the nutrients plants need",
                "Classify fertilizers as nitrogenous, phosphatic or potassic",
                "Define a polymer and a monomer",
                "Distinguish addition from condensation polymerisation"
            ),
            definitions = listOf(
                "Fertilizer" to "A substance added to soil to supply the nutrients that plants need for healthy growth.",
                "NPK fertilizer" to "A fertilizer that supplies the three important elements nitrogen, phosphorus and potassium.",
                "Polymer" to "A large molecule made by joining together many small molecules.",
                "Monomer" to "A small molecule that can join with others to form a polymer."
            ),
            formulas = listOf(
                "Polymerisation of ethene" to "n C₂H₄ → (C₂H₄)ₙ"
            ),
            workedExamples = listOf(
                we(
                    "Forming an addition polymer",
                    "Explain how ethene forms the polymer polythene.",
                    listOf(
                        "Ethene, C₂H₄, is an unsaturated molecule containing a carbon-carbon double bond.",
                        "Under the right conditions the double bonds open and many ethene molecules join together.",
                        "No atoms are lost during this joining, so the process is addition polymerisation.",
                        "The repeating unit is C₂H₄ and the product is polythene, used for bags and bottles."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking fertilizer is plant food; plants make their own food, and fertilizers only supply mineral nutrients.",
                "Believing plastics are natural materials; most plastics are synthetic polymers made from petroleum products."
            ),
            examTips = listOf(
                "Name the three elements in NPK fertilizers: nitrogen, phosphorus and potassium.",
                "State whether a polymer is formed by addition (no atoms lost) or condensation (a small molecule is lost)."
            ),
            practice = listOf(
                pq("Which element is supplied to plants by a nitrogenous fertilizer?", listOf("Iron", "Nitrogen", "Iodine", "Silicon"), 1, "A nitrogenous fertilizer, such as ammonium sulphate, supplies nitrogen."),
                pq("A large molecule made from many small repeating units is called a", listOf("monomer", "fraction", "polymer", "catalyst"), 2, "Many monomers join to form one large polymer molecule."),
                pq("The small molecules that join to form a polymer are called", listOf("monomers", "dimers", "isomers", "allotropes"), 0, "Monomers are the small building units of a polymer."),
                pq("The addition polymerisation of ethene gives", listOf("polystyrene", "polythene", "PVC", "nylon"), 1, "Ethene monomers join to give polythene.")
            ),
            introduction = "To grow well, plants need nutrients that soil may not supply in sufficient amounts, so farmers add fertilizers. Plastics, on the other hand, are polymers made from the products of the petroleum industry.",
            detailedExplanation = "Plants need several mineral nutrients, and the three most important are nitrogen, phosphorus and potassium, often remembered as NPK. A fertilizer supplies these nutrients, and fertilizers are classified as nitrogenous, phosphatic or potassic according to the main element they provide: nitrogen encourages leafy growth, phosphorus helps roots and flowers, and potassium promotes healthy fruit. Overuse of fertilizers is harmful, because the excess can wash into rivers and cause pollution. Plastics belong to a different part of the chemical industry and are examples of polymers, which are very large molecules built from many small molecules called monomers. In addition polymerisation the monomers contain double bonds and join together without losing any atoms, as when ethene forms polythene; in condensation polymerisation a small molecule such as water is lost as the monomers link, as in nylon. Because most plastics are not easily broken down by living things, they persist in the environment and must be disposed of carefully."
        ),

        "SS1|Third Term|Metallurgy" to LessonTemplate(
            subtopics = listOf("Occurrence of metals and ores", "Concentration of the ore", "Extraction by reduction and electrolysis", "Purification of metals"),
            objectives = listOf(
                "Define metallurgy and an ore",
                "Explain the meaning of gangue and concentration",
                "Describe how metals are extracted by reduction and by electrolysis",
                "State why metals need purifying"
            ),
            definitions = listOf(
                "Metallurgy" to "The science and technology of extracting metals from their ores and preparing them for use.",
                "Ore" to "A naturally occurring mineral from which a metal can be extracted profitably.",
                "Gangue" to "The unwanted earthy material mixed with an ore.",
                "Roasting" to "The heating of an ore strongly in air to convert it into an oxide."
            ),
            formulas = listOf(
                "Reduction of iron(III) oxide" to "Fe₂O₃ + 3CO → 2Fe + 3CO₂",
                "Decomposition of quicklime in the furnace" to "CaCO₃ → CaO + CO₂"
            ),
            workedExamples = listOf(
                we(
                    "Extracting iron in the blast furnace",
                    "Explain how iron is extracted from its oxide ore in the blast furnace.",
                    listOf(
                        "Coke, limestone and the ore haematite are fed into the top of the blast furnace.",
                        "Coke burns in the hot air to give carbon(IV) oxide, which then reacts with more coke to form carbon(II) oxide.",
                        "The carbon(II) oxide reduces the iron(III) oxide: Fe₂O₃ + 3CO → 2Fe + 3CO₂.",
                        "Limestone breaks down to calcium oxide, which removes sandy impurities as molten slag, and the molten iron sinks to the bottom."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the most reactive metals are easiest to extract; very reactive metals such as sodium need electrolysis and are the hardest to extract.",
                "Believing ores are pure metals; an ore is a compound of the metal mixed with rocky material."
            ),
            examTips = listOf(
                "Link the method of extraction to reactivity: very reactive metals by electrolysis, less reactive ones by reduction with carbon.",
                "Write the balanced equation for the reduction step when asked about extraction from an oxide."
            ),
            practice = listOf(
                pq("The unwanted material mixed with an ore is called", listOf("flux", "slag", "gangue", "alloy"), 2, "Gangue is the earthy impurity that must be removed from an ore."),
                pq("Metals that are very reactive, such as sodium, are extracted by", listOf("heating with carbon", "electrolysis of their molten compounds", "roasting", "displacement by iron"), 1, "Very reactive metals cannot be displaced by carbon and must be obtained by electrolysis."),
                pq("An ore is a mineral from which a metal can be", listOf("extracted profitably", "removed only with acid", "used as fuel", "made into glass"), 0, "An ore contains enough of a metal compound to make extraction worthwhile."),
                pq("In the extraction of iron, the main reducing agent in the blast furnace is", listOf("oxygen", "limestone", "silica", "carbon(II) oxide"), 3, "Carbon(II) oxide, formed from coke, reduces the iron oxide to iron.")
            ),
            introduction = "Very few metals occur in nature in the free state; most are found combined with other elements in rocks. Metallurgy is the set of processes used to extract these metals and make them pure enough to use.",
            detailedExplanation = "Metallurgy is the extraction of metals from their ores and the preparation of the metals for use, and an ore is a mineral rich enough in a metal compound to be worked profitably. Most ores also contain unwanted earthy material called gangue, which must be removed by concentration before extraction. The method of extraction depends on the reactivity of the metal: very reactive metals such as sodium and aluminium are obtained by the electrolysis of their molten compounds, because they cannot be displaced from their compounds by carbon. Moderately reactive metals such as iron and zinc are extracted by reduction, often using carbon or carbon(II) oxide, as in the blast furnace where Fe₂O₃ + 3CO → 2Fe + 3CO₂. The raw metal obtained is often impure, so it is purified, for example by electrolysis, to improve its properties for uses such as wiring and construction. Choosing the correct method is therefore a matter of matching the process to the position of the metal in the reactivity series."
        ),

        "SS1|Third Term|Revision and Examination" to LessonTemplate(
            subtopics = listOf("Revising third term topics", "Carbon and hydrocarbons", "Metals, air and industry", "Examination technique"),
            objectives = listOf(
                "Recall the main facts about carbon and hydrocarbons",
                "Apply equations learnt during the term",
                "Interpret data on air, metals and industry",
                "Present clear answers under examination conditions"
            ),
            definitions = listOf(
                "Allotropy" to "The existence of an element in two or more structural forms in the same physical state.",
                "Hydrocarbon" to "A compound containing only carbon and hydrogen.",
                "Ore" to "A mineral from which a metal can be extracted profitably.",
                "Alloy" to "A mixture of a metal with one or more other elements to improve its properties."
            ),
            formulas = listOf(
                "Combustion of methane" to "CH₄ + 2O₂ → CO₂ + 2H₂O",
                "General formula of alkanes" to "CₙH₂ₙ₊₂",
                "Reduction of an oxide ore" to "Fe₂O₃ + 3CO → 2Fe + 3CO₂"
            ),
            workedExamples = listOf(
                we(
                    "Using an equation in a combustion question",
                    "Methane burns completely in oxygen. Write the balanced equation and state the products.",
                    listOf(
                        "Write the word equation: methane + oxygen → carbon(IV) oxide + water.",
                        "Balance the carbon and hydrogen atoms: CH₄ + 2O₂ → CO₂ + 2H₂O.",
                        "Check the oxygen atoms: four on each side, so the equation is balanced.",
                        "The products are carbon(IV) oxide and water."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking revision means only rereading notes; answering practice questions is far more effective.",
                "Believing the balanced equation is optional, when equations carry marks in the examination."
            ),
            examTips = listOf(
                "Learn the general formulae and the main industrial equations exactly.",
                "Balance equations by counting atoms and always convert units before calculating."
            ),
            practice = listOf(
                pq("A saturated hydrocarbon has", listOf("a double bond", "only single bonds", "a triple bond", "a ring only"), 1, "In a saturated hydrocarbon all the carbon-carbon bonds are single."),
                pq("The general formula CₙH₂ₙ₊₂ represents the", listOf("alkanes", "alkenes", "alkynes", "alcohols"), 0, "The alkanes are the saturated hydrocarbons with formula CₙH₂ₙ₊₂."),
                pq("The two main elements in air are", listOf("oxygen and carbon dioxide", "oxygen and hydrogen", "nitrogen and oxygen", "nitrogen and carbon dioxide"), 2, "Air is about 78% nitrogen and 21% oxygen by volume."),
                pq("Metals are generally good conductors of electricity because they have", listOf("covalent bonds", "no electrons", "strong ions", "delocalised electrons"), 3, "Freely moving delocalised electrons allow metals to conduct electricity.")
            ),
            introduction = "The third term brings together carbon, hydrocarbons, metals, air and industry. Revision links these topics and prepares you to answer questions accurately within the time allowed.",
            detailedExplanation = "Revision works best when it is active, so summarise each topic in your own words and then test yourself with practice questions. For this term you should be able to describe the allotropes of carbon, write the general formulae of alkanes and alkenes, name the fractions of crude oil, and explain how metals are extracted and how fertilizers and plastics are made. Equations, definitions and industrial conditions are commonly examined, so learn them precisely, including units and conditions. In the examination, read the whole paper first, attempt the questions you find easiest, and always show your working, because method marks are awarded even when the final figure is wrong. Label any diagrams, balance every equation by counting atoms, and convert units before calculating. If time remains, check your answers, since careless slips cost many marks."
        ),

        "SS1|Third Term|Alkanes and Alkenes: Introductory Comparison" to LessonTemplate(
            subtopics = listOf("General formulae and structure", "Physical properties", "Chemical reactions", "Test to distinguish alkanes from alkenes"),
            objectives = listOf(
                "State the general formulae of alkanes and alkenes",
                "Compare the structures of a simple alkane and alkene",
                "Distinguish substitution from addition reactions",
                "Describe the test that tells alkanes from alkenes"
            ),
            definitions = listOf(
                "Alkane" to "A saturated hydrocarbon with the general formula CₙH₂ₙ₊₂.",
                "Alkene" to "An unsaturated hydrocarbon containing a carbon-carbon double bond, with the general formula CₙH₂ₙ.",
                "Substitution reaction" to "A reaction in which an atom or group in a molecule is replaced by another atom or group.",
                "Addition reaction" to "A reaction in which atoms add across a double or triple bond without any atoms being removed."
            ),
            formulas = listOf(
                "Combustion of methane" to "CH₄ + 2O₂ → CO₂ + 2H₂O",
                "Addition of bromine to ethene" to "C₂H₄ + Br₂ → C₂H₄Br₂"
            ),
            workedExamples = listOf(
                we(
                    "Distinguishing an alkane from an alkene",
                    "Two colourless gases are supplied, one an alkane and the other an alkene. Describe a simple test to tell them apart.",
                    listOf(
                        "Add a few drops of bromine water to each gas in turn and shake.",
                        "The alkene adds the bromine across its double bond and the bromine water is decolourised.",
                        "The alkane has no double bond, so it does not react and the bromine water stays orange.",
                        "Decolourisation therefore shows that the gas is an alkene."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking alkenes are just alkanes with more carbon; the key difference is the presence of a double bond.",
                "Believing bromine water is decolourised by alkanes; only unsaturated compounds like alkenes react."
            ),
            examTips = listOf(
                "Use the bromine water test and say the alkene decolourises it while the alkane does not.",
                "Quote the general formulae to justify whether a compound is an alkane or an alkene."
            ),
            practice = listOf(
                pq("Alkenes have the general formula", listOf("CₙH₂ₙ", "CₙH₂ₙ₊₂", "CₙH₂ₙ₋₂", "CₙHₙ"), 0, "Alkenes contain one double bond and have the general formula CₙH₂ₙ."),
                pq("The decolourisation of bromine water is a test for", listOf("alkanes", "water", "acids", "alkenes"), 3, "Alkenes decolourise bromine water by addition across the double bond."),
                pq("The reaction of methane with chlorine in sunlight is an example of", listOf("addition", "substitution", "polymerisation", "neutralisation"), 1, "Alkanes undergo substitution, in which hydrogen atoms are replaced by chlorine."),
                pq("The addition of hydrogen to ethene gives", listOf("ethanol", "ethyne", "ethane", "methane"), 2, "Ethene, C₂H₄, adds hydrogen to become the saturated alkane ethane, C₂H₆.")
            ),
            introduction = "Alkanes and alkenes are two families of hydrocarbons that behave in very different ways. Comparing them shows how a single double bond changes both the structure and the chemistry of a compound.",
            detailedExplanation = "Alkanes are saturated hydrocarbons, with the general formula CₙH₂ₙ₊₂, in which every carbon-carbon bond is single, so the molecule holds as much hydrogen as possible. Alkenes are unsaturated hydrocarbons, with the general formula CₙH₂ₙ, each containing a carbon-carbon double bond and therefore fewer hydrogen atoms. Because of this double bond alkenes are more reactive, and their characteristic reaction is addition, in which atoms add across the double bond without anything being removed, for example C₂H₄ + Br₂ → C₂H₄Br₂. Alkanes, by contrast, are relatively unreactive and mainly undergo substitution, in which an atom such as hydrogen is replaced, as when chlorine reacts with methane in sunlight. Both families burn readily in air, giving carbon(IV) oxide and water when there is plenty of oxygen. The difference in reactivity gives a simple laboratory test: bromine water is decolourised by an alkene but not by an alkane."
        ),

        "SS1|Third Term|Air Composition and Pollution" to LessonTemplate(
            subtopics = listOf("Composition of air", "Separation of air into its gases", "Air pollutants", "The greenhouse effect and acid rain"),
            objectives = listOf(
                "State the composition of air by volume",
                "Describe how air is separated into its component gases",
                "Identify the common air pollutants and their sources",
                "Explain the greenhouse effect and acid rain"
            ),
            definitions = listOf(
                "Air" to "A mixture of gases, mainly nitrogen and oxygen, that surrounds the Earth.",
                "Air pollutant" to "A harmful substance released into the air that can damage health or the environment.",
                "Greenhouse effect" to "The warming of the Earth as certain gases trap some of the heat radiated from its surface.",
                "Acid rain" to "Rain that is more acidic than normal because it contains dissolved gases such as sulphur dioxide."
            ),
            formulas = listOf(
                "Formation of a pollutant" to "S + O₂ → SO₂",
                "Rusting of iron" to "4Fe + 3O₂ → 2Fe₂O₃"
            ),
            workedExamples = listOf(
                we(
                    "Separating air into its gases",
                    "Describe how oxygen and nitrogen are obtained from air.",
                    listOf(
                        "Air is first filtered to remove dust and carbon(IV) oxide is removed by passing it through a suitable absorbent.",
                        "The remaining air is compressed and cooled until it becomes a liquid.",
                        "The liquid air is then allowed to warm slowly in a fractionating column.",
                        "Nitrogen, which boils at the lower temperature, distils off first, and oxygen is collected afterwards."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking air is a compound; it is a mixture whose components can be separated by physical means.",
                "Believing carbon(IV) oxide is the only greenhouse gas; methane and water vapour also trap heat."
            ),
            examTips = listOf(
                "Quote the approximate composition of air: about 78% nitrogen, 21% oxygen and small amounts of other gases.",
                "For each pollutant name its source and one harmful effect."
            ),
            practice = listOf(
                pq("The most abundant gas in air is", listOf("oxygen", "carbon dioxide", "nitrogen", "argon"), 2, "Nitrogen makes up about 78% of air by volume."),
                pq("The percentage of oxygen in air is about", listOf("78%", "21%", "0.03%", "50%"), 1, "Oxygen forms about 21% of air by volume."),
                pq("Which gas is mainly responsible for acid rain?", listOf("oxygen", "nitrogen", "methane", "sulphur dioxide"), 3, "Sulphur dioxide dissolves in rain to form an acidic solution."),
                pq("Air is best described as", listOf("a mixture of gases", "a compound", "a single element", "a pure substance"), 0, "Air is a mixture of gases that can be separated by physical means.")
            ),
            introduction = "The atmosphere is a mixture of gases that supports life and protects the Earth. Understanding its composition helps us see how human activities pollute it and how that pollution can be controlled.",
            detailedExplanation = "Air is a mixture of gases, and by volume it contains about 78% nitrogen, 21% oxygen and small amounts of argon, carbon(IV) oxide and other gases. Because it is a mixture, its components can be separated by fractional distillation of liquid air, in which nitrogen distils off before oxygen. Carbon(IV) oxide and water vapour occur in small but important amounts, since they are needed for photosynthesis and take part in the water cycle. Human activities release pollutants such as sulphur dioxide from burning fossil fuels, oxides of nitrogen from engines, carbon(II) oxide from incomplete combustion and smoke particles into the air. Sulphur dioxide and oxides of nitrogen dissolve in rainwater to cause acid rain, which damages buildings, soils and plants. Carbon(IV) oxide and methane are greenhouse gases, and their rising levels trap more heat and contribute to global warming, so cleaner fuels and pollution controls are essential."
        ),

        "SS1|Third Term|Metals and Non-metals: Properties" to LessonTemplate(
            subtopics = listOf("Physical properties of metals", "Physical properties of non-metals", "Comparing metals and non-metals", "Relating properties to uses"),
            objectives = listOf(
                "State the general physical properties of metals",
                "State the general physical properties of non-metals",
                "Compare metals with non-metals",
                "Relate the properties of a material to its use"
            ),
            definitions = listOf(
                "Metal" to "An element that is generally shiny, malleable, ductile and a good conductor of heat and electricity.",
                "Non-metal" to "An element that is generally dull, brittle and a poor conductor of heat and electricity.",
                "Malleable" to "Able to be beaten or rolled into thin sheets without breaking.",
                "Ductile" to "Able to be drawn out into thin wires."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Relating property to use",
                    "Explain why copper is used for electrical wiring while sulphur is not.",
                    listOf(
                        "Copper is a metal with delocalised electrons, so it conducts electricity well.",
                        "Copper is also ductile, so it can be drawn into the long thin wires needed in circuits.",
                        "Sulphur is a non-metal and is a poor conductor of electricity.",
                        "Because it cannot carry a current, sulphur is unsuitable for wiring."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking all metals are solid; mercury is a metal that is liquid at room temperature.",
                "Believing every shiny substance is a metal; iodine and graphite are shiny but are not metals."
            ),
            examTips = listOf(
                "Learn the property words malleable, ductile, sonorous and brittle precisely.",
                "When explaining a use, name the property that makes the material suitable."
            ),
            practice = listOf(
                pq("Which property is NOT typical of metals?", listOf("malleability", "ductility", "good conduction of heat", "brittleness"), 3, "Metals are usually malleable and ductile, not brittle."),
                pq("The ability of a metal to be beaten into thin sheets is called", listOf("malleability", "ductility", "sonority", "brittleness"), 0, "Malleability is the property of being hammered into thin sheets."),
                pq("Which of these is a non-metal?", listOf("copper", "iron", "sulphur", "aluminium"), 2, "Sulphur is a non-metal, while the others are metals."),
                pq("Non-metals are generally", listOf("good conductors of heat", "poor conductors of heat and electricity", "malleable", "ductile"), 1, "Non-metals are usually poor conductors, except graphite.")
            ),
            introduction = "The elements can be broadly divided into metals and non-metals, and each group has a set of typical physical properties. These properties explain why metals and non-metals are used for such different purposes.",
            detailedExplanation = "Metals are elements that are generally shiny when freshly cut, malleable and ductile, and they are good conductors of heat and electricity because they contain delocalised electrons. They are usually strong, have high melting points, are sonorous and are solids at room temperature, with the exception of mercury. Non-metals are generally dull, brittle and poor conductors of heat and electricity, although graphite is a non-metal that conducts because of its delocalised electrons. These differences arise from the way the atoms are bonded: metals have a lattice of positive ions in a sea of delocalised electrons, while non-metals form small molecules or giant covalent structures. The properties directly decide the uses of each material, so metals are used for wires, cooking pans and structural beams, whereas non-metals such as oxygen, sulphur and plastics are used for quite different purposes. Knowing these typical properties makes it possible to predict how an unfamiliar element will behave."
        ),

        "SS1|Third Term|Recycling and Waste Management" to LessonTemplate(
            subtopics = listOf("Meaning of recycling", "Materials that can be recycled", "Methods of waste disposal", "Benefits and the three Rs"),
            objectives = listOf(
                "Define recycling and waste management",
                "Identify materials that can be recycled",
                "Describe safe methods of waste disposal",
                "Explain the benefits of the three Rs: reduce, reuse and recycle"
            ),
            definitions = listOf(
                "Recycling" to "The process of collecting and treating used materials so that they can be used again.",
                "Waste management" to "The collection, transport and disposal of waste materials in a safe and responsible way.",
                "Biodegradable" to "Able to be broken down naturally by the action of living organisms.",
                "Non-biodegradable" to "Not able to be broken down naturally by living organisms, as in most plastics."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Choosing a way to deal with waste",
                    "Explain how the rubbish from a household could be managed to reduce harm to the environment.",
                    listOf(
                        "Separate the waste into paper, glass, metals, plastics and food waste at source.",
                        "Send paper, glass, metals and plastics for recycling so the materials can be used again.",
                        "Compost the food and garden waste, since it is biodegradable and rots down naturally.",
                        "Reduce what is bought and reuse containers wherever possible, so less waste is produced in the first place."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking all waste should simply be buried; burying non-biodegradable waste causes lasting pollution.",
                "Believing biodegradable waste is harmless anywhere; it still needs proper disposal to avoid disease and smells."
            ),
            examTips = listOf(
                "Remember that reducing waste is even better than recycling it.",
                "Give a specific example when naming a recyclable, such as aluminium cans or glass bottles."
            ),
            practice = listOf(
                pq("Recycling means", listOf("burning waste", "treating used materials so they can be used again", "burying waste", "exporting waste"), 1, "Recycling collects and treats used materials so they can be reused."),
                pq("Which material is biodegradable?", listOf("polythene", "nylon", "paper", "PVC"), 2, "Paper is made from plant fibre and is broken down naturally, unlike most plastics."),
                pq("The best way to reduce waste is to", listOf("reduce, reuse and recycle", "burn everything", "bury everything", "throw waste in rivers"), 0, "Reducing what we use prevents waste from being produced at all."),
                pq("Which is a benefit of recycling?", listOf("it increases pollution", "it wastes energy", "it uses up more raw materials", "it conserves natural resources"), 3, "Recycling conserves raw materials and saves energy.")
            ),
            introduction = "Modern life produces a great deal of waste, and how we deal with it affects both health and the environment. Recycling and careful waste management help to conserve resources and reduce pollution.",
            detailedExplanation = "Waste management is the collection, transport and safe disposal of waste, while recycling is the collection and treatment of used materials so that they can be used again. Wastes are either biodegradable, such as food and paper, which are broken down naturally by living organisms, or non-biodegradable, such as most plastics, which persist for a very long time. Common methods of disposal include burying in landfill sites, burning in incinerators and composting, and each has advantages and drawbacks, since landfill uses land and incineration may release harmful fumes. Recycling saves raw materials and energy and reduces the amount of rubbish that must be buried, and materials such as glass, aluminium, paper and some plastics can readily be recycled. The three Rs describe the order of preference: reduce the amount of waste produced, reuse items wherever possible, and recycle what remains. Taken together, these practices protect the environment and make better use of the Earth's limited resources."
        )
    )
}
