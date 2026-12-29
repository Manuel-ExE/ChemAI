package com.chemai.learn.chem.content.curriculum

/**
 * The SS2 Second Term lessons, one entry per syllabus topic. Each key matches
 * the pattern "<LEVEL>|<Term>|<Title>" used by [TopicLessons]. Every lesson
 * carries its own subtopics, objectives, definitions, formulas, worked example,
 * misconceptions, exam tips, practice items and original introduction and
 * explanation, so no two lessons share a template.
 */
internal object TopicLessonsSS2T2 {

    val all: Map<String, LessonTemplate> = mapOf(

        "SS2|Second Term|Chemical Reactions and Rate" to LessonTemplate(
            subtopics = listOf("Types of chemical reactions", "Rate of a reaction", "Factors affecting reaction rate", "Measuring and comparing rates"),
            objectives = listOf(
                "Classify reactions as combination, decomposition, displacement and neutralisation",
                "Define the rate of a chemical reaction",
                "List the factors that affect the rate of a reaction",
                "Explain how changing a condition alters the reaction rate"
            ),
            definitions = listOf(
                "Chemical reaction" to "A change in which reactants are converted into one or more new substances.",
                "Rate of reaction" to "The change in concentration of a reactant or product per unit time.",
                "Catalyst" to "A substance that increases the rate of a reaction without being used up.",
                "Reversible reaction" to "A reaction in which the products can react together to re-form the reactants."
            ),
            formulas = listOf(
                "Rate of reaction" to "Rate = change in concentration ÷ time taken",
                "Main factors" to "Temperature, concentration, surface area, pressure and catalyst"
            ),
            workedExamples = listOf(
                we(
                    "Why powdered calcium carbonate reacts faster",
                    "Explain why the same mass of calcium carbonate reacts faster with dilute hydrochloric acid when it is powdered than when it is a single large lump.",
                    listOf(
                        "A reaction happens only where acid particles meet the surface of the solid.",
                        "Powdering exposes a much larger surface area than a single lump of the same mass.",
                        "More surface means more frequent collisions between acid particles and the carbonate, so more reactions occur each second.",
                        "Therefore the powdered carbonate is used up faster and carbon dioxide is produced more quickly."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a catalyst is used up — a catalyst is recovered unchanged at the end of the reaction.",
                "Believing rate and yield mean the same thing; a catalyst changes how fast a reaction goes, not how much product is finally formed."
            ),
            examTips = listOf(
                "Use the phrase 'per unit time' whenever you define the rate of reaction.",
                "When explaining a rate change, always name the collision factor that is affected."
            ),
            practice = listOf(
                pq("The rate of a chemical reaction is best defined as the", listOf("total mass of product formed", "change in concentration of a reactant per unit time", "energy released during the reaction", "number of atoms in the reactants"), 1, "Rate measures how quickly concentration changes with time."),
                pq("Powdering a solid reactant increases the rate mainly by", listOf("lowering the activation energy", "increasing the surface area", "increasing the temperature", "adding a catalyst"), 1, "A larger surface area allows more frequent collisions."),
                pq("Which change would usually slow down a reaction between zinc and dilute acid?", listOf("Warming the acid", "Using zinc powder", "Cooling the mixture", "Using more concentrated acid"), 2, "Lowering the temperature reduces the frequency and energy of collisions.")
            ),
            introduction = "Reactions in the laboratory and in industry happen at very different speeds. Some, like the explosion of a fuel, are over in an instant, while others, like the rusting of iron, take years. Understanding what controls the rate of a reaction lets us speed up useful reactions and slow down harmful ones.",
            detailedExplanation = "A chemical reaction converts reactants into new substances, and some reactions are far faster than others. The rate of a reaction is the change in concentration of a reactant or product in a unit of time. Rates are compared by measuring how quickly a gas is given off, a colour changes or a mass is lost. Several factors control the rate: higher temperature, greater concentration, larger surface area, higher pressure for gases and the presence of a catalyst all speed a reaction up. Collision theory explains these effects by linking the rate to the number of successful particle collisions. Studying rates matters because industry needs reactions that are fast enough to be profitable."
        ),

        "SS2|Second Term|Collision Theory" to LessonTemplate(
            subtopics = listOf("Particles in motion", "Effective collisions", "Energy and orientation of collisions", "Using collision theory to explain rates"),
            objectives = listOf(
                "State the main ideas of the collision theory",
                "Explain what is meant by an effective collision",
                "Relate the rate of reaction to the frequency of effective collisions",
                "Use collision theory to explain the effect of temperature and concentration"
            ),
            definitions = listOf(
                "Collision theory" to "The idea that reacting particles must collide with sufficient energy and correct orientation before a reaction can occur.",
                "Effective collision" to "A collision that actually leads to a reaction because the particles have enough energy and the right orientation.",
                "Frequency of collisions" to "The number of collisions that occur per unit time.",
                "Orientation" to "The direction in which particles meet; only certain orientations allow new bonds to form."
            ),
            formulas = listOf(
                "Rate and collisions" to "Rate ∝ frequency of effective collisions",
                "Temperature effect" to "A 10 °C rise can roughly double the rate"
            ),
            workedExamples = listOf(
                we(
                    "Why heating speeds up a reaction",
                    "Use collision theory to explain why raising the temperature increases the rate of a reaction.",
                    listOf(
                        "Heating gives the particles more kinetic energy, so they move faster.",
                        "Faster particles collide more often, which raises the collision frequency.",
                        "Because they carry more energy, a greater fraction of the collisions now have energy above the activation energy.",
                        "More effective collisions occur each second, so the rate of reaction increases."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking every collision causes a reaction — most collisions are ineffective because the particles lack enough energy or the right orientation.",
                "Believing that increasing concentration changes the activation energy; it only increases the number of collisions, not their energy requirement."
            ),
            examTips = listOf(
                "Always link a rate change back to the number of effective collisions per second.",
                "Mention both energy and orientation when defining an effective collision."
            ),
            practice = listOf(
                pq("According to collision theory, a reaction occurs when particles collide with", listOf("any amount of energy", "sufficient energy and correct orientation", "only high concentration", "a catalyst present"), 1, "Both enough energy and the right orientation are needed for an effective collision."),
                pq("Increasing the concentration of a reactant increases the rate because it", listOf("lowers the activation energy", "increases the number of collisions per second", "raises the temperature", "changes the orientation of the particles"), 1, "More particles in a given volume means more frequent collisions."),
                pq("Most collisions between reacting particles do not lead to a reaction because the particles", listOf("are too heavy", "lack sufficient energy", "are electrically neutral", "always separate first"), 1, "Only collisions with energy above the activation energy are effective.")
            ),
            introduction = "Reactions do not happen simply because particles are near one another; the particles must meet in the right way with enough energy. Collision theory gives a simple picture of why some reactions are fast and others are slow. It explains the everyday effects of heating a mixture or making a solution more concentrated.",
            detailedExplanation = "Collision theory states that for a reaction to occur, reacting particles must collide. Not every collision is successful, however: the particles must meet with enough energy and in the correct orientation. A collision that leads to a reaction is called an effective collision, while the number of these occurring each second sets the reaction rate. Raising the temperature makes particles move faster, so they collide more often and with more energy, increasing the frequency of effective collisions. Increasing concentration or pressure also increases the number of collisions per second. This theory links the abstract idea of particles to the practical factors that speed up reactions."
        ),

        "SS2|Second Term|Activation Energy" to LessonTemplate(
            subtopics = listOf("Energy changes in reactions", "Energy profile diagrams", "The meaning of activation energy", "How catalysts lower activation energy"),
            objectives = listOf(
                "Define activation energy",
                "Draw and interpret a simple energy profile diagram",
                "Explain how a catalyst lowers the activation energy",
                "Relate the size of the activation energy to the rate of a reaction"
            ),
            definitions = listOf(
                "Activation energy" to "The minimum energy that colliding particles must have before a reaction can take place.",
                "Energy profile diagram" to "A graph showing how the energy of a reacting system changes from reactants to products.",
                "Activated complex" to "The unstable high-energy arrangement of atoms formed at the top of the energy barrier.",
                "Catalyst" to "A substance that provides an alternative pathway with a lower activation energy."
            ),
            formulas = listOf(
                "Activation energy" to "Ea = energy of activated complex − energy of reactants",
                "Catalysed reaction" to "Ea(catalysed) < Ea(uncatalysed)"
            ),
            workedExamples = listOf(
                we(
                    "Reading an energy profile diagram",
                    "A reaction has reactant energy 40 kJ, a peak of 150 kJ and product energy 20 kJ. State the activation energy and say whether the reaction is exothermic or endothermic.",
                    listOf(
                        "The activation energy is the energy needed to reach the peak from the reactants.",
                        "Ea = 150 − 40 = 110 kJ.",
                        "The products lie below the reactants (20 kJ below 40 kJ), so energy is released.",
                        "A reaction that releases energy is exothermic."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking activation energy is the energy released by a reaction; it is the energy that must be supplied to start it.",
                "Believing a catalyst is used up; it lowers the activation energy but is chemically unchanged at the end."
            ),
            examTips = listOf(
                "Label the axes of an energy profile as 'energy' and 'reaction coordinate' before plotting.",
                "Show the activation energy as the height from the reactants to the top of the curve."
            ),
            practice = listOf(
                pq("Activation energy is the minimum energy required to", listOf("form the products", "start a reaction", "melt a solid", "produce a catalyst"), 1, "It is the energy barrier the particles must overcome."),
                pq("A catalyst increases the rate of a reaction by", listOf("raising the activation energy", "lowering the activation energy", "increasing the temperature", "being used up in the reaction"), 1, "It offers a pathway with a lower energy barrier."),
                pq("If the products of a reaction have less energy than the reactants, the reaction is", listOf("endothermic", "exothermic", "neutral", "reversible"), 1, "Energy is released, so the reaction is exothermic.")
            ),
            introduction = "Even reactions that release a lot of energy often need a small push to get started. This push is called the activation energy, and it explains why a mixture of hydrogen and oxygen can sit unchanged until a spark sets it off. Understanding activation energy helps us explain both reaction rates and the action of catalysts.",
            detailedExplanation = "Every reaction must overcome an energy barrier called the activation energy before reactants can become products. On an energy profile diagram this barrier appears as the height a reaction must climb before it can descend to the products. Colliding particles only react if their combined energy is at least equal to the activation energy. A reaction with a low activation energy has many effective collisions and is therefore fast, while a high activation energy makes a reaction slow. Catalysts lower the activation energy by providing an alternative pathway, which speeds up the reaction without being consumed. Whether products end up higher or lower than the reactants then decides if the reaction is endothermic or exothermic."
        ),

        "SS2|Second Term|Sulphur and its Compounds" to LessonTemplate(
            subtopics = listOf("Occurrence and extraction of sulphur", "Allotropy of sulphur", "Properties and uses of sulphur", "Compounds of sulphur"),
            objectives = listOf(
                "State the natural sources of sulphur",
                "Describe the Frasch process for extracting sulphur",
                "Explain the allotropy of sulphur",
                "Describe the properties and uses of sulphur and its common compounds"
            ),
            definitions = listOf(
                "Allotropy" to "The existence of an element in two or more forms in the same physical state.",
                "Frasch process" to "A method of extracting sulphur from underground deposits using superheated water and compressed air.",
                "Rhombic sulphur" to "The stable yellow crystalline form of sulphur at room temperature.",
                "Monoclinic sulphur" to "The needle-like form of sulphur that is stable above 95.6 °C."
            ),
            formulas = listOf(
                "Burning of sulphur" to "S + O₂ → SO₂",
                "Preparation of hydrogen sulphide" to "FeS + 2HCl → FeCl₂ + H₂S"
            ),
            workedExamples = listOf(
                we(
                    "Testing the gases from sulphur compounds",
                    "Describe how you would test for the gas produced when dilute hydrochloric acid is added to iron(II) sulphide.",
                    listOf(
                        "The gas produced is hydrogen sulphide, H₂S.",
                        "It has a characteristic smell of rotten eggs.",
                        "It turns a piece of filter paper moistened with lead(II) ethanoate solution black.",
                        "This black stain is due to the formation of lead(II) sulphide, confirming the gas."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking rhombic and monoclinic sulphur differ in chemical composition; they are different crystal forms of the same element.",
                "Believing sulphur dissolves in water; sulphur is insoluble in water but dissolves in carbon disulphide."
            ),
            examTips = listOf(
                "Name the two crystalline forms of sulphur and the transition temperature 95.6 °C.",
                "State the equation when asked to show the preparation of any sulphur compound."
            ),
            practice = listOf(
                pq("The two solid allotropes of sulphur are", listOf("rhombic and monoclinic", "diamond and graphite", "white and red", "α and β nitrogen"), 0, "Sulphur exists as rhombic and monoclinic crystals."),
                pq("In the Frasch process, sulphur is brought to the surface using", listOf("dilute acid", "superheated water and compressed air", "electrolysis", "liquid air"), 1, "Hot water melts the sulphur and compressed air forces it up."),
                pq("The gas with the smell of rotten eggs given off by metal sulphides and acids is", listOf("sulphur dioxide", "hydrogen sulphide", "nitrogen", "hydrogen"), 1, "Metal sulphides with dilute acid give hydrogen sulphide, H₂S.")
            ),
            introduction = "Sulphur is a non-metal that has been known since ancient times and is found free in volcanic regions. It is extracted on a large scale and is the starting point for many important chemicals. Its compounds appear in everything from medicines to the manufacture of sulphuric acid.",
            detailedExplanation = "Sulphur occurs both free in volcanic areas and combined in sulphide ores such as iron(II) sulphide. Large underground deposits are mined by the Frasch process, in which superheated water melts the sulphur and compressed air lifts it to the surface. Sulphur shows allotropy, existing as rhombic and monoclinic crystals that differ only in the way their molecules are arranged. It is a yellow insoluble solid that burns with a blue flame to give sulphur dioxide. Its important compounds include hydrogen sulphide, a poisonous gas with the smell of rotten eggs, and sulphur dioxide, used in bleaching and as a preservative. These compounds also make sulphur important in the environment and in industry."
        ),

        "SS2|Second Term|Sulphuric Acid and Contact Process" to LessonTemplate(
            subtopics = listOf("The Contact process", "Stages and equations", "Properties of sulphuric acid", "Uses of sulphuric acid"),
            objectives = listOf(
                "Describe the Contact process for manufacturing sulphuric acid",
                "Write the equations for the stages of the Contact process",
                "State the conditions used in the Contact process",
                "List the uses of sulphuric acid"
            ),
            definitions = listOf(
                "Contact process" to "The industrial method of making sulphuric acid by oxidising sulphur dioxide to sulphur trioxide over a catalyst.",
                "Oleum" to "A solution of sulphur trioxide in concentrated sulphuric acid formed in the Contact process.",
                "Vanadium(V) oxide" to "The catalyst, V₂O₅, used to oxidise sulphur dioxide in the Contact process.",
                "Sulphuric acid" to "A strong dibasic acid widely used in industry and as a drying agent."
            ),
            formulas = listOf(
                "Stage 1" to "S + O₂ → SO₂",
                "Stage 2" to "2SO₂ + O₂ ⇌ 2SO₃",
                "Stage 3" to "SO₃ + H₂SO₄ → H₂S₂O₇",
                "Stage 4" to "H₂S₂O₇ + H₂O → 2H₂SO₄"
            ),
            workedExamples = listOf(
                we(
                    "Outline of the Contact process",
                    "Describe how sulphur is converted to sulphuric acid in the Contact process.",
                    listOf(
                        "Sulphur is burned in air to produce sulphur dioxide: S + O₂ → SO₂.",
                        "The sulphur dioxide is purified and passed with excess air over a vanadium(V) oxide catalyst at about 450 °C and 1–2 atm to form sulphur trioxide: 2SO₂ + O₂ ⇌ 2SO₃.",
                        "The sulphur trioxide is dissolved in concentrated sulphuric acid to form oleum: SO₃ + H₂SO₄ → H₂S₂O₇.",
                        "The oleum is diluted carefully with water to give concentrated sulphuric acid: H₂S₂O₇ + H₂O → 2H₂SO₄."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking sulphur trioxide is added directly to water; this produces a fine mist of acid, so it is absorbed in concentrated acid to form oleum first.",
                "Believing the reaction is not reversible; the oxidation of sulphur dioxide is a reversible reaction."
            ),
            examTips = listOf(
                "Quote the exact conditions: vanadium(V) oxide catalyst, about 450 °C, atmospheric to 2 atm.",
                "Balance the equation 2SO₂ + O₂ ⇌ 2SO₃ and show the state symbols where asked."
            ),
            practice = listOf(
                pq("The catalyst used in the Contact process is", listOf("iron", "vanadium(V) oxide", "platinum", "nickel"), 1, "V₂O₅ catalyses the oxidation of sulphur dioxide."),
                pq("In the Contact process, sulphur trioxide is first absorbed in", listOf("water", "concentrated sulphuric acid", "dilute acid", "sodium hydroxide solution"), 1, "It forms oleum, which is later diluted to acid."),
                pq("The approximate temperature used in the Contact process is", listOf("100 °C", "250 °C", "450 °C", "1000 °C"), 2, "About 450 °C gives a good rate and reasonable yield.")
            ),
            introduction = "Sulphuric acid is the most widely manufactured chemical in the world because so many industrial processes depend on it. It is produced by the Contact process, in which sulphur dioxide is oxidised to sulphur trioxide and then converted to the acid. Learning this process shows how chemistry balances rate, yield and cost in real manufacturing.",
            detailedExplanation = "The Contact process makes sulphuric acid in several linked stages. Sulphur is first burned in air to form sulphur dioxide. This gas, mixed with excess air, is passed over a vanadium(V) oxide catalyst at about 450 °C and a pressure of one to two atmospheres, where it is oxidised to sulphur trioxide in a reversible reaction. The sulphur trioxide is dissolved in concentrated sulphuric acid to form oleum rather than being added directly to water, which would create a dangerous mist. The oleum is then carefully diluted with water to give concentrated sulphuric acid. Sulphuric acid is a strong dibasic acid that can donate two protons, acts as a powerful drying agent and is used in making fertilisers, batteries, dyes and detergents."
        ),

        "SS2|Second Term|Nitrogen and its Compounds" to LessonTemplate(
            subtopics = listOf("Occurrence of nitrogen", "Properties of nitrogen", "Compounds of nitrogen", "Uses of nitrogen and its compounds"),
            objectives = listOf(
                "Describe the composition of air and the abundance of nitrogen",
                "State the physical and chemical properties of nitrogen",
                "Describe the laboratory preparation of nitrogen",
                "List the uses of nitrogen and its compounds"
            ),
            definitions = listOf(
                "Nitrogen" to "A colourless, odourless, diatomic gas that makes up about 78% of the atmosphere.",
                "Fixation of nitrogen" to "The conversion of atmospheric nitrogen into compounds that plants and industry can use.",
                "Ammonia" to "A colourless, pungent, alkaline gas formed when nitrogen combines with hydrogen.",
                "Triple bond" to "The strong bond in the N₂ molecule, which makes nitrogen gas very unreactive."
            ),
            formulas = listOf(
                "Nitrogen in air" to "About 78% by volume",
                "Nitrogen molecule" to "N ≡ N",
                "Laboratory preparation" to "NH₄NO₂ → N₂ + 2H₂O (on heating)"
            ),
            workedExamples = listOf(
                we(
                    "Preparing nitrogen in the laboratory",
                    "Explain how nitrogen is obtained by heating ammonium nitrite and why the gas is collected over water.",
                    listOf(
                        "Ammonium nitrite decomposes on heating: NH₄NO₂ → N₂ + 2H₂O.",
                        "The mixture is warmed gently and the colourless nitrogen gas is given off.",
                        "Nitrogen is only slightly soluble in water and is about the same density as air.",
                        "It is therefore collected over water, since it is neither very soluble nor denser or lighter enough for other methods."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking nitrogen is completely unreactive; it reacts under strong conditions or with certain bacteria because of its strong triple bond.",
                "Believing nitrogen supports combustion; it is used to provide an inert atmosphere because it does not burn or support burning."
            ),
            examTips = listOf(
                "Give the composition of air as roughly 78% nitrogen and 21% oxygen.",
                "Explain the unreactive nature of nitrogen using the strength of the N ≡ N triple bond."
            ),
            practice = listOf(
                pq("The percentage of nitrogen in the atmosphere by volume is about", listOf("21%", "78%", "0.03%", "50%"), 1, "Nitrogen makes up about 78% of air."),
                pq("Nitrogen is unreactive at room temperature mainly because of the", listOf("large size of its atom", "triple bond in the N₂ molecule", "colourless nature of the gas", "low density of the gas"), 1, "A very strong N ≡ N bond must be broken before nitrogen reacts."),
                pq("Which gas is used to provide an inert atmosphere during food packaging?", listOf("Oxygen", "Nitrogen", "Chlorine", "Hydrogen"), 1, "Unreactive nitrogen prevents oxidation and spoilage.")
            ),
            introduction = "Nitrogen makes up more than three-quarters of the air we breathe, yet it is surprisingly unreactive. Despite this, its compounds are essential to life as building blocks of proteins and to industry as fertilisers and explosives. Studying nitrogen links the air around us to the food we grow.",
            detailedExplanation = "Nitrogen is a colourless, odourless gas that forms about 78% of the atmosphere by volume. The N₂ molecule contains a very strong triple bond, which makes the gas unusually unreactive at room temperature. It is obtained in the laboratory by heating ammonium nitrite, a decomposition that gives nitrogen and water. Nitrogen can be fixed, that is converted into useful compounds, either industrially or by certain bacteria in the soil. Its main compound, ammonia, is an alkaline gas made industrially from nitrogen and hydrogen. Nitrogen and its compounds are used in fertilisers, explosives, dyes and as an inert atmosphere in food packaging and many industrial processes."
        ),

        "SS2|Second Term|Renewable Energy and Recycling" to LessonTemplate(
            subtopics = listOf("Fossil fuels and their effects", "Renewable energy resources", "Advantages and disadvantages of renewables", "Recycling and waste management"),
            objectives = listOf(
                "Distinguish renewable from non-renewable energy sources",
                "Describe common renewable energy resources",
                "Explain the importance of recycling materials",
                "Outline the benefits and limitations of renewable energy"
            ),
            definitions = listOf(
                "Renewable resource" to "A natural resource that can be replaced or replenished as it is used.",
                "Non-renewable resource" to "A natural resource that exists in fixed amounts and cannot be replaced quickly.",
                "Recycling" to "The process of collecting and reprocessing used materials into new products.",
                "Renewable energy" to "Energy from sources that are naturally replenished, such as sunlight, wind and moving water."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Choosing an energy source for a village",
                    "A remote village needs electricity. Suggest a suitable renewable source and justify your choice.",
                    listOf(
                        "Identify renewable sources that suit the area, such as solar or small hydro power.",
                        "Solar panels are suitable where there is plenty of sunshine and no existing grid.",
                        "They produce electricity without burning fuel and need little maintenance.",
                        "The main limitation is that output is low at night or on cloudy days, so storage or a backup is needed."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking renewable energy has no drawbacks; many renewables are intermittent and may need storage or backup.",
                "Believing recycling merely reduces waste; it also saves energy and conserves raw materials."
            ),
            examTips = listOf(
                "Define renewable and non-renewable clearly and give at least two examples of each.",
                "When discussing renewables, mention both a benefit and a limitation to gain full marks."
            ),
            practice = listOf(
                pq("Which of the following is a renewable energy source?", listOf("Coal", "Petroleum", "Wind", "Natural gas"), 2, "Wind is naturally replenished and does not run out."),
                pq("A major advantage of recycling metals is that it", listOf("increases mining", "saves energy and raw materials", "produces more waste", "creates new fossil fuels"), 1, "Recycling conserves resources and uses less energy."),
                pq("One limitation of solar energy is that it", listOf("produces toxic gas", "is unavailable at night", "uses up coal", "cannot be stored at all"), 1, "Solar output drops when there is no sunlight.")
            ),
            introduction = "The energy we use and the waste we produce have a huge effect on the environment. Fossil fuels are running out and add carbon dioxide to the air, while many everyday materials can be reused instead of thrown away. Understanding renewable energy and recycling helps us make choices that protect the planet.",
            detailedExplanation = "Energy resources are divided into renewable and non-renewable sources. Fossil fuels such as coal, petroleum and natural gas are non-renewable: they formed over millions of years and exist in fixed amounts, and burning them releases carbon dioxide and pollutants. Renewable energy comes from sources that are naturally replenished, including sunlight, wind, moving water, tides and biomass. These sources are cleaner but often intermittent, so storage or backup supply may be needed. Recycling is another way to protect resources: reusing materials such as paper, glass, metals and plastics saves energy and reduces the amount of raw material mined or refined. Together, renewable energy and recycling reduce pollution and help ensure that resources remain available for the future."
        ),

        "SS2|Second Term|Industrial Chemistry" to LessonTemplate(
            subtopics = listOf("Raw materials in industry", "Choosing an industrial process", "Role of catalysts and conditions", "Environmental and economic considerations"),
            objectives = listOf(
                "Describe the role of industrial chemistry in society",
                "Outline the factors that determine the choice of an industrial process",
                "Explain the importance of catalysts in industry",
                "Discuss environmental and economic considerations in industrial chemistry"
            ),
            definitions = listOf(
                "Industrial chemistry" to "The large-scale application of chemistry to make useful products from raw materials.",
                "Raw material" to "A naturally occurring substance used as the starting point in an industrial process.",
                "Yield" to "The amount of useful product actually obtained from a process.",
                "By-product" to "A secondary substance unavoidably produced alongside the main product."
            ),
            formulas = listOf(
                "Percentage yield" to "Yield % = (actual yield ÷ theoretical yield) × 100",
                "Atom economy idea" to "Higher yield means less waste"
            ),
            workedExamples = listOf(
                we(
                    "Calculating percentage yield",
                    "A process should make 50 g of product but actually produces 40 g. Calculate the percentage yield.",
                    listOf(
                        "Percentage yield compares actual yield with theoretical yield.",
                        "Yield % = (actual ÷ theoretical) × 100.",
                        "Yield % = (40 ÷ 50) × 100 = 80%.",
                        "So the process gives 80% of the amount expected."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking catalysts are only useful in the laboratory; they are vital in industry because they save energy and increase yield.",
                "Believing a higher yield always justifies any cost; economic and environmental factors such as energy use must also be considered."
            ),
            examTips = listOf(
                "Name at least three factors that decide an industrial route: cost of raw materials, yield, rate and safety.",
                "Always show your working when calculating percentage yield."
            ),
            practice = listOf(
                pq("Industrial chemistry is best described as the", listOf("study of laboratory reactions only", "large-scale manufacture of useful products", "analysis of water samples", "extraction of metals from ores alone"), 1, "It applies chemistry on a large, industrial scale."),
                pq("Percentage yield is calculated as", listOf("(actual ÷ theoretical) × 100", "(theoretical ÷ actual) × 100", "actual − theoretical", "actual × theoretical"), 0, "Yield compares what is obtained with what is expected."),
                pq("An important reason catalysts are used in industry is that they", listOf("raise the temperature needed", "lower energy costs by speeding the reaction", "increase the cost of production", "are consumed as fuel"), 1, "Catalysts let reactions run at lower temperatures, saving energy.")
            ),
            introduction = "Industrial chemistry turns raw materials into the products we use every day, from fertilisers and fuels to plastics and medicines. On the factory scale, chemists must think about far more than the reaction itself. They balance yield, speed, cost, safety and the effect on the environment.",
            detailedExplanation = "Industrial chemistry applies chemical reactions on a large scale to produce useful substances from raw materials. When choosing a process, chemists consider the cost and availability of raw materials, the yield of the reaction, how fast it goes and the safety of the operation. Catalysts are widely used because they speed up reactions and allow them to run at lower temperatures, which saves energy and reduces cost. Factors such as temperature, pressure and concentration are carefully controlled to make the process efficient. Chemists also work to raise the percentage yield and reduce by-products and waste. Finally, they must protect the environment and the workforce by controlling pollution, treating waste and following safety rules."
        ),

        "SS2|Second Term|Revision and Examination" to LessonTemplate(
            subtopics = listOf("Key ideas from the term", "Interpreting command words", "Answering qualitative and calculation questions", "Effective revision technique"),
            objectives = listOf(
                "Recall the main ideas covered during the term",
                "Interpret common examination command words",
                "Plan answers to qualitative and calculation questions",
                "Apply good revision techniques before examinations"
            ),
            definitions = listOf(
                "Command word" to "A verb such as 'state', 'explain' or 'calculate' that tells you how to answer a question.",
                "Revision" to "The organised review of work already learnt in preparation for an examination.",
                "Mark scheme" to "The official list of expected points used by examiners to award marks.",
                "Diagnostic question" to "A question used to find gaps in your understanding before an examination."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Tackling a calculation question",
                    "A question asks you to 'Calculate the number of moles in 20 g of sodium hydroxide (NaOH)'. Show how to set out the answer.",
                    listOf(
                        "Read the command word 'Calculate' and write down the given data: mass = 20 g.",
                        "Work out the molar mass of NaOH: 23 + 16 + 1 = 40 g/mol.",
                        "Use the relation moles = mass ÷ molar mass.",
                        "Substitute: moles = 20 ÷ 40 = 0.5 mol, then state the answer with its unit."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a long answer always earns more marks; marks are given for the specific points in the mark scheme.",
                "Believing revision means only reading notes; active recall and practice questions are far more effective."
            ),
            examTips = listOf(
                "Underline the command word before you start so you answer at the right depth.",
                "Show all working in calculations and always give units with your final answer."
            ),
            practice = listOf(
                pq("The command word 'explain' in a question requires you to", listOf("give a single name", "give reasons for something", "draw a diagram only", "list numbers"), 1, "'Explain' asks for reasons, not just a name or description."),
                pq("The most effective way to prepare for a chemistry examination is to", listOf("read notes once the night before", "practise answering past-style questions", "memorise only formulas", "avoid topics you find hard"), 1, "Active practice with questions builds recall and skill."),
                pq("The number of moles in 20 g of NaOH (molar mass 40 g/mol) is", listOf("0.5 mol", "0.25 mol", "2 mol", "800 mol"), 0, "Moles = mass ÷ molar mass = 20 ÷ 40 = 0.5 mol.")
            ),
            introduction = "Revision is the work of turning what you have learnt into what you can use in an examination. Reading is not enough; you must check understanding, spot gaps and practise the kinds of question you will meet. This lesson brings the term's ideas together and shows how to answer questions well.",
            detailedExplanation = "Revision and examination technique are skills that can be practised like any other. Begin by reviewing the main ideas of the term: rates and collision theory, energy changes, the chemistry of sulphur and nitrogen, equilibrium and industrial processes, and environmental chemistry. When reading a question, underline the command word, because 'state', 'describe' and 'explain' demand answers at different depths. For calculations, write down the given data, choose the correct relation, substitute carefully and give the answer with its unit. Use active methods such as answering practice questions and explaining ideas aloud, rather than only re-reading notes. Finally, manage your time in the examination, answer the questions you know first and always show your working, since method marks are awarded even when the final figure is wrong."
        ),

        "SS2|Second Term|Equilibrium and Le Chatelier Principle" to LessonTemplate(
            subtopics = listOf("Reversible reactions", "Dynamic equilibrium", "Le Chatelier's principle", "Applying the principle to industry"),
            objectives = listOf(
                "Describe reversible reactions and dynamic equilibrium",
                "State Le Chatelier's principle",
                "Predict the effect of changing conditions on an equilibrium",
                "Apply Le Chatelier's principle to an industrial process"
            ),
            definitions = listOf(
                "Reversible reaction" to "A reaction in which the products can change back into the reactants.",
                "Dynamic equilibrium" to "A state in a reversible reaction where the forward and backward rates are equal and concentrations stay constant.",
                "Le Chatelier's principle" to "When a system at equilibrium is disturbed, the equilibrium shifts in the direction that opposes the change.",
                "Position of equilibrium" to "A measure of the relative amounts of reactants and products present at equilibrium."
            ),
            formulas = listOf(
                "General reversible reaction" to "A + B ⇌ C + D",
                "Equilibrium constant" to "Kc = [C][D] ÷ [A][B]"
            ),
            workedExamples = listOf(
                we(
                    "Effect of pressure on an equilibrium",
                    "For the equilibrium N₂(g) + 3H₂(g) ⇌ 2NH₃(g), predict the effect of increasing the pressure.",
                    listOf(
                        "Count the moles of gas on each side: 4 mol on the left and 2 mol on the right.",
                        "Increasing pressure favours the side with fewer gas molecules.",
                        "The right-hand side has fewer molecules (2 compared with 4).",
                        "So the equilibrium shifts to the right, producing more ammonia."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking that at equilibrium the reaction has stopped; both reactions continue at equal rates.",
                "Believing a catalyst changes the position of equilibrium; it only helps equilibrium be reached faster."
            ),
            examTips = listOf(
                "When predicting a shift, always compare the number of gas moles on each side.",
                "State that a catalyst speeds up attainment of equilibrium but does not change the final position."
            ),
            practice = listOf(
                pq("At dynamic equilibrium, the rates of the forward and backward reactions are", listOf("both zero", "equal", "always changing", "opposite in sign"), 1, "The two rates are equal, so concentrations stay constant."),
                pq("Le Chatelier's principle states that a system at equilibrium", listOf("always moves left", "opposes any change made to it", "stops reacting", "loses its reactants"), 1, "The equilibrium shifts to oppose the change."),
                pq("For the equilibrium N₂ + 3H₂ ⇌ 2NH₃, increasing the pressure shifts the equilibrium", listOf("to the left", "to the right", "nowhere", "both ways equally"), 1, "Higher pressure favours the side with fewer gas molecules, the right.")
            ),
            introduction = "Many reactions do not go to completion; the products can react to give back the reactants. When the two opposing reactions occur at the same rate, the system is at equilibrium. Le Chatelier's principle tells us how such a system responds when its conditions are changed.",
            detailedExplanation = "Some reactions are reversible, meaning the products can react together to re-form the reactants. When the forward and backward rates become equal, the system is in dynamic equilibrium: both reactions continue, but the concentrations of reactants and products no longer change. Le Chatelier's principle states that if a change is made to a system at equilibrium, the equilibrium shifts to oppose that change. Increasing the temperature favours the endothermic direction, while increasing the pressure favours the side with fewer gas molecules. Changing the concentration of a substance shifts the equilibrium away from the side that is increased. Catalysts speed up the approach to equilibrium but do not alter its position. These ideas guide the choice of conditions in large-scale processes such as the Haber and Contact processes."
        ),

        "SS2|Second Term|Collision Theory and Rate Graphs" to LessonTemplate(
            subtopics = listOf("Recording rate data", "Plotting rate graphs", "The gradient as the rate", "Interpreting the shape of a graph"),
            objectives = listOf(
                "Draw a concentration-time or volume-time graph for a reaction",
                "Determine the rate of reaction from the gradient of a graph",
                "Interpret the shape of a rate graph",
                "Explain why the gradient changes during a reaction"
            ),
            definitions = listOf(
                "Rate graph" to "A plot of the amount of a reactant or product against time for a reaction.",
                "Gradient" to "The slope of a graph; on a rate graph it gives the rate of reaction.",
                "Initial rate" to "The rate of reaction at the start, found from the gradient at time zero.",
                "Plateau" to "The flat part of a rate graph where the reaction is effectively complete."
            ),
            formulas = listOf(
                "Rate from a graph" to "Rate = gradient of the concentration-time graph",
                "Average rate" to "Average rate = total change in amount ÷ total time"
            ),
            workedExamples = listOf(
                we(
                    "Finding the initial rate",
                    "In a reaction, the volume of gas collected rises from 0 cm³ at 0 s to 60 cm³ at 30 s, and the graph is a straight line at the start. Find the initial rate.",
                    listOf(
                        "The initial rate is the gradient of the graph near time zero.",
                        "Gradient = change in volume ÷ change in time.",
                        "Gradient = (60 − 0) ÷ (30 − 0) = 2 cm³/s.",
                        "So the initial rate of gas production is 2 cm³ per second."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the rate is constant throughout; the gradient usually gets smaller as reactants are used up.",
                "Reading the height of the graph as the rate; it is the gradient, not the height, that gives the rate."
            ),
            examTips = listOf(
                "Always label the axes with quantity and unit, for example 'volume of gas / cm³'.",
                "For the initial rate, draw a tangent at time zero and find its gradient."
            ),
            practice = listOf(
                pq("On a concentration-time graph, the rate of reaction is given by the", listOf("height of the curve", "gradient of the curve", "area under the curve", "colour of the curve"), 1, "The gradient (slope) equals the rate."),
                pq("A rate graph usually becomes less steep as time goes on because", listOf("the temperature rises", "the reactants are used up", "a catalyst is added", "the product decomposes"), 1, "Fewer reactant particles mean fewer effective collisions, so the rate falls."),
                pq("If a graph of volume against time is a straight line from 0 cm³ in 10 s to 50 cm³ in 40 s, the rate is", listOf("1.67 cm³/s", "5 cm³/s", "2 cm³/s", "50 cm³/s"), 0, "The rate is the gradient of the volume-time graph. Gradient = (change in volume) ÷ (change in time) = (50 − 0) cm³ ÷ (40 − 10) s = 50 ÷ 30 ≈ 1.67 cm³/s.")
            ),
            introduction = "Graphs turn raw measurements into a clear picture of how fast a reaction proceeds. By plotting how much product forms against time, we can see the rate change from moment to moment. The slope of the graph is the key to reading the rate.",
            detailedExplanation = "A rate graph shows how the amount of a reactant or product changes with time. The steepness, or gradient, of the curve gives the rate of reaction at that instant. At the very start the gradient is usually steepest, and this value is called the initial rate. As the reaction proceeds the reactants are used up, collisions become less frequent and the gradient falls. When the graph becomes flat, the reaction is effectively complete and this plateau shows no further change. To find the rate at a particular time, a tangent is drawn and its gradient calculated. Plotting and reading such graphs allows rates under different conditions to be compared directly."
        ),

        "SS2|Second Term|Ammonia and the Haber Process" to LessonTemplate(
            subtopics = listOf("Uses of ammonia", "The Haber process", "Conditions used in the process", "Maximising the yield"),
            objectives = listOf(
                "Describe the Haber process for manufacturing ammonia",
                "Write the equation for the formation of ammonia",
                "State the conditions used in the Haber process",
                "Explain how conditions are chosen to give a good yield"
            ),
            definitions = listOf(
                "Haber process" to "The industrial manufacture of ammonia from nitrogen and hydrogen.",
                "Ammonia" to "A colourless, pungent, alkaline gas that is very soluble in water.",
                "Compromise conditions" to "Conditions chosen to balance yield, rate and cost in an industrial process.",
                "Reversible reaction" to "A reaction in which the products can react to re-form the reactants, as in the Haber process."
            ),
            formulas = listOf(
                "Haber reaction" to "N₂ + 3H₂ ⇌ 2NH₃ (exothermic)",
                "Conditions" to "About 450 °C and 200 atm with an iron catalyst"
            ),
            workedExamples = listOf(
                we(
                    "Why a compromise temperature is used",
                    "Explain why the Haber process is not run at the lowest possible temperature even though a low temperature favours the yield of ammonia.",
                    listOf(
                        "The forward reaction is exothermic, so a low temperature shifts the equilibrium to the right and increases the yield.",
                        "However, a very low temperature makes the reaction extremely slow.",
                        "Industry needs a good rate as well as a good yield.",
                        "A moderate temperature of about 450 °C is therefore chosen as a compromise, with a catalyst to speed the reaction."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the highest possible pressure is always used; very high pressures are costly and need stronger, more expensive equipment.",
                "Believing a catalyst increases the yield; it only helps equilibrium be reached faster."
            ),
            examTips = listOf(
                "Quote the conditions: about 450 °C, 200 atm and an iron catalyst.",
                "Explain that the temperature is a compromise between yield and rate."
            ),
            practice = listOf(
                pq("The catalyst used in the Haber process is", listOf("vanadium(V) oxide", "iron", "platinum", "nickel"), 1, "Finely divided iron catalyses the reaction."),
                pq("The equation for the formation of ammonia in the Haber process is", listOf("N₂ + 2H₂ ⇌ 2NH₃", "N₂ + 3H₂ ⇌ 2NH₃", "2N + 3H₂ → N₂H₃", "N₂ + H₂ → 2NH"), 1, "One nitrogen and three hydrogen molecules give two ammonia molecules."),
                pq("A high pressure is used in the Haber process because it", listOf("favours the side with fewer gas molecules", "lowers the activation energy", "increases the temperature", "is cheap to maintain"), 0, "There are fewer gas moles on the ammonia side, so pressure favours it.")
            ),
            introduction = "Ammonia is one of the most important industrial chemicals because it is the starting point for fertilisers. It is made from the two most common gases in the air, nitrogen and hydrogen, in the Haber process. This process is a classic example of balancing yield against rate to make manufacture profitable.",
            detailedExplanation = "Ammonia is manufactured by the Haber process, in which nitrogen from the air reacts with hydrogen, usually obtained from natural gas. The reaction N₂ + 3H₂ ⇌ 2NH₃ is reversible and exothermic, meaning it releases heat. A low temperature and a high pressure favour the forward reaction and so increase the yield of ammonia. However, a low temperature makes the reaction too slow, and very high pressures require expensive equipment, so compromise conditions of about 450 °C and 200 atmospheres are used. An iron catalyst is added to help the reaction reach equilibrium more quickly. The ammonia that forms is removed by cooling and liquefying it, which shifts the equilibrium further towards the product."
        ),

        "SS2|Second Term|Sulfur Dioxide and Environmental Effects" to LessonTemplate(
            subtopics = listOf("Formation of sulphur dioxide", "Acid rain", "Effects on the environment", "Control and prevention"),
            objectives = listOf(
                "Describe how sulphur dioxide enters the atmosphere",
                "Explain how acid rain is formed",
                "Outline the effects of acid rain on the environment",
                "State ways of reducing sulphur dioxide pollution"
            ),
            definitions = listOf(
                "Sulphur dioxide" to "A colourless, pungent, acidic gas released when sulphur or sulphur-containing fuels burn.",
                "Acid rain" to "Rain that is more acidic than normal because of dissolved gases such as sulphur dioxide and oxides of nitrogen.",
                "Flue gas desulphurisation" to "The removal of sulphur dioxide from waste gases before they are released.",
                "Corrosion" to "The slow damage of metals and building materials by chemical attack."
            ),
            formulas = listOf(
                "Formation" to "S + O₂ → SO₂",
                "Acid rain" to "SO₂ + H₂O → H₂SO₃, then oxidised to H₂SO₄",
                "Overall" to "2SO₂ + O₂ + 2H₂O → 2H₂SO₄"
            ),
            workedExamples = listOf(
                we(
                    "Tracing the path from coal to acid rain",
                    "Explain how burning sulphur-containing coal can lead to acid rain and harm to buildings.",
                    listOf(
                        "Sulphur in the coal burns in air: S + O₂ → SO₂.",
                        "The sulphur dioxide dissolves in rain and is oxidised to sulphuric acid.",
                        "This makes the rain more acidic than normal.",
                        "The acid rain corrodes limestone and metal structures and acidifies lakes and soil."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking only factories cause acid rain; burning sulphur-containing fuels in homes and vehicles also contributes.",
                "Believing normal rain is not acidic at all; even clean rain is slightly acidic because of dissolved carbon dioxide."
            ),
            examTips = listOf(
                "Give the two main gas families responsible for acid rain: sulphur dioxide and oxides of nitrogen.",
                "Name at least two control measures, such as using low-sulphur fuels and scrubbing waste gases."
            ),
            practice = listOf(
                pq("Sulphur dioxide is a major cause of acid rain because it", listOf("is a colourless gas", "dissolves to form an acid", "is combustible", "is a noble gas"), 1, "It dissolves in water and is oxidised to sulphuric acid."),
                pq("Which of these is an effect of acid rain?", listOf("Making lakes less acidic", "Corroding limestone buildings", "Cleaning metal surfaces", "Increasing soil nutrients"), 1, "The acid attacks limestone and metals."),
                pq("A method of reducing sulphur dioxide from factory waste gases is", listOf("adding more sulphur", "flue gas desulphurisation", "burning more coal", "releasing it higher up"), 1, "Scrubbing removes sulphur dioxide before release.")
            ),
            introduction = "Sulphur dioxide is produced whenever sulphur or sulphur-containing fuels are burned. Although useful in making sulphuric acid, in the atmosphere it is a serious pollutant. It dissolves in rain to make acid rain, which damages buildings, soils, lakes and living things.",
            detailedExplanation = "Sulphur dioxide is a colourless, pungent gas released mainly when coal, oil and metal sulphide ores are burned or roasted. In the atmosphere it dissolves in rainwater and is oxidised to sulphurous and then sulphuric acid, making the rain more acidic than normal. Acid rain corrodes limestone and metal structures, acidifies lakes and soils, harms plants and can damage aquatic life. Oxides of nitrogen from vehicles act in a similar way, so these gases are grouped together as causes of acid rain. Pollution can be reduced by using fuels with a low sulphur content, removing sulphur dioxide from waste gases by flue gas desulphurisation, and using cleaner sources of energy. Controlling sulphur dioxide is important because the effects of acid rain are widespread and long-lasting."
        )
    )
}
