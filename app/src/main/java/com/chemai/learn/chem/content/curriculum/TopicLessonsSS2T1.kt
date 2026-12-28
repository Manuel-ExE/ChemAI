package com.chemai.learn.chem.content.curriculum

/**
 * Topic-specific lessons for SS2 First Term, one entry per syllabus topic.
 * Keys follow the stable `"<LEVEL>|<Term>|<Title>"` form used by [TopicLessons].
 * Each entry carries its own subtopics, objectives, definitions, formulas,
 * worked examples, misconceptions, exam tips, practice items and original
 * introduction / explanation, so no two lessons are duplicated.
 */
internal object TopicLessonsSS2T1 {

    val all: Map<String, LessonTemplate> = mapOf(

        "SS2|First Term|Periodic Table and Periodicity" to LessonTemplate(
            subtopics = listOf(
                "The modern periodic table",
                "Groups and periods",
                "Atomic radius and its trends",
                "Ionisation energy and electronegativity trends",
                "Metallic and non-metallic character"
            ),
            objectives = listOf(
                "Describe the arrangement of elements in the modern periodic table",
                "Distinguish a group from a period",
                "Explain how atomic radius changes across a period and down a group",
                "Relate a group number to the number of valence electrons",
                "Predict reactivity from an element's position in the table"
            ),
            definitions = listOf(
                "Periodic table" to "An arrangement of the elements in order of increasing atomic number, in rows and columns.",
                "Group" to "A vertical column of elements whose atoms have the same number of valence electrons.",
                "Period" to "A horizontal row of elements whose atomic numbers increase by one from left to right.",
                "Periodic law" to "The properties of the elements are a periodic function of their atomic numbers.",
                "Electronegativity" to "The tendency of an atom to attract a shared pair of electrons in a bond."
            ),
            formulas = emptyList(),
            workedExamples = listOf(
                we(
                    "Why Group 1 metals behave alike",
                    "Explain why lithium, sodium and potassium all react vigorously with cold water.",
                    listOf(
                        "Each of these elements is in Group 1 of the periodic table.",
                        "Every Group 1 atom has a single electron in its outermost shell.",
                        "That lone electron is lost easily to form a 1+ ion and a hydroxide.",
                        "Because the valence shell is the same, the chemistry is similar down the group."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the periodic table is arranged by atomic mass — the modern table uses atomic number.",
                "Believing atomic radius grows across a period; it actually decreases because the nuclear charge pulls the electrons closer."
            ),
            examTips = listOf(
                "Learn the group names: Group 1 alkali metals, Group 2 alkaline-earth metals, Group 7 halogens, Group 0 noble gases.",
                "Explain every trend by referring to nuclear charge, shielding and the distance of the outer electrons."
            ),
            practice = listOf(
                pq("Elements in the same group of the periodic table have the same", listOf("number of neutrons", "number of shells", "number of valence electrons", "atomic mass"), 2, "Group position is fixed by the count of outer-shell electrons."),
                pq("Across a period from left to right, atomic radius generally", listOf("increases", "decreases", "stays constant", "doubles"), 1, "Increasing nuclear charge pulls electrons closer, so radius falls."),
                pq("The halogens are placed in Group", listOf("1", "2", "7", "0"), 2, "Group 7 (17) contains fluorine, chlorine, bromine and iodine.")
            ),
            introduction = "The periodic table is the chemist's map of the elements, arranged so that elements with similar behaviour fall into the same column. Understanding its layout lets you predict how an unfamiliar element will react without memorising every fact.",
            detailedExplanation = "The modern periodic table lists the elements in order of increasing atomic number. Vertical columns, called groups, contain elements with the same number of valence electrons, which is why they show similar chemical properties. Horizontal rows, called periods, contain elements whose atomic numbers rise by one from left to right. Moving across a period, the growing nuclear charge pulls the electrons inward, so atomic radius decreases and electronegativity rises. Moving down a group, extra shells are added, so atoms become larger and the outer electron is held less tightly. These simple trends explain much of the table's chemistry, from the reactivity of the alkali metals to the inertness of the noble gases."
        ),

        "SS2|First Term|Acids" to LessonTemplate(
            subtopics = listOf(
                "Properties of acids",
                "Strong and weak acids",
                "Ionisation and hydrogen ions",
                "Reactions of acids",
                "Common laboratory acids"
            ),
            objectives = listOf(
                "Define an acid in terms of proton donation",
                "Distinguish a strong acid from a weak acid",
                "Write equations for the reactions of dilute acids",
                "Name common laboratory acids and their salts"
            ),
            definitions = listOf(
                "Acid" to "A proton (H⁺) donor; in water it increases the concentration of hydrogen ions.",
                "Strong acid" to "An acid that ionises completely in water, such as hydrochloric acid, HCl.",
                "Weak acid" to "An acid that ionises only partly in water, such as ethanoic acid, CH₃COOH.",
                "Basicity of an acid" to "The number of replaceable hydrogen ions one molecule of the acid can give."
            ),
            formulas = listOf(
                "Acid + reactive metal" to "acid + metal → salt + hydrogen",
                "Acid + carbonate" to "acid + carbonate → salt + water + carbon dioxide",
                "Acid + base" to "acid + base → salt + water"
            ),
            workedExamples = listOf(
                we(
                    "Comparing two acids of equal concentration",
                    "Explain why 0.1 mol/dm³ hydrochloric acid has a lower pH than 0.1 mol/dm³ ethanoic acid.",
                    listOf(
                        "Both solutions contain the same number of acid molecules per unit volume.",
                        "Hydrochloric acid is strong and ionises completely, releasing many H⁺ ions.",
                        "Ethanoic acid is weak and ionises only partly, releasing few H⁺ ions.",
                        "A higher H⁺ concentration gives a lower pH, so the strong acid is more acidic."
                    )
                )
            ),
            misconceptions = listOf(
                "Confusing a strong acid with a concentrated acid — strength is degree of ionisation, concentration is amount per volume.",
                "Thinking all acids are equally corrosive; weak acids such as ethanoic acid are still corrosive when concentrated."
            ),
            examTips = listOf(
                "Use the word 'ionise' when explaining strong and weak acids.",
                "Remember the common salts: hydrochloric gives chlorides, sulphuric gives sulphates, nitric gives nitrates."
            ),
            practice = listOf(
                pq("Which of these is a weak acid?", listOf("Hydrochloric acid", "Sulphuric acid", "Ethanoic acid", "Nitric acid"), 2, "Ethanoic acid ionises only partly in water."),
                pq("Dilute hydrochloric acid reacts with zinc to give", listOf("oxygen", "hydrogen", "carbon dioxide", "chlorine"), 1, "An acid with a reactive metal releases hydrogen gas."),
                pq("Which gas turns limewater milky when an acid reacts with a carbonate?", listOf("Hydrogen", "Oxygen", "Carbon(IV) oxide", "Nitrogen"), 2, "Carbonates release carbon dioxide, which turns limewater milky."),
                pq("A dibasic acid has", listOf("one replaceable hydrogen", "two replaceable hydrogens", "no hydrogen", "three replaceable hydrogens"), 1, "Basicity counts the replaceable H⁺ ions, so H₂SO₄ is dibasic.")
            ),
            introduction = "Acids are among the most familiar chemicals, found in citrus fruits, vinegar and the laboratory. They share a set of reactions that make them easy to recognise and to use in analysis and industry.",
            detailedExplanation = "An acid is a substance that donates protons, or hydrogen ions, and so raises the concentration of H⁺ in water. Strong acids such as hydrochloric and nitric acid ionise completely, while weak acids such as ethanoic acid ionise only slightly. This difference in ionisation explains why equal concentrations can have different pH values. Acids react with reactive metals to give a salt and hydrogen, with carbonates to give a salt, water and carbon dioxide, and with bases to give a salt and water. The name of the salt comes from the acid used and the metal present. Recognising these patterns allows you to predict the products of many reactions without learning each one separately."
        ),

        "SS2|First Term|Bases and Alkalis" to LessonTemplate(
            subtopics = listOf(
                "Bases and alkalis",
                "Properties of alkalis",
                "Neutralisation",
                "Strong and weak bases",
                "Uses of bases"
            ),
            objectives = listOf(
                "Define a base and an alkali",
                "Explain neutralisation and write its equation",
                "Distinguish a strong base from a weak base",
                "Describe everyday uses of bases"
            ),
            definitions = listOf(
                "Base" to "A proton (H⁺) acceptor, or a substance that reacts with an acid to give a salt and water.",
                "Alkali" to "A soluble base that produces hydroxide ions, OH⁻, in water.",
                "Neutralisation" to "The reaction between an acid and a base to form a salt and water.",
                "Strong base" to "A base that ionises completely in water, such as sodium hydroxide.",
                "Weak base" to "A base that ionises only partly in water, such as ammonia solution."
            ),
            formulas = listOf(
                "Neutralisation" to "acid + base → salt + water",
                "Ion combination" to "H⁺ + OH⁻ → H₂O",
                "Common alkalis" to "NaOH, KOH, Ca(OH)₂, NH₃(aq)"
            ),
            workedExamples = listOf(
                we(
                    "Neutralising sodium hydroxide",
                    "Write the balanced equation for the reaction between dilute sulphuric acid and sodium hydroxide.",
                    listOf(
                        "The reactants are H₂SO₄ and NaOH.",
                        "A salt and water are formed: sodium sulphate and water.",
                        "Two sodium ions are needed to balance the sulphate ion: H₂SO₄ + 2NaOH → Na₂SO₄ + 2H₂O.",
                        "Check the atoms: 2 Na, 1 S, 6 O and 4 H appear on both sides."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking all bases are alkalis — only bases that dissolve in water are alkalis.",
                "Believing neutralisation always produces a solution of pH exactly 7; it does so only when the acid and base exactly cancel."
            ),
            examTips = listOf(
                "Remember alkalis are soluble bases, for example sodium and potassium hydroxide.",
                "Name the salt from the metal and the acid when writing neutralisation products."
            ),
            practice = listOf(
                pq("Which of these is an alkali?", listOf("Copper(II) oxide", "Sodium hydroxide", "Iron(II) oxide", "Zinc carbonate"), 1, "Sodium hydroxide is a soluble base, so it is an alkali."),
                pq("The general equation for neutralisation is", listOf("acid + base → salt + water", "acid + metal → salt + hydrogen", "acid + carbonate → salt + CO₂", "base + water → acid"), 0, "An acid and a base give a salt and water."),
                pq("Ammonia solution turns red litmus paper", listOf("red", "blue", "colourless", "orange"), 1, "Alkalis turn red litmus blue."),
                pq("A base that ionises completely in water is described as", listOf("weak", "dilute", "strong", "neutral"), 2, "Complete ionisation means the base is strong.")
            ),
            introduction = "Bases are the chemical opposites of acids, able to cancel acidity and used widely in industry and the home. The soluble ones, called alkalis, are especially important because they give hydroxide ions in water.",
            detailedExplanation = "A base is a substance that accepts protons, and it neutralises an acid to form a salt and water. When a base dissolves in water it is called an alkali, and it releases hydroxide ions. Sodium hydroxide and potassium hydroxide are strong alkalis because they ionise completely, while ammonia solution is a weak alkali that ionises only partly. Neutralisation is the key reaction and always follows the pattern acid plus base gives salt plus water. The essential change is the combination of hydrogen ions from the acid with hydroxide ions from the alkali to form water. Bases vary from soluble alkalis to insoluble oxides and carbonates, and this range of solubility decides how each one is used. Everyday uses include treating soil acidity, making soap and relieving indigestion."
        ),

        "SS2|First Term|Redox Reactions" to LessonTemplate(
            subtopics = listOf(
                "Oxidation and reduction",
                "Electron transfer",
                "Oxidising and reducing agents",
                "Redox in terms of oxidation number",
                "Everyday redox reactions"
            ),
            objectives = listOf(
                "Define oxidation and reduction in terms of electrons",
                "Identify the oxidising and reducing agent in a reaction",
                "Relate redox to changes in oxidation number",
                "Give everyday examples of redox reactions"
            ),
            definitions = listOf(
                "Oxidation" to "The loss of electrons by a species, which increases its oxidation number.",
                "Reduction" to "The gain of electrons by a species, which decreases its oxidation number.",
                "Oxidising agent" to "A species that accepts electrons and so causes another species to be oxidised.",
                "Reducing agent" to "A species that donates electrons and so causes another species to be reduced.",
                "Redox reaction" to "A reaction in which oxidation and reduction occur together."
            ),
            formulas = listOf(
                "Mnemonic" to "OIL RIG — Oxidation Is Loss, Reduction Is Gain of electrons",
                "Oxidation number change" to "increase means oxidation, decrease means reduction"
            ),
            workedExamples = listOf(
                we(
                    "Redox in the formation of zinc chloride",
                    "Analyse the reaction Zn + Cl₂ → ZnCl₂ in terms of electron transfer.",
                    listOf(
                        "Zinc goes from 0 to +2, so it loses two electrons and is oxidised.",
                        "Each chlorine goes from 0 to −1, so chlorine gains electrons and is reduced.",
                        "Zinc is therefore the reducing agent because it donates electrons.",
                        "Chlorine is the oxidising agent because it accepts electrons."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking oxidation always involves oxygen — in the modern definition it means loss of electrons.",
                "Believing oxidation and reduction occur separately; they always happen together in a redox reaction."
            ),
            examTips = listOf(
                "Remember the phrase 'OIL RIG' to keep oxidation and reduction the right way round.",
                "State both what is oxidised and what is reduced, and name the agents, for full marks."
            ),
            practice = listOf(
                pq("Oxidation is best defined as", listOf("loss of electrons", "gain of electrons", "gain of oxygen only", "loss of protons"), 0, "Modern oxidation means loss of electrons."),
                pq("In the reaction 2FeCl₃ + SnCl₂ → 2FeCl₂ + SnCl₄, the oxidising agent is", listOf("SnCl₂", "FeCl₂", "FeCl₃", "SnCl₄"), 2, "Iron(III) is reduced to iron(II), so FeCl₃ is the oxidising agent."),
                pq("A reducing agent", listOf("accepts electrons", "gains oxygen", "is always a metal", "donates electrons"), 3, "A reducing agent gives electrons to another species."),
                pq("When a substance is reduced, its oxidation number", listOf("increases", "decreases", "stays the same", "becomes zero"), 1, "Reduction lowers the oxidation number.")
            ),
            introduction = "Many important reactions, from rusting to respiration, are redox reactions in which electrons move from one species to another. Learning to follow the electrons lets you explain a huge range of chemistry.",
            detailedExplanation = "Redox chemistry is built on the movement of electrons between reacting species. Oxidation is the loss of electrons and reduction is the gain of electrons, remembered by the phrase OIL RIG. In any redox reaction the two processes happen together, because the electrons lost by one species must be gained by another. The species that loses electrons is the reducing agent, and the species that gains them is the oxidising agent. A change in oxidation number is a reliable way to detect which partner is being oxidised and which is being reduced. This framework explains reactions as varied as the burning of magnesium, the rusting of iron and the discharge of a battery."
        ),

        "SS2|First Term|Electrolysis" to LessonTemplate(
            subtopics = listOf(
                "Electrolytes and non-electrolytes",
                "The electrolytic cell",
                "Reactions at the cathode and anode",
                "Preferential discharge",
                "Industrial applications of electrolysis"
            ),
            objectives = listOf(
                "Define electrolysis and distinguish electrolytes from non-electrolytes",
                "Identify the cathode and anode and the reaction at each",
                "Apply the rules of preferential discharge",
                "Describe one industrial use of electrolysis"
            ),
            definitions = listOf(
                "Electrolysis" to "The decomposition of an electrolyte by the passage of a direct electric current.",
                "Electrolyte" to "A substance that conducts electricity when molten or in aqueous solution because it contains mobile ions.",
                "Cathode" to "The negative electrode where reduction (gain of electrons) occurs.",
                "Anode" to "The positive electrode where oxidation (loss of electrons) occurs.",
                "Preferential discharge" to "The rule that decides which ion is discharged when several compete at an electrode."
            ),
            formulas = listOf(
                "Cathode reaction (general)" to "Mⁿ⁺ + ne⁻ → M",
                "Anode reaction (general)" to "Xᵐ⁻ → X + me⁻",
                "Quantity of charge" to "Q = I × t"
            ),
            workedExamples = listOf(
                we(
                    "Electrolysis of molten lead(II) bromide",
                    "Predict the products at each electrode when molten PbBr₂ is electrolysed.",
                    listOf(
                        "Molten PbBr₂ contains mobile Pb²⁺ and Br⁻ ions.",
                        "Pb²⁺ ions move to the cathode: Pb²⁺ + 2e⁻ → Pb, so lead is deposited.",
                        "Br⁻ ions move to the anode: 2Br⁻ → Br₂ + 2e⁻, so bromine vapour is released.",
                        "Overall: PbBr₂ → Pb + Br₂."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking the anode is always negative — in electrolysis the anode is the positive electrode.",
                "Assuming the same ion always discharges; in dilute solutions the discharge of H⁺ or OH⁻ can compete."
            ),
            examTips = listOf(
                "State which electrode is positive and which is negative before naming the products.",
                "Write a half-equation for each electrode to secure the marks."
            ),
            practice = listOf(
                pq("During the electrolysis of molten sodium chloride, the product at the cathode is", listOf("chlorine", "sodium", "hydrogen", "oxygen"), 1, "Na⁺ ions gain electrons at the cathode to form sodium."),
                pq("Which electrode is positive in an electrolytic cell?", listOf("Anode", "Cathode", "Both", "Neither"), 0, "The anode is the positive electrode where oxidation occurs."),
                pq("In the electrolysis of dilute sulphuric acid, the gas released at the cathode is", listOf("oxygen", "sulphur dioxide", "hydrogen", "chlorine"), 2, "Hydrogen ions are reduced to hydrogen gas at the cathode."),
                pq("A substance that conducts electricity only when molten or dissolved is an", listOf("insulator", "electrode", "alloy", "electrolyte"), 3, "Mobile ions in the molten or dissolved state carry the current.")
            ),
            introduction = "Electrolysis uses electrical energy to drive a chemical change that would not happen on its own. It explains how reactive metals are extracted and how chlorine and sodium hydroxide are produced.",
            detailedExplanation = "An electrolyte contains mobile ions, so it conducts when molten or dissolved. In an electrolytic cell the cathode is the negative electrode and the anode is the positive electrode. Positive ions move to the cathode and are reduced, while negative ions move to the anode and are oxidised. When several ions are present, the rule of preferential discharge decides which one is released first, based on position in the electrochemical series and concentration. The amount of substance produced depends on the quantity of charge passed, given by Q = I × t. These ideas link directly to large-scale industry, where electrolysis is used to extract aluminium and to make chlorine and hydrogen."
        ),

        "SS2|First Term|Electrochemical Cells" to LessonTemplate(
            subtopics = listOf(
                "Electrochemical cells and the galvanic cell",
                "The standard hydrogen electrode",
                "Standard electrode potentials",
                "The electrochemical series",
                "Calculating the emf of a cell"
            ),
            objectives = listOf(
                "Describe the structure of a simple electrochemical cell",
                "Explain the function of the standard hydrogen electrode",
                "Use standard electrode potentials to predict the direction of a reaction",
                "Calculate the emf of a cell from two electrode potentials"
            ),
            definitions = listOf(
                "Electrochemical cell" to "A device that converts chemical energy into electrical energy from a spontaneous redox reaction.",
                "Standard electrode potential" to "The potential of a half-cell measured against the standard hydrogen electrode under standard conditions.",
                "Standard hydrogen electrode" to "The reference half-cell, assigned a potential of exactly 0.00 V.",
                "Electromotive force (emf)" to "The maximum potential difference between the two electrodes of a cell.",
                "Salt bridge" to "A connection that allows ions to move between half-cells and completes the circuit."
            ),
            formulas = listOf(
                "Cell emf" to "E°cell = E°(cathode) − E°(anode)",
                "Spontaneous condition" to "E°cell is positive for a spontaneous reaction"
            ),
            workedExamples = listOf(
                we(
                    "Finding the emf of a zinc–copper cell",
                    "Given E°(Zn²⁺/Zn) = −0.76 V and E°(Cu²⁺/Cu) = +0.34 V, calculate the cell emf and name the cathode.",
                    listOf(
                        "The more positive potential is the cathode: copper, +0.34 V.",
                        "The more negative potential is the anode: zinc, −0.76 V.",
                        "Use E°cell = E°(cathode) − E°(anode).",
                        "E°cell = 0.34 − (−0.76) = +1.10 V, so the reaction is spontaneous."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a higher numerical value means the electrode is an anode; the more negative electrode is the anode.",
                "Forgetting that the standard hydrogen electrode is fixed at 0.00 V as the reference."
            ),
            examTips = listOf(
                "Write the two electrode potentials, identify cathode and anode, then subtract in the order cathode minus anode.",
                "A positive emf confirms the reaction proceeds as written."
            ),
            practice = listOf(
                pq("In a simple electrochemical cell, the electrode with the more positive potential is the", listOf("anode", "salt bridge", "electrolyte", "cathode"), 3, "The more positive electrode is the cathode, where reduction occurs."),
                pq("The standard hydrogen electrode is assigned a potential of", listOf("+1.00 V", "0.00 V", "−1.00 V", "+0.76 V"), 1, "It is the fixed reference at 0.00 V."),
                pq("The function of the salt bridge in a cell is to", listOf("complete the circuit by allowing ion movement", "carry electrons", "store charge", "act as a cathode"), 0, "The salt bridge lets ions move and keeps the circuit complete."),
                pq("For a spontaneous cell reaction the emf is", listOf("negative", "zero", "positive", "infinite"), 2, "A positive emf shows the reaction is spontaneous as written.")
            ),
            introduction = "Electrochemical cells turn the energy of a redox reaction into useful electricity. The same ideas explain how batteries work and why some metals are more reactive than others.",
            detailedExplanation = "An electrochemical cell produces electricity from a spontaneous redox reaction by separating the two half-reactions. Oxidation happens at the anode and reduction at the cathode, and a salt bridge allows ions to move between the half-cells so the circuit stays complete. Each half-cell is described by a standard electrode potential, measured against the standard hydrogen electrode, which is given a value of exactly 0.00 V. Comparing two potentials shows which electrode is the cathode and which is the anode. The overall emf is found by subtracting the anode potential from the cathode potential, and a positive value confirms the reaction is spontaneous. This framework underpins the working of batteries and the electrochemical series."
        ),

        "SS2|First Term|Corrosion and Rusting" to LessonTemplate(
            subtopics = listOf(
                "Corrosion of metals",
                "Rusting of iron",
                "Conditions necessary for rusting",
                "Prevention of rusting",
                "Sacrificial protection"
            ),
            objectives = listOf(
                "Define corrosion and rusting",
                "State the two conditions needed for iron to rust",
                "Describe methods of preventing rusting",
                "Explain sacrificial protection in terms of the reactivity series"
            ),
            definitions = listOf(
                "Corrosion" to "The slow wearing away of a metal by chemical reaction with its environment.",
                "Rusting" to "The corrosion of iron forming hydrated iron(III) oxide.",
                "Rust" to "The reddish-brown hydrated iron(III) oxide formed when iron corrodes.",
                "Galvanising" to "Coating iron with zinc to prevent rusting.",
                "Sacrificial protection" to "Protecting a metal by attaching a more reactive metal that corrodes instead."
            ),
            formulas = listOf(
                "Rust formation" to "iron + oxygen + water → hydrated iron(III) oxide",
                "Sacrificial metal" to "a metal higher in the reactivity series than iron, e.g. zinc or magnesium"
            ),
            workedExamples = listOf(
                we(
                    "Why zinc protects iron",
                    "Explain how galvanising protects an iron pipe, even when the coating is scratched.",
                    listOf(
                        "Zinc is higher than iron in the reactivity series.",
                        "When the coating is intact it simply excludes oxygen and water.",
                        "If the coating is scratched, zinc still corrodes first because it is more reactive.",
                        "Zinc therefore acts as a sacrificial metal and the iron is protected."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking only oxygen is needed for rusting — both oxygen and water are required.",
                "Believing painting protects even a scratched surface; a coating only works while it stays intact."
            ),
            examTips = listOf(
                "For rusting questions, always name both water and oxygen as essential.",
                "When explaining protection, state whether the method excludes air and water or uses sacrificial action."
            ),
            practice = listOf(
                pq("Iron rusts in the presence of", listOf("oxygen only", "water only", "both oxygen and water", "carbon dioxide"), 2, "Both oxygen and water are needed for rusting."),
                pq("Galvanising protects iron by coating it with", listOf("tin", "copper", "zinc", "silver"), 2, "Zinc is more reactive than iron and protects it sacrificially."),
                pq("Sacrificial protection works when the attached metal is", listOf("less reactive than iron", "more reactive than iron", "equal in reactivity", "a non-metal"), 1, "A more reactive metal corrodes in place of the iron."),
                pq("Rust is chemically", listOf("hydrated iron(III) oxide", "iron sulphate", "iron carbonate", "iron chloride"), 0, "Rust is hydrated iron(III) oxide.")
            ),
            introduction = "Corrosion slowly destroys metals, and the rusting of iron is one of the most costly chemical problems in the world. Understanding why it happens makes it possible to stop it.",
            detailedExplanation = "Corrosion is the gradual attack of a metal by substances in its surroundings. For iron the important case is rusting, which requires both oxygen and water. The product is hydrated iron(III) oxide, a soft reddish-brown solid that flakes away and exposes fresh iron beneath. Because both air and water are needed, keeping them away prevents rusting, and methods include painting, oiling and coating with a non-reactive metal such as tin. Galvanising uses zinc, which not only forms a barrier but also protects the iron sacrificially if the coating is broken, because zinc is the more reactive metal. Choosing a method depends on cost, appearance and whether the metal might be scratched in use."
        ),

        "SS2|First Term|Solubility" to LessonTemplate(
            subtopics = listOf(
                "Solute, solvent and solution",
                "Saturated and unsaturated solutions",
                "Solubility and temperature",
                "Solubility curves",
                "Solubility of gases"
            ),
            objectives = listOf(
                "Define solute, solvent, solution and solubility",
                "Distinguish a saturated solution from an unsaturated solution",
                "Describe how solubility changes with temperature",
                "Interpret a solubility curve"
            ),
            definitions = listOf(
                "Solute" to "The substance that dissolves in a solvent.",
                "Solvent" to "The liquid in which a solute dissolves.",
                "Solution" to "A homogeneous mixture of a solute dissolved in a solvent.",
                "Solubility" to "The mass of solute that dissolves in 100 g of solvent to form a saturated solution at a given temperature.",
                "Saturated solution" to "A solution that cannot dissolve any more solute at that temperature."
            ),
            formulas = listOf(
                "Solubility" to "solubility = (mass of solute ÷ mass of solvent) × 100 g"
            ),
            workedExamples = listOf(
                we(
                    "Using a solubility curve",
                    "The solubility of potassium nitrate is 60 g per 100 g water at 40 °C. What mass dissolves in 250 g of water at that temperature?",
                    listOf(
                        "Read the solubility at 40 °C from the curve: 60 g per 100 g water.",
                        "Scale for the mass of water used: 250 g is 2.5 times 100 g.",
                        "Multiply: 60 × 2.5 = 150 g.",
                        "So 150 g of potassium nitrate dissolves in 250 g of water at 40 °C."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking solubility always rises with temperature — it does for most solids, but gases dissolve less as the temperature rises.",
                "Believing a saturated solution is always concentrated; a sparingly soluble salt can be saturated yet dilute."
            ),
            examTips = listOf(
                "Quote solubility per 100 g of solvent and state the temperature, since solubility changes with temperature.",
                "When using a curve, read across to the number scale for the required temperature first."
            ),
            practice = listOf(
                pq("The solubility of a substance is the mass that dissolves in", listOf("100 g of solvent", "100 g of solution", "1 dm³ of solute", "100 g of solute"), 0, "Solubility is defined per 100 g of solvent."),
                pq("For most solids, solubility as temperature increases", listOf("decreases", "increases", "stays the same", "doubles exactly"), 1, "Most solids dissolve more as temperature rises."),
                pq("As the temperature of water rises, the solubility of a gas such as oxygen", listOf("increases", "stays constant", "decreases", "becomes infinite"), 2, "Warm water holds less dissolved gas."),
                pq("A solution that cannot dissolve more solute at a given temperature is", listOf("dilute", "saturated", "unsaturated", "supercooled"), 1, "A saturated solution has reached its solubility limit.")
            ),
            introduction = "Solubility tells us how much of a substance will dissolve in a given amount of solvent, and it explains many everyday and laboratory observations. Its dependence on temperature is especially useful for purification.",
            detailedExplanation = "When a solute dissolves in a solvent it forms a homogeneous mixture called a solution. The amount that will dissolve is not unlimited, and the maximum that can dissolve in 100 g of solvent at a given temperature is the solubility. A solution holding this maximum is saturated, while one that can still dissolve more is unsaturated. For most solids, solubility increases as temperature rises, and this behaviour is shown on a solubility curve. Gases behave differently and become less soluble in warm water, which is why a fizzy drink goes flat faster when warm. Differences in solubility at different temperatures are used in crystallisation and recrystallisation to obtain pure solids."
        ),

        "SS2|First Term|Chemical Equilibrium" to LessonTemplate(
            subtopics = listOf(
                "Reversible reactions",
                "Dynamic equilibrium",
                "Le Chatelier's principle",
                "The Haber process",
                "Effects of catalysts"
            ),
            objectives = listOf(
                "Define a reversible reaction and dynamic equilibrium",
                "State Le Chatelier's principle",
                "Predict the effect of temperature, pressure and concentration on an equilibrium",
                "Explain the role of a catalyst in an equilibrium"
            ),
            definitions = listOf(
                "Reversible reaction" to "A reaction in which the products can react to reform the reactants.",
                "Dynamic equilibrium" to "The state of a closed system in which the forward and reverse reactions proceed at equal rates.",
                "Le Chatelier's principle" to "If a system at equilibrium is disturbed, the position shifts to oppose the disturbance.",
                "Equilibrium constant" to "A value relating the concentrations of products and reactants at equilibrium."
            ),
            formulas = listOf(
                "Equilibrium constant" to "Kc = [products] / [reactants], each raised to its stoichiometric power",
                "Haber process" to "N₂ + 3H₂ ⇌ 2NH₃"
            ),
            workedExamples = listOf(
                we(
                    "Effect of pressure on the Haber equilibrium",
                    "For N₂ + 3H₂ ⇌ 2NH₃, predict the effect of increasing the pressure.",
                    listOf(
                        "Count moles of gas: reactants 1 + 3 = 4; products 2.",
                        "Increasing the pressure favours the side with fewer gas molecules.",
                        "The forward reaction produces fewer molecules, so equilibrium moves right.",
                        "More ammonia is therefore formed."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking reactions stop at equilibrium — both directions continue at equal rates.",
                "Believing a catalyst shifts the equilibrium position; it only shortens the time to reach it."
            ),
            examTips = listOf(
                "Answer in three parts: the direction of shift, the reason, and the effect on yield.",
                "Count gaseous moles on each side before judging the effect of pressure."
            ),
            practice = listOf(
                pq("At dynamic equilibrium the rates of the forward and reverse reactions are", listOf("equal", "zero", "unequal", "constantly changing"), 0, "The two rates are equal, so concentrations remain constant."),
                pq("A catalyst at equilibrium", listOf("increases the yield", "shifts the position right", "reduces the time to reach equilibrium", "shifts the position left"), 2, "A catalyst speeds up both directions equally and does not change the yield."),
                pq("Increasing the pressure in a gaseous equilibrium favours the side with", listOf("more gas molecules", "equal molecules", "no molecules", "fewer gas molecules"), 3, "Higher pressure shifts the equilibrium toward fewer gas molecules."),
                pq("For the exothermic reaction N₂ + 3H₂ ⇌ 2NH₃, raising the temperature", listOf("increases the yield of ammonia", "decreases the yield of ammonia", "has no effect", "stops the reaction"), 1, "The equilibrium shifts left to absorb the added heat, lowering the yield.")
            ),
            introduction = "Many reactions do not go to completion but settle into a balance called equilibrium. Understanding this balance is central to controlling industrial processes for the best possible yield.",
            detailedExplanation = "A reversible reaction can proceed in both directions, and in a closed system the two directions eventually reach a state called dynamic equilibrium. At this point the forward and reverse reactions occur at equal rates, so the concentrations of reactants and products stay constant even though both reactions continue. Le Chatelier's principle predicts how the position of equilibrium responds to change: the system shifts to oppose the disturbance. Raising the pressure favours the side with fewer gas molecules, while raising the temperature favours the endothermic direction. A catalyst does not change the position of equilibrium but helps it be reached more quickly. These ideas guide the choice of conditions in processes such as the manufacture of ammonia."
        ),

        "SS2|First Term|Revision and Examination" to LessonTemplate(
            subtopics = listOf(
                "Structuring answers to theory questions",
                "Handling calculations and units",
                "Using the periodic and reactivity tables",
                "Reading apparatus and data questions",
                "Common examination pitfalls"
            ),
            objectives = listOf(
                "Plan and structure answers to earn full marks",
                "Apply units consistently in calculations",
                "Use key chemistry tables when answering questions",
                "Recognise and avoid common examination errors"
            ),
            definitions = listOf(
                "Working" to "The clear sequence of steps showing how an answer is obtained.",
                "Significant figures" to "The number of meaningful digits recorded in a measured or calculated value.",
                "Concordant titres" to "Titre readings that agree closely with one another.",
                "Command word" to "The instruction in a question, such as state, explain or calculate, that fixes the depth of answer."
            ),
            formulas = listOf(
                "Moles" to "n = m ÷ M",
                "Charge" to "Q = I × t",
                "Cell emf" to "E°cell = E°(cathode) − E°(anode)"
            ),
            workedExamples = listOf(
                we(
                    "Answering an 'explain' question fully",
                    "Explain why sodium reacts more vigorously with water than magnesium.",
                    listOf(
                        "Identify the command word: explain, so a reason is required, not just a statement.",
                        "Compare their positions in the reactivity series and the periodic table.",
                        "Sodium loses one outer electron more easily than magnesium loses two.",
                        "So sodium forms its ion faster, releasing energy more rapidly, and reacts more vigorously."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a longer answer always scores more — only relevant, scientific points earn marks.",
                "Ignoring units in calculations, which loses method marks even when the number is right."
            ),
            examTips = listOf(
                "Underline the command word and the number of marks before you begin to write.",
                "Show every step of a calculation with units; examiners award method marks even if the final figure slips."
            ),
            practice = listOf(
                pq("A question beginning with 'state' requires you to", listOf("give a detailed reason", "calculate a value", "write the required fact briefly", "draw a graph"), 2, "The command word 'state' asks for a brief factual response."),
                pq("In an examination the best way to reduce lost marks in calculations is to", listOf("skip units", "show working with units", "guess the answer", "round very early"), 1, "Showing working with units secures method marks."),
                pq("Concordant titres are those that", listOf("agree closely with each other", "differ widely", "are the highest values", "are the lowest values"), 0, "Concordant titres lie within a small range of each other."),
                pq("The command word that asks for a reasoned account is", listOf("state", "list", "explain", "name"), 2, "'Explain' requires a reason, not just a fact.")
            ),
            introduction = "Examination success in chemistry comes from knowing the content and from presenting it clearly. Good technique, such as reading command words and showing working, turns knowledge into marks.",
            detailedExplanation = "Revision is most effective when it is active and organised. Start each answer by noting the command word and the number of marks, because these decide how much detail is expected. In calculations, write the formula, substitute the values and carry the units through every line so the examiner can follow the method. Recall the key tables, such as the periodic table and the reactivity series, because questions often ask you to use them to predict behaviour. Present definitions in precise scientific language and support explanations with at least one relevant example. Finally, practise reading data and apparatus questions carefully, as small slips in units or wording are a common source of lost marks."
        ),

        "SS2|First Term|Electron Configuration and Periodic Trends" to LessonTemplate(
            subtopics = listOf(
                "Filling order of electrons",
                "Electron configuration of the first 20 elements",
                "Atomic and ionic radius",
                "Ionisation energy",
                "Trends across periods and down groups"
            ),
            objectives = listOf(
                "Write the electron configuration of an element from its atomic number",
                "Explain the trends in atomic radius across a period and down a group",
                "Define ionisation energy and describe its trend",
                "Relate electron configuration to periodic trends"
            ),
            definitions = listOf(
                "Electron configuration" to "The arrangement of electrons in the shells and energy levels of an atom.",
                "Atomic radius" to "A measure of the size of an atom, often taken as half the distance between two bonded atoms.",
                "Ionisation energy" to "The energy needed to remove one mole of electrons from one mole of gaseous atoms.",
                "Shielding effect" to "The reduction in the pull of the nucleus on outer electrons caused by inner electrons."
            ),
            formulas = listOf(
                "Shell capacity" to "2, 8, 8, 2 for the first twenty elements",
                "Configuration notation" to "e.g. sodium = 2,8,1"
            ),
            workedExamples = listOf(
                we(
                    "Writing the configuration of chlorine",
                    "Chlorine has atomic number 17. Write its electron configuration and predict its group.",
                    listOf(
                        "Fill the shells in order: 2 in the first, 8 in the second.",
                        "That accounts for 10 electrons, leaving 7 for the third shell.",
                        "The configuration is 2,8,7.",
                        "Seven outer electrons place chlorine in Group 7, the halogens."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking atomic radius increases across a period — it decreases because nuclear charge rises while shielding stays roughly constant.",
                "Believing the third shell always empties before it holds 8; the order 2,8,8,2 arises from how the energy levels fill."
            ),
            examTips = listOf(
                "Write configurations in the 2,8,8,2 form for the first twenty elements, which is all that is required at this level.",
                "Explain trends using nuclear charge, shielding and the distance of the outer electrons."
            ),
            practice = listOf(
                pq("The electron configuration of aluminium, atomic number 13, is", listOf("2,8,3", "2,8,2", "2,9,2", "2,7,4"), 0, "2 + 8 + 3 = 13 electrons."),
                pq("Down a group, atomic radius", listOf("decreases", "increases", "stays the same", "becomes zero"), 1, "Extra shells are added, so atoms get larger."),
                pq("Ionisation energy is the energy needed to remove electrons from", listOf("one mole of solid atoms", "one cation", "one mole of molecules", "one mole of gaseous atoms"), 3, "It is defined per mole of gaseous atoms."),
                pq("Across a period from left to right, ionisation energy generally", listOf("decreases", "stays constant", "increases", "drops to zero"), 2, "Rising nuclear charge holds outer electrons more tightly.")
            ),
            introduction = "The way electrons are arranged in an atom decides its position in the periodic table and its trends in size and reactivity. These ideas connect atomic structure to the patterns seen in the table.",
            detailedExplanation = "Electrons occupy shells around the nucleus, and the configuration is written by filling these shells in order of increasing energy. For the first twenty elements the arrangement follows the pattern 2,8,8,2, with the number of outer electrons fixing the group. Moving across a period, the nuclear charge increases while extra electrons enter the same shell and shielding barely changes, so atomic radius falls and ionisation energy rises. Moving down a group, new shells are added, so atoms become larger and outer electrons are lost more easily, which raises the reactivity of the metals. The configuration therefore explains both the structure of the periodic table and the trends that run across and down it."
        ),

        "SS2|First Term|Oxidation Numbers and Redox Balancing" to LessonTemplate(
            subtopics = listOf(
                "Rules for assigning oxidation numbers",
                "Oxidation number in compounds and ions",
                "Identifying redox from oxidation numbers",
                "Balancing simple redox equations",
                "Oxidising and reducing agents"
            ),
            objectives = listOf(
                "Assign oxidation numbers using the standard rules",
                "Use oxidation numbers to identify oxidation and reduction",
                "Balance a simple redox equation by electron transfer",
                "Identify the oxidising and reducing agents in a reaction"
            ),
            definitions = listOf(
                "Oxidation number" to "The charge an atom would carry if the compound were made entirely of ions.",
                "Oxidation" to "An increase in oxidation number caused by the loss of electrons.",
                "Reduction" to "A decrease in oxidation number caused by the gain of electrons.",
                "Disproportionation" to "A reaction in which the same element is both oxidised and reduced."
            ),
            formulas = listOf(
                "Sum rule" to "sum of oxidation numbers = overall charge of the species",
                "Free element" to "oxidation number of an uncombined element = 0"
            ),
            workedExamples = listOf(
                we(
                    "Finding the oxidation number of manganese in MnO₄⁻",
                    "Calculate the oxidation number of manganese in the permanganate ion, MnO₄⁻.",
                    listOf(
                        "Oxygen is normally −2, and there are four oxygen atoms, giving −8 in total.",
                        "Let the oxidation number of manganese be x.",
                        "The total must equal the charge on the ion, −1: x + (−8) = −1.",
                        "So x = +7, and manganese has an oxidation number of +7."
                    )
                )
            ),
            misconceptions = listOf(
                "Forgetting that an uncombined element such as O₂ or Cl₂ has an oxidation number of zero.",
                "Thinking the oxidation number always equals the ionic charge; in covalent compounds it is a formal value, not a real charge."
            ),
            examTips = listOf(
                "Remember the usual values: hydrogen +1, oxygen −2, and the sum equals the overall charge.",
                "Show the oxidation number of each element before and after to prove which is oxidised and which is reduced."
            ),
            practice = listOf(
                pq("The oxidation number of sulphur in H₂SO₄ is", listOf("+2", "+4", "+6", "−2"), 2, "2(+1) + x + 4(−2) = 0 gives x = +6."),
                pq("The oxidation number of an uncombined element such as O₂ is", listOf("0", "−2", "+2", "+1"), 0, "Free elements are assigned zero."),
                pq("If the oxidation number of an element increases during a reaction, the element has been", listOf("reduced", "oxidised", "unchanged", "precipitated"), 1, "An increase in oxidation number means loss of electrons, which is oxidation."),
                pq("The oxidation number of manganese in MnO₂ is", listOf("+2", "+7", "−4", "+4"), 3, "x + 2(−2) = 0 gives x = +4.")
            ),
            introduction = "Oxidation numbers give a bookkeeping method for electron transfer, letting us analyse redox reactions even when the bonding is covalent. They also make redox equations easier to balance.",
            detailedExplanation = "An oxidation number is the charge an atom would carry if a compound were fully ionic, and it is assigned using a few dependable rules. Free elements have zero, hydrogen is normally plus one, oxygen is normally minus two, and the sum of all oxidation numbers equals the overall charge. Comparing oxidation numbers before and after a reaction reveals which element is oxidised, through an increase, and which is reduced, through a decrease. These values also allow redox equations to be balanced by matching the total electrons lost with the total electrons gained. The species that is oxidised is the reducing agent, and the species that is reduced is the oxidising agent. Occasionally one element is both oxidised and reduced, a case called disproportionation."
        ),

        "SS2|First Term|Electrolysis: Faraday Ideas (Introductory)" to LessonTemplate(
            subtopics = listOf(
                "Quantity of charge and current",
                "Faraday's first law of electrolysis",
                "Faraday's second law of electrolysis",
                "The Faraday constant",
                "Simple electrolysis calculations"
            ),
            objectives = listOf(
                "Calculate the quantity of charge passed from current and time",
                "State Faraday's first law of electrolysis",
                "State Faraday's second law of electrolysis",
                "Use the Faraday constant in a simple calculation"
            ),
            definitions = listOf(
                "Quantity of charge" to "The product of current and the time for which it flows, measured in coulombs.",
                "Faraday's first law" to "The mass of a substance deposited at an electrode is proportional to the quantity of charge passed.",
                "Faraday's second law" to "For the same quantity of charge, the masses of different elements deposited are proportional to their equivalent masses.",
                "Faraday constant" to "The charge on one mole of electrons, equal to about 96500 coulombs per mole."
            ),
            formulas = listOf(
                "Quantity of charge" to "Q = I × t",
                "Moles of electrons" to "n(e⁻) = Q ÷ 96500",
                "Mass deposited" to "m = (Q ÷ 96500) × (molar mass ÷ electrons per ion)"
            ),
            workedExamples = listOf(
                we(
                    "Mass of copper deposited",
                    "A current of 2.0 A flows for 965 s through copper(II) sulphate solution. Calculate the mass of copper deposited. (Cu = 64)",
                    listOf(
                        "Find the charge: Q = I × t = 2.0 × 965 = 1930 C.",
                        "Moles of electrons = 1930 ÷ 96500 = 0.0200 mol.",
                        "Copper(II) needs 2 electrons per atom: Cu²⁺ + 2e⁻ → Cu.",
                        "Moles of copper = 0.0200 ÷ 2 = 0.0100 mol, so mass = 0.0100 × 64 = 0.64 g."
                    )
                )
            ),
            misconceptions = listOf(
                "Believing the mass deposited depends only on the current; the time the current flows matters just as much.",
                "Forgetting that the number of electrons per ion must be used when converting charge into mass."
            ),
            examTips = listOf(
                "Always write Q = I × t first, then divide by 96500 to obtain the moles of electrons.",
                "State the half-equation so the number of electrons per ion is clear."
            ),
            practice = listOf(
                pq("The quantity of charge passed when a current of 3 A flows for 20 s is", listOf("60 C", "23 C", "0.15 C", "600 C"), 0, "Q = I × t = 3 × 20 = 60 C."),
                pq("The Faraday constant is approximately", listOf("9650 C/mol", "96500 C/mol", "965000 C/mol", "96.5 C/mol"), 1, "One mole of electrons carries about 96500 coulombs."),
                pq("Faraday's first law states that the mass deposited is proportional to", listOf("the temperature", "the colour of the solution", "the quantity of charge passed", "the volume of the cell"), 2, "Mass deposited varies directly with the charge passed."),
                pq("A current of 1 A flowing for 96500 s passes how many moles of electrons?", listOf("0.5 mol", "2 mol", "96500 mol", "1 mol"), 3, "Moles of electrons = Q ÷ 96500 = 1 mol.")
            ),
            introduction = "Faraday's laws of electrolysis connect the electricity used to the amount of chemical change produced. They allow chemists to predict and to calculate exactly how much substance forms at an electrode.",
            detailedExplanation = "The starting point is the quantity of charge, found by multiplying current by time, Q = I × t. Faraday's first law states that the mass deposited at an electrode is directly proportional to this charge. Faraday's second law notes that, for the same charge, the masses of different elements set free are proportional to their equivalent masses. The bridge between charge and amount of substance is the Faraday constant, about 96500 coulombs per mole of electrons. To find the mass deposited, divide the charge by 96500 to get the moles of electrons, then divide by the number of electrons needed per ion before multiplying by the molar mass. These relationships make electrolysis a controllable industrial tool, since the amount of product can be set by choosing the current and the time."
        ),

        "SS2|First Term|Metal Reactivity Series" to LessonTemplate(
            subtopics = listOf(
                "Order of reactivity of common metals",
                "Reactions of metals with water and acids",
                "Displacement reactions",
                "Extraction of metals and the series",
                "Uses of the reactivity series"
            ),
            objectives = listOf(
                "State the order of the reactivity series for common metals",
                "Describe the reactions of metals with water and acids",
                "Predict displacement reactions using the series",
                "Relate the series to methods of metal extraction"
            ),
            definitions = listOf(
                "Reactivity series" to "A list of metals arranged in order of decreasing chemical reactivity.",
                "Displacement reaction" to "A reaction in which a more reactive metal takes the place of a less reactive metal in a compound.",
                "Unreactive metal" to "A metal such as gold that resists reaction with water, acids and the atmosphere.",
                "Sacrificial metal" to "A more reactive metal used to protect a less reactive one by corroding in its place."
            ),
            formulas = listOf(
                "Series (most to least reactive)" to "K, Na, Ca, Mg, Al, Zn, Fe, Pb, Cu, Ag, Au",
                "Displacement rule" to "more reactive metal + salt of a less reactive metal → salt of the more reactive metal + the less reactive metal"
            ),
            workedExamples = listOf(
                we(
                    "Predicting a displacement reaction",
                    "Will zinc displace copper from copper(II) sulphate solution? Explain.",
                    listOf(
                        "Locate the metals in the reactivity series: zinc is above copper.",
                        "A more reactive metal can displace a less reactive one from its salt.",
                        "So zinc displaces copper: Zn + CuSO₄ → ZnSO₄ + Cu.",
                        "The blue colour fades as brown copper is deposited and the solution becomes colourless."
                    )
                )
            ),
            misconceptions = listOf(
                "Thinking a less reactive metal such as copper will displace zinc — only a more reactive metal can displace a less reactive one.",
                "Believing all metals react with cold water; many, such as copper and gold, do not react at all."
            ),
            examTips = listOf(
                "Learn the series from potassium to gold; questions often ask you to use it to predict reactivity.",
                "Link the position of a metal in the series to its method of extraction, from electrolysis to reduction with carbon."
            ),
            practice = listOf(
                pq("Which metal is the most reactive?", listOf("Copper", "Zinc", "Potassium", "Iron"), 2, "Potassium heads the reactivity series."),
                pq("A metal that does not react with dilute acids is", listOf("magnesium", "zinc", "calcium", "copper"), 3, "Copper is below hydrogen, so it does not displace it from dilute acids."),
                pq("Zinc is added to copper(II) sulphate solution. The reaction that occurs is a", listOf("neutralisation", "displacement", "decomposition", "combination"), 1, "Zinc displaces the less reactive copper from its salt."),
                pq("The most reactive metals are extracted by", listOf("electrolysis of their molten compounds", "reduction with carbon", "heating alone", "adding water"), 0, "Very reactive metals need electrolysis because carbon cannot reduce them.")
            ),
            introduction = "The reactivity series ranks metals by how readily they react, and it predicts a wide range of behaviour. It explains displacement reactions and guides the choice of method for extracting each metal.",
            detailedExplanation = "The reactivity series arranges metals from the most reactive, such as potassium and sodium, down to the least reactive, such as gold. The most reactive metals react vigorously with cold water, those in the middle react with steam or dilute acids, and the least reactive hardly react at all. A more reactive metal can displace a less reactive one from a solution of its salt, which is a useful test for comparing reactivity. The series also governs extraction: very reactive metals are obtained by electrolysis of their molten compounds, while less reactive metals are extracted by heating with carbon. Attaching a more reactive metal to protect a less reactive one is called sacrificial protection. Learning the order therefore gives a single key to many reactions."
        )
    )
}
