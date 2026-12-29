package com.chemai.learn.chem.content.curriculum

/**
 * Topic-specific lessons for SS3 First Term, one entry per syllabus topic.
 * Keys follow the stable `"<LEVEL>|<Term>|<Title>"` form used by [TopicLessons].
 * Each entry carries its own subtopics, objectives, definitions, formulas,
 * worked examples, misconceptions, exam tips, practice items and original
 * introduction / explanation, so no two lessons are duplicated.
 */
internal object TopicLessonsSS3T1 {

    val all: Map<String, LessonTemplate> = mapOf(

        "SS3|First Term|Alkanoic Acids" to LessonTemplate(
            subtopics = listOf(
                "Structure and the carboxyl group",
                "Naming and general formula",
                "Physical properties of alkanoic acids",
                "Chemical reactions of alkanoic acids",
                "Preparation and everyday uses"
            ),
            objectives = listOf(
                "Describe the carboxyl group and the general formula of alkanoic acids",
                "Name alkanoic acids using the IUPAC system",
                "Write equations for the reactions of alkanoic acids with metals, bases and carbonates",
                "Explain why alkanoic acids are weaker than mineral acids"
            ),
            definitions = listOf(
                "Alkanoic acid" to "An organic acid with the general formula CnH2n+1COOH that contains the carboxyl group, COOH.",
                "Carboxyl group" to "The functional group COOH, made of a carbonyl group and a hydroxyl group joined to the same carbon.",
                "Fatty acid" to "A long-chain alkanoic acid obtained from fats and oils, such as stearic acid.",
                "Carboxylate salt" to "The salt formed when an alkanoic acid reacts with a base or carbonate, for example sodium ethanoate."
            ),
            formulas = listOf(
                "General formula" to "CnH2n+1COOH",
                "Ethanoic acid" to "CH₃COOH",
                "Acid + carbonate" to "acid + carbonate → salt + water + carbon dioxide",
                "Acid + base" to "acid + base → salt + water"
            ),
            workedExamples = listOf(
                we(
                    "Identifying the carboxyl group",
                    "A compound has the formula CH₃CH₂COOH. Name it and state the functional group present.",
                    listOf(
                        "Count the carbon atoms in the chain: three carbons, so the stem is 'prop'.",
                        "The COOH group is attached to carbon 1, so the acid is propanoic acid.",
                        "The functional group is the carboxyl group, −COOH.",
                        "The compound is therefore propanoic acid, an alkanoic acid."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking alkanoic acids are as strongly acidic as mineral acids — they ionise only partly in water.",
                "Confusing the OH in the carboxyl group with an alcohol OH; in COOH the hydroxyl is joined to a carbonyl carbon.",
                "Forgetting that alkanoic acids react with carbonates to release carbon dioxide."
            ),
            examTips = listOf(
                "Quote the general formula CnH2n+1COOH and point to the −COOH group in any structure.",
                "Name the salt using the 'anoate' ending, for example sodium ethanoate from ethanoic acid."
            ),
            practice = listOf(
                pq("The functional group present in alkanoic acids is", listOf("−OH", "−CHO", "−COOH", "−CO−"), 2, "Alkanoic acids contain the carboxyl group, −COOH."),
                pq("Ethanoic acid reacts with sodium carbonate to give a salt, water and", listOf("hydrogen", "carbon dioxide", "oxygen", "chlorine"), 1, "An acid with a carbonate releases carbon dioxide."),
                pq("The general formula of the alkanoic acids is", listOf("CnH2n+1COOH", "CnH2n+1OH", "CnH2n", "CnH2n+1CHO"), 0, "Alkanoic acids have the general formula CnH2n+1COOH."),
                pq("Compared with hydrochloric acid of the same concentration, ethanoic acid is", listOf("stronger", "equally strong", "weaker", "neutral"), 2, "Ethanoic acid ionises only partly, so it is weaker.")
            ),
            introduction = "The alkanoic acids are the organic acids that give vinegar its sour taste and also act as the starting point for many medicines, soaps and flavours. They all contain the carboxyl group, a small feature that shapes their whole chemistry.",
            detailedExplanation = "An alkanoic acid is a compound that carries the carboxyl group, −COOH, attached to a hydrocarbon chain. The general formula is CnH2n+1COOH, and the naming follows the IUPAC rule of taking the alkane stem and adding 'oic acid'. The lower members, such as methanoic and ethanoic acid, are sharp-smelling liquids that mix readily with water, while the long-chain fatty acids are waxy solids. The hydroxyl hydrogen of the carboxyl group is released as a hydrogen ion, which makes these compounds acidic, but because ionisation is only partial they are weak acids. They react with reactive metals to give a salt and hydrogen, with bases to give a salt and water, and with carbonates to give a salt, water and carbon dioxide. These reactions make alkanoic acids useful in making esters for perfumes and in preparing preservatives. Their partial ionisation also explains why their solutions have a higher pH than equally concentrated mineral acids."
        ),

        "SS3|First Term|Esters and Esterification" to LessonTemplate(
            subtopics = listOf(
                "The ester linkage and general structure",
                "The esterification reaction",
                "Naming simple esters",
                "Hydrolysis of esters",
                "Uses of esters"
            ),
            objectives = listOf(
                "Describe the formation of an ester from an alkanoic acid and an alkanol",
                "Name simple esters from their parent acid and alcohol",
                "Explain the hydrolysis of an ester",
                "State common uses of esters"
            ),
            definitions = listOf(
                "Ester" to "An organic compound formed when the OH of an acid is replaced by the OR group of an alcohol, giving a −COO− link.",
                "Esterification" to "The condensation reaction between an alkanoic acid and an alkanol to form an ester and water.",
                "Hydrolysis" to "The breakdown of an ester by water, or by an alkali, into an acid and an alcohol.",
                "Condensation reaction" to "A reaction in which two molecules join with the loss of a small molecule such as water."
            ),
            formulas = listOf(
                "General esterification" to "carboxylic acid + alkanol ⇌ ester + water",
                "Ethyl ethanoate" to "CH₃COOH + C₂H₅OH ⇌ CH₃COOC₂H₅ + H₂O",
                "Catalyst" to "a few drops of concentrated H₂SO₄"
            ),
            workedExamples = listOf(
                we(
                    "Making ethyl ethanoate",
                    "Write the equation for the esterification of ethanoic acid with ethanol and name the ester formed.",
                    listOf(
                        "The acid is ethanoic acid, CH₃COOH, and the alcohol is ethanol, C₂H₅OH.",
                        "The acid loses OH and the alcohol loses H, so water is eliminated.",
                        "The two join through the −COO− link to give CH₃COOC₂H₅.",
                        "The ester is named from the alcohol first and the acid second: ethyl ethanoate."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking water is a reactant — it is produced as a by-product when the ester forms.",
                "Confusing the alcohol part and acid part when naming an ester.",
                "Believing esters are acidic; they are neutral compounds with pleasant smells."
            ),
            examTips = listOf(
                "Name an ester as the alkyl group from the alcohol first, then the 'anoate' from the acid.",
                "Note the reversible arrow, ⇌, and the concentrated sulphuric acid catalyst in esterification."
            ),
            practice = listOf(
                pq("The linkage present in every ester is", listOf("−COO−", "−OH", "−NH₂", "−COOH"), 0, "Esters contain the ester link, −COO−."),
                pq("Esterification of ethanoic acid and ethanol produces", listOf("an acid and a base", "an ester and water", "an aldehyde and water", "an amine and hydrogen"), 1, "A carboxylic acid and an alcohol give an ester and water."),
                pq("The ester formed from methanol and ethanoic acid is", listOf("ethyl methanoate", "methyl ethanoate", "methyl methanoate", "ethyl ethanoate"), 1, "The methyl group comes from methanol and 'ethanoate' from ethanoic acid."),
                pq("Hydrolysis of an ester with dilute acid gives", listOf("an ester and water", "an acid and an alcohol", "an amine and an acid", "an alkene and water"), 1, "Hydrolysis reverses esterification, giving back the acid and the alcohol.")
            ),
            introduction = "Esters are the pleasant-smelling compounds responsible for the aroma of many fruits and the scent of perfumes. They form when an acid and an alcohol join together, and their chemistry is a good example of a condensation reaction.",
            detailedExplanation = "An ester contains the −COO− linkage, formed when the hydroxyl of an alkanoic acid is replaced by the alkoxy group of an alkanol. The reaction, called esterification, joins a carboxylic acid to an alcohol with the elimination of a molecule of water, and it is reversible and slow unless a small amount of concentrated sulphuric acid is added as a catalyst. Esters are named with two words: the first is the alkyl group from the alcohol and the second is the acid part ending in 'anoate', so ethanol and ethanoic acid give ethyl ethanoate. Esters are usually sweet-smelling, volatile liquids that do not mix well with water, which makes them useful as flavourings, perfumes and solvents. Heating an ester with dilute acid or alkali causes hydrolysis, which splits it back into the parent acid and alcohol. Natural fats and oils are large esters of glycerol with long-chain fatty acids, and treating them with alkali is the basis of soap-making."
        ),

        "SS3|First Term|Organic Reactions" to LessonTemplate(
            subtopics = listOf(
                "Classifying organic reactions",
                "Combustion of organic compounds",
                "Oxidation and reduction of organic compounds",
                "Elimination and cracking",
                "Choosing the right reaction type"
            ),
            objectives = listOf(
                "Classify organic reactions as addition, substitution or elimination",
                "Write balanced equations for the complete combustion of a hydrocarbon",
                "Describe the oxidation of a primary alcohol",
                "Explain cracking as a source of smaller, more useful molecules"
            ),
            definitions = listOf(
                "Addition reaction" to "A reaction in which atoms add across a double or triple bond to give a single product.",
                "Substitution reaction" to "A reaction in which one atom or group in a molecule is replaced by another.",
                "Elimination reaction" to "A reaction in which a small molecule is removed from a larger one, often creating a double bond.",
                "Cracking" to "The breaking of large hydrocarbon molecules into smaller, more useful ones using heat and often a catalyst.",
                "Combustion" to "The rapid reaction of a substance with oxygen that releases heat and light."
            ),
            formulas = listOf(
                "Complete combustion" to "hydrocarbon + O₂ → CO₂ + H₂O",
                "Incomplete combustion" to "hydrocarbon + O₂ → CO + H₂O",
                "Oxidation of a primary alcohol" to "primary alcohol → aldehyde → alkanoic acid"
            ),
            workedExamples = listOf(
                we(
                    "Balancing the combustion of methane",
                    "Write the balanced equation for the complete combustion of methane, CH₄.",
                    listOf(
                        "The products are carbon dioxide and water: CH₄ + O₂ → CO₂ + H₂O.",
                        "Balance carbon: one carbon atom on each side, so CO₂ is correct.",
                        "Balance hydrogen: four hydrogens need two water molecules.",
                        "Balance oxygen: CO₂ + 2H₂O need 4 oxygen atoms, so use 2O₂: CH₄ + 2O₂ → CO₂ + 2H₂O."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking all organic reactions are additions — saturated compounds undergo substitution, not addition.",
                "Believing incomplete combustion is harmless; it produces toxic carbon monoxide.",
                "Assuming oxidation only involves oxygen gas; removing hydrogen also counts as oxidation."
            ),
            examTips = listOf(
                "Balance combustion equations by balancing carbon, then hydrogen, then oxygen.",
                "Match the reaction type to the bonding: double bonds allow addition, single bonds favour substitution."
            ),
            practice = listOf(
                pq("Chlorine reacting with methane in ultraviolet light is an example of", listOf("addition", "substitution", "elimination", "polymerisation"), 1, "One hydrogen of methane is replaced by chlorine, a substitution."),
                pq("The complete combustion of a hydrocarbon gives", listOf("carbon monoxide and water", "carbon dioxide and water", "carbon and hydrogen", "carbon dioxide and hydrogen"), 1, "With enough oxygen, hydrocarbons burn to carbon dioxide and water."),
                pq("A reaction that removes a small molecule and forms a double bond is called", listOf("addition", "substitution", "elimination", "esterification"), 2, "Removing a small molecule to create a double bond is elimination."),
                pq("The main purpose of cracking a long-chain hydrocarbon is to", listOf("make it smell better", "produce smaller, more useful molecules such as alkenes", "remove all its carbon", "turn it into water"), 1, "Cracking breaks large molecules into smaller ones, often alkenes.")
            ),
            introduction = "Organic compounds undergo a limited number of reaction types, and recognising which one applies makes a vast range of reactions easy to predict. Addition, substitution and elimination cover most of the transformations you will meet.",
            detailedExplanation = "Organic reactions can be sorted into a few broad families. Addition reactions occur when atoms add across the double or triple bond of an unsaturated compound, converting it into a more saturated one. Substitution reactions occur when one atom or group is replaced by another, and they are typical of saturated compounds such as alkanes, where hydrogen is replaced by a halogen under ultraviolet light. Elimination reactions remove a small molecule from a larger one and often create a double bond. Combustion is the reaction of an organic compound with oxygen, giving carbon dioxide and water when the supply of oxygen is plentiful, or carbon monoxide and water when it is limited. Oxidation of a primary alcohol passes through an aldehyde to an alkanoic acid, while reduction can reverse the change. Large hydrocarbons can be cracked with heat to give smaller molecules, including alkenes that feed the plastics industry."
        ),

        "SS3|First Term|Amines and Amides" to LessonTemplate(
            subtopics = listOf(
                "Structure of amines",
                "Naming amines",
                "Basic properties of amines",
                "Amides and the amide linkage",
                "Uses and importance of amines and amides"
            ),
            objectives = listOf(
                "Describe the amine functional group and its general formula",
                "Name simple amines from their alkyl groups",
                "Explain why amines behave as bases",
                "Distinguish an amide from an amine using the amide linkage"
            ),
            definitions = listOf(
                "Amine" to "An organic compound containing nitrogen, with the general formula RNH₂ (or R₂NH, R₃N), derived from ammonia.",
                "Amide" to "An organic compound containing the group CONH₂ or the −CO−NH− linkage, formed from an acid and ammonia or an amine.",
                "Peptide bond" to "The amide link, −CO−NH−, that joins amino acid units in proteins.",
                "Amino acid" to "A molecule that contains both an amino group and a carboxyl group."
            ),
            formulas = listOf(
                "General amine" to "RNH₂",
                "Amine + acid" to "RNH₂ + HCl → RNH₃⁺Cl⁻",
                "Amide linkage" to "−CO−NH−"
            ),
            workedExamples = listOf(
                we(
                    "Why methylamine is basic",
                    "Explain why a primary amine such as methylamine turns red litmus paper blue.",
                    listOf(
                        "Nitrogen in the amine has an unshared pair of electrons, a lone pair.",
                        "The lone pair can accept a proton, H⁺, from water.",
                        "When it accepts a proton the amine becomes an alkylammonium ion and hydroxide ions remain.",
                        "The presence of OH⁻ makes the solution alkaline, so red litmus turns blue."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking amines are acidic because they contain hydrogen; amines are basic because of the lone pair on nitrogen.",
                "Confusing amines with amides, which contain a carbonyl group and are only weakly basic.",
                "Believing the nitrogen in an amide still acts as a strong base; the adjacent carbonyl reduces its basicity."
            ),
            examTips = listOf(
                "Show the lone pair on nitrogen when explaining why an amine is basic.",
                "Recognise the amide linkage, −CO−NH−, which also appears in proteins and nylon."
            ),
            practice = listOf(
                pq("The functional group present in a primary amine is", listOf("−NH₂", "−CONH₂", "−COOH", "−OH"), 0, "A primary amine carries the amino group, −NH₂."),
                pq("Amines turn red litmus paper blue because they are", listOf("acidic", "neutral", "basic", "salty"), 2, "The lone pair on nitrogen accepts protons, so amines are basic."),
                pq("The amide linkage found in proteins is", listOf("−COO−", "−CO−NH−", "−OH", "−NH₂"), 1, "The peptide bond in proteins is the amide link, −CO−NH−."),
                pq("Compared with an amine, an amide is", listOf("a stronger base", "not basic at all", "only weakly basic", "strongly acidic"), 2, "The neighbouring carbonyl group makes an amide only weakly basic.")
            ),
            introduction = "Amines and amides are the two great families of nitrogen-containing organic compounds, and they include substances as different as drugs and the proteins in your body. Their chemistry turns on the behaviour of nitrogen and its lone pair of electrons.",
            detailedExplanation = "An amine is an organic compound in which one or more hydrogen atoms of ammonia have been replaced by alkyl groups, so it has the general formula RNH₂, R₂NH or R₃N depending on how many groups are attached. Because nitrogen keeps a lone pair of electrons, amines readily accept protons and behave as bases, turning red litmus blue and reacting with acids to form salts. Amines are named from their alkyl groups, so CH₃NH₂ is methylamine. An amide also contains nitrogen, but it is joined to a carbonyl group through the −CO−NH− linkage, which forms when an acid reacts with ammonia or an amine. This amide link is exactly the peptide bond that holds amino acids together in proteins, and it also joins the units of nylon. The adjacent carbonyl group withdraws electron density and makes an amide only weakly basic, so amines and amides behave quite differently even though both contain nitrogen."
        ),

        "SS3|First Term|Polymers" to LessonTemplate(
            subtopics = listOf(
                "Monomers and polymers",
                "Addition polymerisation",
                "Condensation polymerisation",
                "Natural and synthetic polymers",
                "Properties and disposal of polymers"
            ),
            objectives = listOf(
                "Define monomer and polymer",
                "Distinguish addition from condensation polymerisation",
                "Give examples of natural and synthetic polymers",
                "Discuss the problems caused by non-biodegradable plastics"
            ),
            definitions = listOf(
                "Polymer" to "A very large molecule built from many small repeating units called monomers.",
                "Monomer" to "A small molecule that can join with many others to form a polymer.",
                "Addition polymerisation" to "The joining of many unsaturated monomers without the loss of any small molecule.",
                "Condensation polymerisation" to "The joining of monomers with the elimination of a small molecule such as water each time a link forms."
            ),
            formulas = listOf(
                "Ethene to polyethene" to "n CH₂=CH₂ → −(CH₂−CH₂)n−",
                "Nylon linkage" to "amide link, −CO−NH−",
                "Terylene linkage" to "ester link, −COO−"
            ),
            workedExamples = listOf(
                we(
                    "From ethene to polyethene",
                    "Describe how ethene molecules join to form polyethene and state the type of polymerisation.",
                    listOf(
                        "Ethene, CH₂=CH₂, is unsaturated because of its double bond.",
                        "Under heat and pressure many ethene molecules open their double bonds and join together.",
                        "Each molecule adds to the growing chain without losing any atom.",
                        "Because nothing is eliminated, the process is addition polymerisation and the product is polyethene."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking all polymers are man-made; proteins, starch and cellulose are natural polymers.",
                "Believing addition polymerisation releases water; only condensation polymerisation does."
            ),
            examTips = listOf(
                "Identify the monomer by looking at the repeating unit in the polymer chain.",
                "Link disposal problems to the strong C−C bonds, which resist breakdown by micro-organisms."
            ),
            practice = listOf(
                pq("A small molecule that joins with many others to form a polymer is called a", listOf("monomer", "dimer", "catalyst", "solvent"), 0, "Monomers are the repeating units that build a polymer."),
                pq("Polyethene is made from ethene by", listOf("condensation polymerisation", "substitution", "addition polymerisation", "hydrolysis"), 2, "Ethene units add together with no loss of atoms, an addition polymerisation."),
                pq("Which of the following is a natural polymer?", listOf("Polystyrene", "Nylon", "PVC", "Cellulose"), 3, "Cellulose, found in plant cell walls, is a natural polymer."),
                pq("Condensation polymerisation is different from addition polymerisation because it", listOf("uses no catalyst", "eliminates a small molecule such as water", "always produces a gas", "needs a double bond"), 1, "Condensation joins monomers with the loss of a small molecule.")
            ),
            introduction = "Polymers are giant molecules built by joining many small units together, and they range from the plastics in everyday objects to the proteins and starch in living things. Their properties depend on how the units are linked and on how strongly the chains interact.",
            detailedExplanation = "A polymer is a very long molecule formed when many small units, called monomers, are joined together. In addition polymerisation, unsaturated monomers such as ethene add to one another across their double bonds with no loss of atoms, producing materials like polyethene and PVC. In condensation polymerisation, monomers with two reactive ends join together and a small molecule such as water is eliminated at each link, giving polyesters and polyamides such as nylon. Polymers also occur naturally: starch, cellulose and proteins are all found in living things. The properties of a polymer depend on the length of its chains, the strength of the forces between chains and the presence of cross-links, which is why polythene bags are flexible while some plastics are rigid. Because many synthetic polymers are not biodegradable, they persist in the environment, so recycling and the development of degradable plastics are important."
        ),

        "SS3|First Term|Petrochemicals" to LessonTemplate(
            subtopics = listOf(
                "Origin and meaning of petrochemicals",
                "Refining crude oil into fractions",
                "Cracking and reforming",
                "Feedstocks for the chemical industry",
                "Products and uses of petrochemicals"
            ),
            objectives = listOf(
                "Define a petrochemical and give its origin",
                "Describe how crude oil is refined into fractions",
                "Explain cracking and reforming in terms of products",
                "Give major products made from petrochemical feedstocks"
            ),
            definitions = listOf(
                "Petrochemical" to "A chemical obtained from petroleum or natural gas and used as a feedstock for other products.",
                "Fractional distillation" to "The separation of crude oil into fractions by boiling point in a fractionating column.",
                "Cracking" to "The breaking of large hydrocarbon molecules into smaller, more valuable ones using heat, often with a catalyst.",
                "Feedstock" to "The raw material fed into an industrial process to make a product."
            ),
            formulas = listOf(
                "General cracking" to "C₁₆H₃₄ → C₈H₁₈ + C₈H₁₆",
                "Reforming target" to "straight-chain → branched or ring compounds with a higher octane number"
            ),
            workedExamples = listOf(
                we(
                    "Why the industry cracks long chains",
                    "Explain why crude oil is cracked during refining.",
                    listOf(
                        "Fractional distillation gives more long-chain, heavy fractions than the market needs.",
                        "There is a greater demand for short-chain fuels and for alkenes.",
                        "Cracking uses heat and often a catalyst to break long chains into short ones.",
                        "This converts surplus heavy oil into valuable petrol and into alkenes for making plastics."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking crude oil is a single substance; it is a mixture of many hydrocarbons.",
                "Believing cracking only produces fuels; it also supplies the alkenes used to make polymers."
            ),
            examTips = listOf(
                "Remember that fractions separate according to boiling point range.",
                "Link the alkenes produced by cracking to the manufacture of plastics."
            ),
            practice = listOf(
                pq("A petrochemical is a chemical obtained mainly from", listOf("coal", "petroleum and natural gas", "limestone", "air"), 1, "Petrochemicals come from petroleum and natural gas."),
                pq("Crude oil is separated into fractions by", listOf("filtration", "crystallisation", "fractional distillation", "electrolysis"), 2, "Fractions are separated by boiling point in a fractionating column."),
                pq("The main reason for cracking long-chain hydrocarbons is to", listOf("purify them", "convert them into smaller, more useful molecules", "add oxygen to them", "remove their hydrogen"), 1, "Cracking breaks long chains into more valuable short ones and alkenes."),
                pq("A major feedstock from cracking used to make plastics is", listOf("ethene", "bitumen", "methane only", "carbon dioxide"), 0, "Ethene, an alkene from cracking, is the monomer for polyethene.")
            ),
            introduction = "Petrochemicals are the chemicals we obtain from petroleum and natural gas, and they are the raw materials for a huge share of modern products. From fuels to plastics, most synthetic materials begin as a petrochemical.",
            detailedExplanation = "Crude oil is a mixture of many hydrocarbons, so it is first separated by fractional distillation into fractions that boil over different temperature ranges. Heavier fractions are often in greater supply than the market needs, so the industry cracks them with heat and catalysts to break long chains into shorter, more valuable molecules, including alkenes such as ethene and propene. Reforming is used to convert straight-chain molecules into branched or ring compounds that burn more smoothly in engines. The alkenes and other small molecules obtained this way are the feedstocks, the raw materials fed into further industrial processes. From these feedstocks come plastics, fibres, detergents, solvents, fertilisers and medicines. In this way a single barrel of crude oil can be turned into an enormous range of products, which is why petrochemicals form the backbone of the chemical industry."
        ),

        "SS3|First Term|Environmental Chemistry" to LessonTemplate(
            subtopics = listOf(
                "Air pollution and its sources",
                "Water pollution and its control",
                "The greenhouse effect and global warming",
                "Acid rain and its effects",
                "Waste management and pollution control"
            ),
            objectives = listOf(
                "Identify major air and water pollutants and their sources",
                "Explain the greenhouse effect and how it is being enhanced",
                "Describe the formation and effects of acid rain",
                "Suggest control measures for common pollutants"
            ),
            definitions = listOf(
                "Pollutant" to "A substance introduced into the environment that is harmful to living things.",
                "Greenhouse effect" to "The warming of the Earth as certain gases trap infrared radiation given out by the surface.",
                "Acid rain" to "Rainwater with a low pH, formed when sulphur dioxide and nitrogen oxides dissolve and oxidise to acids.",
                "Biodegradable" to "Capable of being broken down by the action of living organisms.",
                "Eutrophication" to "The enrichment of water with nutrients, causing excessive growth of algae and loss of oxygen."
            ),
            formulas = listOf(
                "Acid rain from sulphur dioxide" to "2SO₂ + O₂ + 2H₂O → 2H₂SO₄",
                "Complete combustion" to "C + O₂ → CO₂"
            ),
            workedExamples = listOf(
                we(
                    "How sulphur dioxide becomes acid rain",
                    "Explain how sulphur dioxide released from burning fuels produces acid rain.",
                    listOf(
                        "Fuels containing sulphur burn to give sulphur dioxide gas, SO₂.",
                        "In the air, SO₂ is slowly oxidised to sulphur trioxide, SO₃.",
                        "Sulphur trioxide dissolves in rainwater to form sulphuric acid, H₂SO₄.",
                        "The resulting acidic rain lowers the pH of soils and lakes and corrodes buildings."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the greenhouse effect is entirely harmful; without it the Earth would be too cold — the concern is its enhancement.",
                "Believing only factories pollute; vehicle exhaust and domestic burning of fuels also contribute heavily."
            ),
            examTips = listOf(
                "For each pollutant, name the gas, state its source and give one harmful effect.",
                "Keep the greenhouse effect and ozone depletion as separate ideas; they involve different gases and problems."
            ),
            practice = listOf(
                pq("The gas mainly responsible for the enhanced greenhouse effect from burning fuels is", listOf("oxygen", "nitrogen", "carbon dioxide", "argon"), 2, "Carbon dioxide traps infrared radiation and warms the Earth."),
                pq("Acid rain is caused mainly by the release of", listOf("carbon dioxide and methane", "sulphur dioxide and nitrogen oxides", "oxygen and nitrogen", "water vapour"), 1, "Sulphur dioxide and nitrogen oxides form the acids in acid rain."),
                pq("Excessive nutrients in a lake causing algal bloom is called", listOf("eutrophication", "corrosion", "combustion", "distillation"), 0, "Nutrient enrichment that causes algal growth is eutrophication."),
                pq("A material that can be broken down by living organisms is described as", listOf("inert", "biodegradable", "corrosive", "volatile"), 1, "Biodegradable materials are decomposed by living things.")
            ),
            introduction = "Environmental chemistry looks at how human activity affects the air, water and land, and how those effects can be reduced. Understanding the chemistry of pollutants is the first step towards controlling them.",
            detailedExplanation = "A pollutant is any substance that enters the environment in quantities harmful to living things. Air pollution comes from burning fuels, which releases carbon dioxide, sulphur dioxide, nitrogen oxides and particulates, as well as carbon monoxide from incomplete combustion. Carbon dioxide and methane are greenhouse gases that trap heat and, when their levels rise, contribute to global warming, while sulphur dioxide and nitrogen oxides dissolve in rainwater to give acid rain that damages soils, lakes and buildings. Water pollution arises from sewage, industrial waste, fertilisers and oil spills, and excess nutrients can cause eutrophication, in which algal blooms use up the oxygen and kill fish. Control measures include using cleaner, low-sulphur fuels, fitting catalytic converters to vehicles, treating sewage and industrial effluent, and recycling waste. Chemistry therefore plays a central part in both identifying pollutants and designing ways to remove or avoid them."
        ),

        "SS3|First Term|Industrial Chemistry" to LessonTemplate(
            subtopics = listOf(
                "Raw materials and feedstocks",
                "Choosing reaction conditions",
                "The role of catalysts in industry",
                "Economics, safety and environmental control",
                "Case study: the Haber process"
            ),
            objectives = listOf(
                "Describe the factors considered when planning an industrial process",
                "Explain how reaction conditions are chosen to give an economic yield",
                "State the role of catalysts in large-scale processes",
                "Outline the Haber process as an example of industrial chemistry"
            ),
            definitions = listOf(
                "Industrial chemistry" to "The large-scale application of chemical reactions to make useful products economically and safely.",
                "Catalyst" to "A substance that speeds up a reaction without being used up in it.",
                "Yield" to "The amount of product actually obtained from a reaction.",
                "Recycling of unreacted gases" to "Returning unchanged reactants to the reactor so that raw materials are not wasted."
            ),
            formulas = listOf(
                "Haber process" to "N₂ + 3H₂ ⇌ 2NH₃",
                "Contact process stage" to "2SO₂ + O₂ ⇌ 2SO₃",
                "Percentage yield" to "% yield = (actual ÷ theoretical) × 100"
            ),
            workedExamples = listOf(
                we(
                    "Choosing conditions for the Haber process",
                    "Explain the conditions used to make ammonia and why they are a compromise.",
                    listOf(
                        "The reaction N₂ + 3H₂ ⇌ 2NH₃ is reversible and exothermic forward.",
                        "High pressure favours the forward reaction because it reduces the number of gas molecules.",
                        "A moderately high temperature is used because a lower one gives more yield but too slow a rate.",
                        "An iron catalyst speeds up the reaction, and unreacted gases are recycled to improve the overall yield."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking industry always uses the conditions that give the highest yield; cost, rate and safety also matter.",
                "Believing a catalyst increases the yield; it only shortens the time needed to reach equilibrium."
            ),
            examTips = listOf(
                "For condition questions, discuss temperature, pressure, catalyst and the reason for each choice.",
                "Explain choices as a compromise between rate of reaction, yield and cost."
            ),
            practice = listOf(
                pq("In the Haber process, the catalyst used is", listOf("iron", "platinum", "vanadium(V) oxide", "nickel"), 0, "Finely divided iron is the catalyst for making ammonia."),
                pq("A high pressure is used in the Haber process because it", listOf("slows the reaction", "favours the side with fewer gas molecules", "removes the catalyst", "increases the temperature"), 1, "High pressure shifts the equilibrium toward fewer gas molecules, favouring ammonia."),
                pq("Returning unreacted nitrogen and hydrogen to the reactor is done to", listOf("cool the reactor", "improve the overall yield", "remove the catalyst", "change the equilibrium constant"), 1, "Recycling unreacted gases improves the overall conversion to product."),
                pq("The percentage yield of a reaction is calculated by", listOf("actual ÷ theoretical × 100", "theoretical ÷ actual × 100", "actual × theoretical", "actual + theoretical"), 0, "Percentage yield compares actual with theoretical yield as a percentage.")
            ),
            introduction = "Industrial chemistry turns laboratory reactions into large-scale processes that are safe, economic and reliable. The same principles of rate, yield and cost guide the design of every chemical plant.",
            detailedExplanation = "When a reaction is scaled up for industry, chemists must consider far more than just whether it works. They choose cheap and available raw materials, then select conditions that balance a fast rate against a high yield, remembering that a reversible exothermic reaction gives more product at low temperature but proceeds too slowly. A catalyst is used to speed the reaction without changing the position of equilibrium, and any unreacted starting materials are recycled to reduce waste. Safety, the cost of energy, the siting of the plant and the treatment of waste products are all part of the planning. The Haber process for making ammonia shows these ideas clearly: nitrogen and hydrogen are combined over an iron catalyst at high pressure and a moderate temperature, with recycling of unchanged gases. In this way a set of laboratory observations becomes an efficient, large-scale manufacturing process."
        ),

        "SS3|First Term|Revision and Examination" to LessonTemplate(
            subtopics = listOf(
                "Consolidating organic reaction types",
                "Organic formulae and simple calculations",
                "Drawing and interpreting structures",
                "Answering structured and essay questions",
                "Managing time and avoiding common errors"
            ),
            objectives = listOf(
                "Recap the main organic functional groups and their reactions",
                "Solve simple calculations involving organic formulae",
                "Draw and interpret structural formulae accurately",
                "Plan answers to structured and essay questions"
            ),
            definitions = listOf(
                "Structural formula" to "A formula that shows how the atoms in a molecule are bonded together.",
                "Empirical formula" to "The simplest whole-number ratio of the atoms in a compound.",
                "Molecular formula" to "The actual number of each type of atom in one molecule of a compound.",
                "Command word" to "The instruction in a question, such as state, describe or explain, that fixes the depth of answer."
            ),
            formulas = listOf(
                "Moles" to "n = m ÷ M",
                "Percentage yield" to "% yield = (actual ÷ theoretical) × 100",
                "Empirical formula" to "moles of each element = mass ÷ relative atomic mass"
            ),
            workedExamples = listOf(
                we(
                    "Finding a molecular formula from percentages",
                    "A hydrocarbon contains 85.7% carbon and 14.3% hydrogen by mass and has Mr = 56. Find its molecular formula. (C = 12, H = 1)",
                    listOf(
                        "Divide by atomic masses: C = 85.7 ÷ 12 ≈ 7.14; H = 14.3 ÷ 1 = 14.3.",
                        "Divide both by the smaller: 7.14 ÷ 7.14 = 1 and 14.3 ÷ 7.14 ≈ 2, giving CH₂.",
                        "The empirical formula is CH₂, with mass 14.",
                        "Mr ÷ empirical mass = 56 ÷ 14 = 4, so the molecular formula is C₄H₈."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a longer answer always scores more; only relevant, scientific points earn marks.",
                "Ignoring the command word, so answers are either too shallow or far too long."
            ),
            examTips = listOf(
                "Underline the command word and the mark total before writing anything.",
                "Show every step of a calculation with units to collect method marks even if the final figure slips."
            ),
            practice = listOf(
                pq("A question beginning with 'describe' asks you to", listOf("calculate a value", "give an account of the main features", "state a single fact", "draw a graph"), 1, "'Describe' asks for the main features of a substance or process."),
                pq("The empirical formula of a compound shows", listOf("the actual number of atoms", "the simplest whole-number ratio of atoms", "its molecular mass", "its boiling point"), 1, "The empirical formula gives the simplest ratio of atoms."),
                pq("A compound of empirical formula CH₂ has Mr = 42. Its molecular formula is", listOf("CH₂", "C₂H₄", "C₃H₆", "C₄H₈"), 2, "42 ÷ 14 = 3, so the molecular formula is C₃H₆."),
                pq("The best way to avoid losing method marks in a calculation is to", listOf("skip the units", "show each step with units", "round off very early", "guess the answer"), 1, "Showing each step with units secures method marks.")
            ),
            introduction = "Examination success in chemistry comes from knowing the content and from presenting it clearly and concisely. Careful technique, such as reading command words and showing working, turns knowledge into marks.",
            detailedExplanation = "Effective revision is active rather than passive: summarise each functional group with its name, structure and typical reactions, then practise applying them to unfamiliar molecules. In calculations, write the formula, substitute the values and carry units through every line so the examiner can follow your method, especially when finding empirical or molecular formulae. When drawing structures, show every bond and check that each carbon forms four bonds. Read each question carefully, note the command word and the number of marks, and match the length and depth of your answer to them. For structured and essay questions, plan the key points first, then write them in clear scientific language with at least one relevant example. Finally, manage your time so that every question receives an attempt, because small slips in units, wording or structure are among the most common sources of lost marks."
        ),

        "SS3|First Term|Functional Groups and Organic Naming" to LessonTemplate(
            subtopics = listOf(
                "Homologous series and general formulae",
                "Common functional groups",
                "IUPAC naming rules",
                "Structural isomerism",
                "Naming from a given structure"
            ),
            objectives = listOf(
                "Identify the functional group in a given organic molecule",
                "Name organic compounds using IUPAC rules",
                "Write the general formula of common homologous series",
                "Recognise structural isomers of the same molecular formula"
            ),
            definitions = listOf(
                "Functional group" to "An atom or group of atoms that gives a family of compounds its characteristic reactions.",
                "Homologous series" to "A family of compounds with the same functional group and general formula, in which each member differs from the next by CH₂.",
                "Structural isomer" to "A compound with the same molecular formula as another but a different arrangement of atoms.",
                "Alkyl group" to "A group obtained by removing one hydrogen atom from an alkane, such as methyl, CH₃−."
            ),
            formulas = listOf(
                "Alkane" to "CnH2n+2",
                "Alkene" to "CnH2n",
                "Alkanol" to "CnH2n+1OH",
                "Alkanoic acid" to "CnH2n+1COOH"
            ),
            workedExamples = listOf(
                we(
                    "Naming a compound from its structure",
                    "Name the compound CH₃CH₂CH₂OH and state its functional group.",
                    listOf(
                        "Count the carbon atoms: three carbons, so the stem is 'prop'.",
                        "The −OH group is the functional group, so the compound is an alcohol.",
                        "Number the chain so the −OH is on carbon 1 and add the ending 'ol'.",
                        "The name is propan-1-ol, a member of the alkanol homologous series."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the number of carbon atoms alone fixes the family; the functional group decides it.",
                "Confusing the endings 'ane', 'ene', 'ol' and 'oic acid'.",
                "Believing two compounds with the same molecular formula must be identical; they may be structural isomers."
            ),
            examTips = listOf(
                "Find the longest carbon chain first, identify the functional group, then number towards it.",
                "Learn the endings: -ane for alkanes, -ene for alkenes, -ol for alcohols, -oic acid for acids."
            ),
            practice = listOf(
                pq("The general formula CnH2n+2 belongs to the", listOf("alkenes", "alkanes", "alkanols", "alkanoic acids"), 1, "Alkanes are saturated and have the formula CnH2n+2."),
                pq("A compound with the same molecular formula as another but a different structure is a", listOf("homologue", "monomer", "structural isomer", "polymer"), 2, "Structural isomers share a molecular formula but differ in arrangement."),
                pq("The functional group in an alkanol is", listOf("−COOH", "−OH", "−CHO", "−NH₂"), 1, "Alkanols contain the hydroxyl group, −OH."),
                pq("Successive members of a homologous series differ by", listOf("CH₄", "CH₂", "CO₂", "H₂O"), 1, "Each member differs from the next by a CH₂ unit.")
            ),
            introduction = "Organic chemistry contains hundreds of thousands of compounds, but a few functional groups and naming rules make sense of them all. Once you can spot the functional group, you can name the compound and predict its reactions.",
            detailedExplanation = "A functional group is the reactive part of an organic molecule, and compounds sharing the same group belong to the same homologous series with a common general formula. Alkanes, with the formula CnH2n+2, are saturated; alkenes, CnH2n, contain a carbon-to-carbon double bond; alkanols, CnH2n+1OH, contain the hydroxyl group; and alkanoic acids, CnH2n+1COOH, contain the carboxyl group. Naming follows the IUPAC rules: find the longest carbon chain to give the stem, identify the functional group to give the ending, and number the chain so that the functional group and any branches take the lowest possible numbers. Structural isomers are compounds with the same molecular formula but different arrangements of their atoms, so butane and 2-methylpropane share the formula C₄H₁₀ yet differ in their bonding. Learning to read a structure for its longest chain and its functional group is the key skill that makes organic naming straightforward."
        ),

        "SS3|First Term|Addition and Substitution Reactions" to LessonTemplate(
            subtopics = listOf(
                "Addition across the double bond",
                "Hydrogenation, halogenation and hydration",
                "Substitution in alkanes",
                "Conditions for substitution",
                "Choosing between addition and substitution"
            ),
            objectives = listOf(
                "Describe addition reactions of alkenes",
                "Write equations for the hydrogenation and halogenation of alkenes",
                "Describe substitution reactions of alkanes",
                "Distinguish an addition reaction from a substitution reaction"
            ),
            definitions = listOf(
                "Addition reaction" to "A reaction in which atoms add to the two atoms of a double or triple bond to give a single product.",
                "Substitution reaction" to "A reaction in which an atom or group in a molecule is replaced by another atom or group.",
                "Hydrogenation" to "The addition of hydrogen across a double bond, usually over a nickel or platinum catalyst.",
                "Halogenation" to "The addition of a halogen such as bromine or chlorine across a double bond."
            ),
            formulas = listOf(
                "Bromine addition" to "CH₂=CH₂ + Br₂ → CH₂BrCH₂Br",
                "Hydrogenation" to "CH₂=CH₂ + H₂ → CH₃CH₃ (nickel catalyst)",
                "Chlorination of methane" to "CH₄ + Cl₂ → CH₃Cl + HCl (ultraviolet light)"
            ),
            workedExamples = listOf(
                we(
                    "Adding bromine to ethene",
                    "Describe and explain what happens when ethene is bubbled into bromine water.",
                    listOf(
                        "Bromine water is an orange-brown solution.",
                        "Ethene is unsaturated and has a carbon-to-carbon double bond.",
                        "Bromine adds across the double bond: CH₂=CH₂ + Br₂ → CH₂BrCH₂Br.",
                        "The orange-brown colour is discharged, which is a test for unsaturation."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking alkanes decolourise bromine water; only unsaturated compounds do so readily in the dark.",
                "Believing substitution needs no special conditions; alkane substitution usually requires ultraviolet light or heat."
            ),
            examTips = listOf(
                "Distinguish the two by bonding: unsaturated compounds undergo addition, saturated ones substitution.",
                "State the condition or catalyst, such as ultraviolet light or nickel, alongside the equation."
            ),
            practice = listOf(
                pq("Ethene reacts with bromine by", listOf("substitution", "addition", "elimination", "neutralisation"), 1, "Bromine adds across the double bond of ethene."),
                pq("The reaction of methane with chlorine in ultraviolet light is an example of", listOf("addition", "substitution", "elimination", "polymerisation"), 1, "A hydrogen is replaced by chlorine, a substitution."),
                pq("In the presence of a nickel catalyst, ethene reacts with hydrogen to give", listOf("ethane", "ethanol", "ethyne", "ethyl bromide"), 0, "Hydrogenation adds hydrogen across the double bond to give ethane."),
                pq("A compound that quickly decolourises bromine water is", listOf("an alkane", "a saturated compound", "an alkene", "an alcohol"), 2, "Alkenes are unsaturated and decolourise bromine water by addition.")
            ),
            introduction = "Two reactions dominate the chemistry of simple hydrocarbons: addition, which saturates a double bond, and substitution, which swaps one atom for another. Telling them apart comes down to whether the starting compound is saturated or unsaturated.",
            detailedExplanation = "An addition reaction takes place when atoms join across a carbon-to-carbon double or triple bond, converting an unsaturated compound into a more saturated one. Alkenes show this clearly: they add hydrogen over a nickel or platinum catalyst to form alkanes, add halogens such as bromine to form dihaloalkanes, and add water in the presence of acid to form alcohols. Because the double bond is used up, the bromine colour is discharged, which is the standard test for unsaturation. A substitution reaction works differently: an atom or group in a molecule is replaced by another, and the compound stays saturated. Alkanes react with halogens only in ultraviolet light or on heating, and one hydrogen at a time is replaced so that a mixture of products can form. The reaction type therefore depends on the bonding of the starting material: unsaturated compounds undergo addition, saturated ones substitution."
        ),

        "SS3|First Term|Esterification and Polymerisation" to LessonTemplate(
            subtopics = listOf(
                "Esterification as a condensation reaction",
                "The ester linkage in polymers",
                "Condensation polymers: polyesters",
                "Condensation polymers: polyamides",
                "Natural condensation polymers"
            ),
            objectives = listOf(
                "Explain esterification as a condensation reaction",
                "Describe how ester links build a polyester",
                "Describe how amide links build a polyamide",
                "Relate condensation polymers to natural polymers"
            ),
            definitions = listOf(
                "Condensation reaction" to "A reaction in which two molecules join together and a small molecule such as water is eliminated.",
                "Ester linkage" to "The −COO− group that links the units of a polyester.",
                "Polyester" to "A polymer whose monomer units are joined by ester linkages, such as Terylene (PET).",
                "Polyamide" to "A polymer whose monomer units are joined by amide linkages, such as nylon."
            ),
            formulas = listOf(
                "Esterification" to "RCOOH + R'OH ⇌ RCOOR' + H₂O",
                "Polyester linkage" to "ester link, −COO−",
                "Polyamide linkage" to "amide link, −CO−NH−"
            ),
            workedExamples = listOf(
                we(
                    "Why a polyester is a condensation polymer",
                    "Explain why a diacid and a diol form a long-chain polyester with the loss of water.",
                    listOf(
                        "A diacid has two carboxyl groups and a diol has two hydroxyl groups.",
                        "Each carboxyl group reacts with a hydroxyl group to form an ester link.",
                        "Water is eliminated every time a link forms between two units.",
                        "Because each molecule can react at both ends, the chain grows, giving a polyester."
                    )
                )
            ),
            misconceptions = listOf(
                "Confusing condensation polymers with addition polymers; only condensation polymers lose a small molecule.",
                "Thinking all monomers join the same way; condensation polymers need two reactive ends on each monomer."
            ),
            examTips = listOf(
                "State the small molecule eliminated, usually water, when describing condensation polymerisation.",
                "Spot ester (−COO−) and amide (−CO−NH−) links when they appear in a repeat unit."
            ),
            practice = listOf(
                pq("Esterification is best described as a", listOf("substitution", "addition", "condensation", "elimination"), 2, "Two molecules join with the loss of water, a condensation."),
                pq("The linkage that joins the units of a polyester is", listOf("−CO−NH−", "−COO−", "−OH", "−NH₂"), 1, "A polyester is built from ester links, −COO−."),
                pq("Nylon is a polyamide because its units are joined by", listOf("ester links", "amide links", "double bonds", "hydrogen bonds only"), 1, "Nylon units are joined by amide links, −CO−NH−."),
                pq("A molecule that can form a condensation polymer must", listOf("have a double bond", "have two reactive ends", "be an alkane", "contain no functional group"), 1, "Condensation polymers form when monomers have two reactive groups.")
            ),
            introduction = "The reaction that makes a simple ester is the same one that builds some of our most important fibres. Understanding esterification as a condensation reaction explains how polyesters and polyamides are formed.",
            detailedExplanation = "When a carboxylic acid reacts with an alcohol, an ester link forms and a molecule of water is eliminated; this is a condensation reaction. If the acid and the alcohol each have two reactive ends, the same reaction can be repeated at both ends, so the units link into a long chain and a condensation polymer is produced. A diacid reacting with a diol gives a polyester such as Terylene, in which the units are joined by ester links, −COO−. When an acid reacts with an amine instead of an alcohol, an amide link, −CO−NH−, is formed, and repeating this gives a polyamide such as nylon. Natural polymers follow the same pattern: proteins are polyamides joined by peptide bonds, and the cellulose in plants is a natural condensation polymer of sugar units. The defining feature of condensation polymerisation is therefore the elimination of a small molecule each time two units join, which distinguishes it from addition polymerisation."
        ),

        "SS3|First Term|Crude Oil Fractions and Uses" to LessonTemplate(
            subtopics = listOf(
                "Composition of crude oil",
                "Fractional distillation in the refinery",
                "The fractions and their uses",
                "Cracking to match supply with demand",
                "Environmental issues of fuel use"
            ),
            objectives = listOf(
                "Describe the composition of crude oil",
                "Explain how fractional distillation separates crude oil",
                "Match each fraction to its main uses",
                "Explain why cracking is needed in a refinery"
            ),
            definitions = listOf(
                "Crude oil" to "A dark mixture of hydrocarbons found in the Earth's crust and separated by fractional distillation.",
                "Fraction" to "A group of hydrocarbons obtained over a particular boiling-point range.",
                "Fractional distillation" to "Separation of a mixture by boiling point in a fractionating column with a temperature gradient.",
                "Octane number" to "A measure of how smoothly a fuel burns in an engine; higher values resist knocking."
            ),
            formulas = listOf(
                "Fractions by increasing boiling point" to "refinery gas < petrol < kerosene < diesel < fuel oil < bitumen",
                "Cracking" to "C₁₆H₃₄ → C₈H₁₈ + C₈H₁₆"
            ),
            workedExamples = listOf(
                we(
                    "Why fractions leave the column at different heights",
                    "Explain why the hydrocarbon fractions are collected at different levels of a fractionating column.",
                    listOf(
                        "Crude oil is heated and its vapours rise up the column.",
                        "The column is hotter at the bottom and cooler at the top.",
                        "Each fraction condenses at the level where the temperature matches its boiling point.",
                        "Light fractions with low boiling points rise to the top, while heavy fractions condense near the bottom."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking crude oil is separated by chemical reactions; fractional distillation is a physical process.",
                "Believing the top fraction is the heaviest; the heaviest fractions collect at the bottom because they have the highest boiling points."
            ),
            examTips = listOf(
                "Recall the order of fractions from the light gases at the top to bitumen at the bottom.",
                "Link the supply of heavy fractions to the demand for petrol and explain the need for cracking."
            ),
            practice = listOf(
                pq("Crude oil is mainly a mixture of", listOf("alcohols", "hydrocarbons", "acids", "salts"), 1, "Crude oil is a mixture of many hydrocarbons."),
                pq("In a fractionating column the lightest fraction is collected", listOf("at the bottom", "in the middle", "at the top", "outside the column"), 2, "Low-boiling light fractions rise to the top of the column."),
                pq("The fraction used as fuel for jet aircraft is", listOf("bitumen", "kerosene", "diesel", "refinery gas"), 1, "Kerosene (paraffin) is the fraction used as jet fuel."),
                pq("Cracking is carried out in a refinery mainly to", listOf("remove all the hydrogen", "convert surplus heavy fractions into more useful light ones", "cool the crude oil", "turn oil into water"), 1, "Cracking converts excess heavy fractions into valuable light fractions and alkenes.")
            ),
            introduction = "Crude oil is the source of nearly all the fuels and many of the chemicals we use, and its separation into useful fractions is one of the largest industrial processes in the world. Understanding the fractions and their uses connects a raw material to the products of everyday life.",
            detailedExplanation = "Crude oil is a dark, thick mixture of many hydrocarbons, together with small amounts of other compounds. Because the hydrocarbons have different boiling points, crude oil can be separated by fractional distillation in a tall column that is hot at the bottom and cool at the top. As the hot vapours rise, each fraction condenses at the level where the temperature matches its boiling range, so refinery gas and petrol collect near the top, kerosene and diesel in the middle, and fuel oil and bitumen near the bottom. Each fraction has its own uses: refinery gas for heating, petrol for cars, kerosene for jet aircraft, diesel for lorries, and bitumen for road surfaces. Because the heavier fractions are often in greater supply than the market needs, the refinery cracks them into smaller molecules, including alkenes for making plastics. Burning these fuels, however, releases carbon dioxide and other pollutants, so cleaner fuels and control measures are increasingly important."
        )
    )
}
