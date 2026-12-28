package com.chemai.learn.chem.content.practical

/**
 * A single senior-secondary practical, written the way it is examined: aim,
 * apparatus, procedure, expected observations, the conclusion the examiner
 * wants and the precautions that earn method marks. All offline static content.
 */
data class PracticalExperiment(
    val title: String,
    val aim: String,
    val apparatus: List<String>,
    val procedure: List<String>,
    val observations: List<String>,
    val conclusion: String,
    val precautions: List<String>
)

/**
 * The offline practical-chemistry learning module: the standard WAEC/NECO/JAMB
 * laboratory exercises, plus the safety and technique notes that the practical
 * paper rewards. Purely static data — no network required.
 */
object PracticalGuide {

    /** Golden rules that apply to every practical question. */
    val generalTips: List<String> = listOf(
        "Read the whole question before touching any apparatus, and identify exactly what is to be measured or identified.",
        "Record observations, not explanations: write what you SEE (colour, gas, precipitate, heat) before you interpret it.",
        "Give the state and colour of every substance you name (for example, 'a white precipitate', 'a colourless gas').",
        "Never taste or smell a chemical directly; waft vapours gently towards you if instructed.",
        "Carry out the required tests in the order given and use separate test tubes so results cannot be confused.",
        "State a balanced equation whenever a reaction is asked for, and show the ionic equation if the question says 'ionic'.",
        "Mention the temperature and the condition (dilute/concentrated, warm/cold) because they change the observation."
    )

    /** Common hazards and the matching control measure. */
    val safetyRules: List<Pair<String, String>> = listOf(
        "Concentrated acids and alkalis" to "Wear goggles, pour acid into water (never the reverse) and wash spills with plenty of water.",
        "Flammable liquids (ethanol, ether)" to "Keep away from flames and use a water bath for heating.",
        "Toxic gases (SO₂, Cl₂, H₂S, NO₂)" to "Work in a fume cupboard or a well-ventilated space and never smell directly.",
        "Broken glass and hot apparatus" to "Use tongs or heat-proof mats and clear broken glass with a dustpan, never bare hands.",
        "Heating a liquid in a test tube" to "Point the mouth of the tube away from yourself and others and heat gently with shaking."
    )

    val experiments: List<PracticalExperiment> = listOf(
        PracticalExperiment(
            title = "Acid–base titration",
            aim = "To determine the concentration of a given solution of a base (or acid) by titration against a standard solution.",
            apparatus = listOf("Burette and stand", "Pipette (25 cm³)", "Conical flask", "Methyl orange or phenolphthalein", "Standard acid/base"),
            procedure = listOf(
                "Rinse the burette with the solution it will contain, then fill it and remove the air bubble from the jet.",
                "Pipette 25.0 cm³ of the solution of unknown concentration into a clean conical flask.",
                "Add 2–3 drops of indicator and swirl to mix.",
                "Run the solution from the burette into the flask, swirling, until the indicator changes colour permanently at the endpoint.",
                "Record the final reading and repeat until you obtain concordant titres (within 0.10 cm³)."
            ),
            observations = listOf(
                "A sharp, permanent colour change of the indicator marks the endpoint.",
                "Methyl orange goes from yellow to pink when acid is added to a base; phenolphthalein goes from pink to colourless."
            ),
            conclusion = "Average the concordant titres and use the balanced equation and the mole ratio (n = CV) to calculate the unknown concentration.",
            precautions = listOf(
                "Read the burette at eye level and record to two decimal places.",
                "Remove the funnel from the burette before reading.",
                "Use the same indicator each time and add only 2–3 drops."
            )
        ),
        PracticalExperiment(
            title = "Qualitative analysis of cations",
            aim = "To identify the cations present in an unknown salt solution using sodium hydroxide and ammonia solutions.",
            apparatus = listOf("Test tubes", "Droppers", "NaOH solution", "Aqueous ammonia", "Litmus paper"),
            procedure = listOf(
                "Add a little NaOH solution to a portion of the sample and warm gently; note any gas and its smell.",
                "Record the colour of any precipitate and test it with litmus.",
                "Add excess NaOH and note whether the precipitate dissolves.",
                "Repeat with aqueous ammonia, adding it drop by drop and then in excess."
            ),
            observations = listOf(
                "White precipitate soluble in excess NaOH and in excess ammonia → Zn²⁺.",
                "White precipitate soluble in excess NaOH but insoluble in excess ammonia → Al³⁺ or Pb²⁺.",
                "Blue precipitate insoluble in excess → Cu²⁺.",
                "Green precipitate insoluble in excess → Fe²⁺; reddish-brown precipitate → Fe³⁺.",
                "Gas with a pungent smell that turns red litmus blue → NH₄⁺."
            ),
            conclusion = "Combine the colour, solubility in excess reagent and any gas evolved to name the cation, then support it with the ionic equation for the precipitate.",
            precautions = listOf(
                "Use fresh portions of the sample for each reagent.",
                "Add the reagent drop by drop first, then in excess, and observe the change at each stage.",
                "Waft any gas towards you; never inhale it directly."
            )
        ),
        PracticalExperiment(
            title = "Qualitative analysis of anions",
            aim = "To identify the anions present in an unknown sample.",
            apparatus = listOf("Test tubes", "Dilute and concentrated acids", "BaCl₂, AgNO₃, Pb(NO₃)₂ solutions", "Limewater"),
            procedure = listOf(
                "Add dilute HCl and warm; test any gas with limewater.",
                "Add BaCl₂ solution to a fresh portion acidified with dilute HCl.",
                "Add AgNO₃ solution acidified with dilute HNO₃ to another portion.",
                "Add dilute HNO₃ and a few drops of AgNO₃, then note the precipitate colour."
            ),
            observations = listOf(
                "Effervescence giving a gas that turns limewater milky → CO₃²⁻ or HCO₃⁻.",
                "White precipitate with BaCl₂ insoluble in dilute HCl → SO₄²⁻.",
                "White precipitate with AgNO₃ turning cream in excess → Cl⁻; yellow → I⁻.",
                "Gas with a choking smell and a brown ring/NO₂ with conc. H₂SO₄ and copper → NO₃⁻."
            ),
            conclusion = "Match each observation to its anion and confirm with the correct reagent; write the ionic equation for any precipitate formed.",
            precautions = listOf(
                "Acidify before adding the precipitating reagent to avoid false positives from carbonates.",
                "Use separate portions for each test.",
                "Never add concentrated acid to the whole sample; use only a small portion in a fume cupboard."
            )
        ),
        PracticalExperiment(
            title = "Tests for gases",
            aim = "To identify common gases by simple laboratory tests.",
            apparatus = listOf("Test tubes and delivery tube", "Bunsen burner", "Glowing splint", "Burning splint", "Limewater", "Damp litmus paper"),
            procedure = listOf(
                "Collect the gas by the method suited to its density and solubility.",
                "Bring a glowing splint to the mouth of the tube.",
                "Bring a burning splint or flame near the gas.",
                "Test the gas with damp litmus paper and with limewater."
            ),
            observations = listOf(
                "Relights a glowing splint → oxygen.",
                "Burns with a squeaky pop → hydrogen.",
                "Turns limewater milky → carbon dioxide.",
                "Turns damp red litmus blue and has a pungent smell → ammonia.",
                "Bleaches damp litmus paper → chlorine.",
                "Decolourises acidified KMnO₄ → sulphur dioxide (or an unsaturated gas)."
            ),
            conclusion = "Use the specific test result, not a smell, to name each gas; quote the state and colour of the gas.",
            precautions = listOf(
                "Collect gases in clean, dry tubes for the flame tests.",
                "Hold the splint at the mouth of the tube rather than inside it.",
                "Test for chlorine and sulphur dioxide in a fume cupboard."
            )
        ),
        PracticalExperiment(
            title = "Preparation of a soluble salt",
            aim = "To prepare a pure, dry sample of a soluble salt (for example copper(II) sulphate) from an acid and an insoluble base.",
            apparatus = listOf("Beaker", "Stirring rod", "Filter funnel and paper", "Evaporating basin", "Bunsen burner and tripod"),
            procedure = listOf(
                "Warm the acid gently and add the insoluble base in small amounts, stirring, until no more dissolves.",
                "Filter the hot mixture to remove the excess solid base.",
                "Evaporate the filtrate slowly to the point of crystallisation.",
                "Leave the concentrated solution to cool and crystallise, then dry the crystals between filter papers."
            ),
            observations = listOf(
                "The solid base dissolves as it reacts, giving a coloured solution (blue for copper(II) sulphate).",
                "Excess solid remains undissolved once all the acid has reacted.",
                "Crystals form as the saturated solution cools."
            ),
            conclusion = "The excess base ensures all the acid is used up, giving a neutral salt solution; crystallisation then yields the pure salt.",
            precautions = listOf(
                "Add the base in excess to use up all the acid, then filter the excess off.",
                "Evaporate only to the point of crystallisation — do not boil to dryness.",
                "Do not dry the crystals with strong heat, which can decompose them."
            )
        ),
        PracticalExperiment(
            title = "Preparation of an insoluble salt by precipitation",
            aim = "To prepare an insoluble salt (for example barium sulphate or lead(II) iodide) by precipitation.",
            apparatus = listOf("Beakers", "Filter funnel and paper", "Two soluble reactant solutions", "Wash bottle with distilled water"),
            procedure = listOf(
                "Mix measured volumes of two solutions that will form the insoluble salt.",
                "Stir and allow the precipitate to settle.",
                "Filter the mixture to collect the precipitate.",
                "Wash the residue with distilled water and dry it."
            ),
            observations = listOf(
                "A dense precipitate forms immediately (white for BaSO₄, yellow for PbI₂).",
                "The filtrate is the solution of the soluble by-product."
            ),
            conclusion = "The precipitate is the insoluble salt; write the ionic equation for its formation, for example Ba²⁺ + SO₄²⁻ → BaSO₄(s).",
            precautions = listOf(
                "Use equal mole quantities or a slight excess to maximise yield.",
                "Wash with cold distilled water to remove soluble impurities without dissolving the precipitate.",
                "Rinse the funnel stem with distilled water to recover all the precipitate."
            )
        ),
        PracticalExperiment(
            title = "Measurement of the heat of neutralisation",
            aim = "To determine the heat evolved when an acid neutralises a base.",
            apparatus = listOf("Polystyrene cup (calorimeter)", "Thermometer", "Measuring cylinders", "Standard acid and base"),
            procedure = listOf(
                "Measure a known volume of the base into the cup and record its temperature.",
                "Measure an equal volume of acid, note its temperature.",
                "Add the acid to the base, stir gently and record the highest temperature reached.",
                "Calculate the heat evolved using Q = mcΔT and express it per mole of water formed."
            ),
            observations = listOf(
                "The temperature of the mixture rises sharply and then falls.",
                "The maximum temperature gives the true temperature change ΔT."
            ),
            conclusion = "ΔH = −Q/n, where Q = mcΔT from the total mass m, specific heat capacity c and temperature rise ΔT, and n is the moles of water formed.",
            precautions = listOf(
                "Use a polystyrene cup to reduce heat loss to the surroundings.",
                "Record the maximum temperature quickly and stir gently but continuously.",
                "Assume the density and specific heat capacity of the solution are those of water."
            )
        ),
        PracticalExperiment(
            title = "Test for water hardness",
            aim = "To compare the hardness of a sample of water with distilled water.",
            apparatus = listOf("Test tubes or flasks", "Soap solution", "Distilled water", "Sample of tap/well water"),
            procedure = listOf(
                "Add a measured volume of distilled water to one flask and the same volume of the sample to another.",
                "Add soap solution drop by drop, shaking after each addition.",
                "Record the number of drops needed to give a lather that persists for about 30 seconds.",
                "Compare the two values."
            ),
            observations = listOf(
                "Distilled water gives a lather with very few drops of soap.",
                "Hard water needs many more drops and may form a scum before lathering."
            ),
            conclusion = "The water that needs more soap is harder because Ca²⁺ and Mg²⁺ ions react with soap to form an insoluble scum instead of lather.",
            precautions = listOf(
                "Use the same volume of water and the same soap solution for a fair comparison.",
                "Shake each tube the same number of times.",
                "Use distilled water as the control."
            )
        )
    )
}
