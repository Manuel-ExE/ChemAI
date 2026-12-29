package com.chemai.learn.chem.content.exam

/**
 * Permanent, explicit identities for every examination question (Stage 6.2-D.3A).
 *
 * Each constant below is the verbatim legacy id (`"<topicId>#<index>"`) that the
 * position-derived generator produced before D.3A, frozen as a literal. The id of a
 * question is therefore independent of declaration order: reordering practice items,
 * inserting a new item, or replacing a duplicate cannot silently reassign an existing
 * id to different content, so bookmarks and wrong-answer records keep their meaning.
 *
 * Frozen from the bank at commit 3804e08e31feff701f3d3f5d204ad5254e0838d5 (439 questions,
 * 120 topics). Do not edit a value here to reuse an id for new content; new questions
 * get a new, never-before-used id instead (see `QuestionIdentity` in this package).
 */
object QuestionIds {

    /** Every frozen question id, grouped by topic in syllabus order. */
    val all: List<String> = listOf(
        "introduction-to-chemistry|ss1|first-term#0",
        "introduction-to-chemistry|ss1|first-term#1",
        "introduction-to-chemistry|ss1|first-term#2",
        "chemical-industries|ss1|first-term#0",
        "chemical-industries|ss1|first-term#1",
        "chemical-industries|ss1|first-term#2",
        "particulate-nature-of-matter|ss1|first-term#0",
        "particulate-nature-of-matter|ss1|first-term#1",
        "particulate-nature-of-matter|ss1|first-term#2",
        "symbols-formulae-and-equations|ss1|first-term#0",
        "symbols-formulae-and-equations|ss1|first-term#1",
        "symbols-formulae-and-equations|ss1|first-term#2",
        "chemical-combination|ss1|first-term#0",
        "chemical-combination|ss1|first-term#1",
        "chemical-combination|ss1|first-term#2",
        "states-of-matter|ss1|first-term#0",
        "states-of-matter|ss1|first-term#1",
        "states-of-matter|ss1|first-term#2",
        "atomic-structure|ss1|first-term#0",
        "atomic-structure|ss1|first-term#1",
        "atomic-structure|ss1|first-term#2",
        "periodic-table-basics|ss1|first-term#0",
        "periodic-table-basics|ss1|first-term#1",
        "periodic-table-basics|ss1|first-term#2",
        "chemical-bonding|ss1|first-term#0",
        "chemical-bonding|ss1|first-term#1",
        "chemical-bonding|ss1|first-term#2",
        "iupac-nomenclature|ss1|first-term#0",
        "iupac-nomenclature|ss1|first-term#1",
        "iupac-nomenclature|ss1|first-term#2",
        "revision-and-examination|ss1|first-term#0",
        "revision-and-examination|ss1|first-term#1",
        "revision-and-examination|ss1|first-term#2",
        "laboratory-safety-and-hazard-symbols|ss1|first-term#0",
        "laboratory-safety-and-hazard-symbols|ss1|first-term#1",
        "laboratory-safety-and-hazard-symbols|ss1|first-term#2",
        "physical-and-chemical-changes|ss1|first-term#0",
        "physical-and-chemical-changes|ss1|first-term#1",
        "physical-and-chemical-changes|ss1|first-term#2",
        "mixtures-and-pure-substances|ss1|first-term#0",
        "mixtures-and-pure-substances|ss1|first-term#1",
        "mixtures-and-pure-substances|ss1|first-term#2",
        "valency-and-simple-formula-writing|ss1|first-term#0",
        "valency-and-simple-formula-writing|ss1|first-term#1",
        "valency-and-simple-formula-writing|ss1|first-term#2",
        "gas-laws|ss1|second-term#0",
        "gas-laws|ss1|second-term#1",
        "gas-laws|ss1|second-term#2",
        "gas-laws|ss1|second-term#3",
        "mole-concept-and-avogadro-constant|ss1|second-term#0",
        "mole-concept-and-avogadro-constant|ss1|second-term#1",
        "mole-concept-and-avogadro-constant|ss1|second-term#2",
        "mole-concept-and-avogadro-constant|ss1|second-term#3",
        "separation-techniques|ss1|second-term#0",
        "separation-techniques|ss1|second-term#1",
        "separation-techniques|ss1|second-term#2",
        "separation-techniques|ss1|second-term#3",
        "acids|ss1|second-term#0",
        "acids|ss1|second-term#1",
        "acids|ss1|second-term#2",
        "acids|ss1|second-term#3",
        "bases-and-salts|ss1|second-term#0",
        "bases-and-salts|ss1|second-term#1",
        "bases-and-salts|ss1|second-term#2",
        "bases-and-salts|ss1|second-term#3",
        "ph-and-indicators|ss1|second-term#0",
        "ph-and-indicators|ss1|second-term#1",
        "ph-and-indicators|ss1|second-term#2",
        "ph-and-indicators|ss1|second-term#3",
        "water-and-hardness|ss1|second-term#0",
        "water-and-hardness|ss1|second-term#1",
        "water-and-hardness|ss1|second-term#2",
        "water-and-hardness|ss1|second-term#3",
        "solubility-and-crystallization|ss1|second-term#0",
        "solubility-and-crystallization|ss1|second-term#1",
        "solubility-and-crystallization|ss1|second-term#2",
        "solubility-and-crystallization|ss1|second-term#3",
        "revision-and-examination|ss1|second-term#0",
        "revision-and-examination|ss1|second-term#1",
        "revision-and-examination|ss1|second-term#2",
        "revision-and-examination|ss1|second-term#3",
        "relative-atomic-mass-and-formula-mass|ss1|second-term#0",
        "relative-atomic-mass-and-formula-mass|ss1|second-term#1",
        "relative-atomic-mass-and-formula-mass|ss1|second-term#2",
        "relative-atomic-mass-and-formula-mass|ss1|second-term#3",
        "empirical-and-molecular-formulae|ss1|second-term#0",
        "empirical-and-molecular-formulae|ss1|second-term#1",
        "empirical-and-molecular-formulae|ss1|second-term#2",
        "empirical-and-molecular-formulae|ss1|second-term#3",
        "concentration-of-solutions|ss1|second-term#0",
        "concentration-of-solutions|ss1|second-term#1",
        "concentration-of-solutions|ss1|second-term#2",
        "concentration-of-solutions|ss1|second-term#3",
        "indicators-and-neutralisation|ss1|second-term#0",
        "indicators-and-neutralisation|ss1|second-term#1",
        "indicators-and-neutralisation|ss1|second-term#2",
        "indicators-and-neutralisation|ss1|second-term#3",
        "carbon-and-its-compounds|ss1|third-term#0",
        "carbon-and-its-compounds|ss1|third-term#1",
        "carbon-and-its-compounds|ss1|third-term#2",
        "carbon-and-its-compounds|ss1|third-term#3",
        "allotropes-of-carbon|ss1|third-term#0",
        "allotropes-of-carbon|ss1|third-term#1",
        "allotropes-of-carbon|ss1|third-term#2",
        "allotropes-of-carbon|ss1|third-term#3",
        "coal-and-coke|ss1|third-term#0",
        "coal-and-coke|ss1|third-term#1",
        "coal-and-coke|ss1|third-term#2",
        "coal-and-coke|ss1|third-term#3",
        "carbon-oxides-and-carbonates|ss1|third-term#0",
        "carbon-oxides-and-carbonates|ss1|third-term#1",
        "carbon-oxides-and-carbonates|ss1|third-term#2",
        "carbon-oxides-and-carbonates|ss1|third-term#3",
        "hydrocarbons|ss1|third-term#0",
        "hydrocarbons|ss1|third-term#1",
        "hydrocarbons|ss1|third-term#2",
        "hydrocarbons|ss1|third-term#3",
        "crude-oil-and-natural-gas|ss1|third-term#0",
        "crude-oil-and-natural-gas|ss1|third-term#1",
        "crude-oil-and-natural-gas|ss1|third-term#2",
        "crude-oil-and-natural-gas|ss1|third-term#3",
        "chemical-industries|ss1|third-term#0",
        "chemical-industries|ss1|third-term#1",
        "chemical-industries|ss1|third-term#2",
        "chemical-industries|ss1|third-term#3",
        "fertilizers-and-plastics|ss1|third-term#0",
        "fertilizers-and-plastics|ss1|third-term#1",
        "fertilizers-and-plastics|ss1|third-term#2",
        "fertilizers-and-plastics|ss1|third-term#3",
        "metallurgy|ss1|third-term#0",
        "metallurgy|ss1|third-term#1",
        "metallurgy|ss1|third-term#2",
        "metallurgy|ss1|third-term#3",
        "revision-and-examination|ss1|third-term#0",
        "revision-and-examination|ss1|third-term#1",
        "revision-and-examination|ss1|third-term#2",
        "revision-and-examination|ss1|third-term#3",
        "alkanes-and-alkenes-introductory-comparison|ss1|third-term#0",
        "alkanes-and-alkenes-introductory-comparison|ss1|third-term#1",
        "alkanes-and-alkenes-introductory-comparison|ss1|third-term#2",
        "alkanes-and-alkenes-introductory-comparison|ss1|third-term#3",
        "air-composition-and-pollution|ss1|third-term#0",
        "air-composition-and-pollution|ss1|third-term#1",
        "air-composition-and-pollution|ss1|third-term#2",
        "air-composition-and-pollution|ss1|third-term#3",
        "metals-and-non-metals-properties|ss1|third-term#0",
        "metals-and-non-metals-properties|ss1|third-term#1",
        "metals-and-non-metals-properties|ss1|third-term#2",
        "metals-and-non-metals-properties|ss1|third-term#3",
        "recycling-and-waste-management|ss1|third-term#0",
        "recycling-and-waste-management|ss1|third-term#1",
        "recycling-and-waste-management|ss1|third-term#2",
        "recycling-and-waste-management|ss1|third-term#3",
        "periodic-table-and-periodicity|ss2|first-term#0",
        "periodic-table-and-periodicity|ss2|first-term#1",
        "periodic-table-and-periodicity|ss2|first-term#2",
        "acids|ss2|first-term#0",
        "acids|ss2|first-term#1",
        "acids|ss2|first-term#2",
        "acids|ss2|first-term#3",
        "bases-and-alkalis|ss2|first-term#0",
        "bases-and-alkalis|ss2|first-term#1",
        "bases-and-alkalis|ss2|first-term#2",
        "bases-and-alkalis|ss2|first-term#3",
        "redox-reactions|ss2|first-term#0",
        "redox-reactions|ss2|first-term#1",
        "redox-reactions|ss2|first-term#2",
        "redox-reactions|ss2|first-term#3",
        "electrolysis|ss2|first-term#0",
        "electrolysis|ss2|first-term#1",
        "electrolysis|ss2|first-term#2",
        "electrolysis|ss2|first-term#3",
        "electrochemical-cells|ss2|first-term#0",
        "electrochemical-cells|ss2|first-term#1",
        "electrochemical-cells|ss2|first-term#2",
        "electrochemical-cells|ss2|first-term#3",
        "corrosion-and-rusting|ss2|first-term#0",
        "corrosion-and-rusting|ss2|first-term#1",
        "corrosion-and-rusting|ss2|first-term#2",
        "corrosion-and-rusting|ss2|first-term#3",
        "solubility|ss2|first-term#0",
        "solubility|ss2|first-term#1",
        "solubility|ss2|first-term#2",
        "solubility|ss2|first-term#3",
        "chemical-equilibrium|ss2|first-term#0",
        "chemical-equilibrium|ss2|first-term#1",
        "chemical-equilibrium|ss2|first-term#2",
        "chemical-equilibrium|ss2|first-term#3",
        "revision-and-examination|ss2|first-term#0",
        "revision-and-examination|ss2|first-term#1",
        "revision-and-examination|ss2|first-term#2",
        "revision-and-examination|ss2|first-term#3",
        "electron-configuration-and-periodic-trends|ss2|first-term#0",
        "electron-configuration-and-periodic-trends|ss2|first-term#1",
        "electron-configuration-and-periodic-trends|ss2|first-term#2",
        "electron-configuration-and-periodic-trends|ss2|first-term#3",
        "oxidation-numbers-and-redox-balancing|ss2|first-term#0",
        "oxidation-numbers-and-redox-balancing|ss2|first-term#1",
        "oxidation-numbers-and-redox-balancing|ss2|first-term#2",
        "oxidation-numbers-and-redox-balancing|ss2|first-term#3",
        "electrolysis-faraday-ideas-introductory|ss2|first-term#0",
        "electrolysis-faraday-ideas-introductory|ss2|first-term#1",
        "electrolysis-faraday-ideas-introductory|ss2|first-term#2",
        "electrolysis-faraday-ideas-introductory|ss2|first-term#3",
        "metal-reactivity-series|ss2|first-term#0",
        "metal-reactivity-series|ss2|first-term#1",
        "metal-reactivity-series|ss2|first-term#2",
        "metal-reactivity-series|ss2|first-term#3",
        "chemical-reactions-and-rate|ss2|second-term#0",
        "chemical-reactions-and-rate|ss2|second-term#1",
        "chemical-reactions-and-rate|ss2|second-term#2",
        "collision-theory|ss2|second-term#0",
        "collision-theory|ss2|second-term#1",
        "collision-theory|ss2|second-term#2",
        "activation-energy|ss2|second-term#0",
        "activation-energy|ss2|second-term#1",
        "activation-energy|ss2|second-term#2",
        "sulphur-and-its-compounds|ss2|second-term#0",
        "sulphur-and-its-compounds|ss2|second-term#1",
        "sulphur-and-its-compounds|ss2|second-term#2",
        "sulphuric-acid-and-contact-process|ss2|second-term#0",
        "sulphuric-acid-and-contact-process|ss2|second-term#1",
        "sulphuric-acid-and-contact-process|ss2|second-term#2",
        "nitrogen-and-its-compounds|ss2|second-term#0",
        "nitrogen-and-its-compounds|ss2|second-term#1",
        "nitrogen-and-its-compounds|ss2|second-term#2",
        "renewable-energy-and-recycling|ss2|second-term#0",
        "renewable-energy-and-recycling|ss2|second-term#1",
        "renewable-energy-and-recycling|ss2|second-term#2",
        "industrial-chemistry|ss2|second-term#0",
        "industrial-chemistry|ss2|second-term#1",
        "industrial-chemistry|ss2|second-term#2",
        "revision-and-examination|ss2|second-term#0",
        "revision-and-examination|ss2|second-term#1",
        "revision-and-examination|ss2|second-term#2",
        "equilibrium-and-le-chatelier-principle|ss2|second-term#0",
        "equilibrium-and-le-chatelier-principle|ss2|second-term#1",
        "equilibrium-and-le-chatelier-principle|ss2|second-term#2",
        "collision-theory-and-rate-graphs|ss2|second-term#0",
        "collision-theory-and-rate-graphs|ss2|second-term#1",
        "collision-theory-and-rate-graphs|ss2|second-term#2",
        "ammonia-and-the-haber-process|ss2|second-term#0",
        "ammonia-and-the-haber-process|ss2|second-term#1",
        "ammonia-and-the-haber-process|ss2|second-term#2",
        "sulfur-dioxide-and-environmental-effects|ss2|second-term#0",
        "sulfur-dioxide-and-environmental-effects|ss2|second-term#1",
        "sulfur-dioxide-and-environmental-effects|ss2|second-term#2",
        "water-and-water-treatment|ss2|third-term#0",
        "water-and-water-treatment|ss2|third-term#1",
        "water-and-water-treatment|ss2|third-term#2",
        "hardness-of-water|ss2|third-term#0",
        "hardness-of-water|ss2|third-term#1",
        "hardness-of-water|ss2|third-term#2",
        "volumetric-analysis|ss2|third-term#0",
        "volumetric-analysis|ss2|third-term#1",
        "volumetric-analysis|ss2|third-term#2",
        "titration|ss2|third-term#0",
        "titration|ss2|third-term#1",
        "titration|ss2|third-term#2",
        "heat-of-neutralisation|ss2|third-term#0",
        "heat-of-neutralisation|ss2|third-term#1",
        "heat-of-neutralisation|ss2|third-term#2",
        "qualitative-analysis|ss2|third-term#0",
        "qualitative-analysis|ss2|third-term#1",
        "qualitative-analysis|ss2|third-term#2",
        "practical-chemistry|ss2|third-term#0",
        "practical-chemistry|ss2|third-term#1",
        "practical-chemistry|ss2|third-term#2",
        "revision-and-examination|ss2|third-term#0",
        "revision-and-examination|ss2|third-term#1",
        "revision-and-examination|ss2|third-term#2",
        "acid-base-titration-calculations|ss2|third-term#0",
        "acid-base-titration-calculations|ss2|third-term#1",
        "acid-base-titration-calculations|ss2|third-term#2",
        "qualitative-analysis-common-ions|ss2|third-term#0",
        "qualitative-analysis-common-ions|ss2|third-term#1",
        "qualitative-analysis-common-ions|ss2|third-term#2",
        "water-purification-and-chlorination|ss2|third-term#0",
        "water-purification-and-chlorination|ss2|third-term#1",
        "water-purification-and-chlorination|ss2|third-term#2",
        "energy-changes-in-reactions|ss2|third-term#0",
        "energy-changes-in-reactions|ss2|third-term#1",
        "energy-changes-in-reactions|ss2|third-term#2",
        "alkanoic-acids|ss3|first-term#0",
        "alkanoic-acids|ss3|first-term#1",
        "alkanoic-acids|ss3|first-term#2",
        "alkanoic-acids|ss3|first-term#3",
        "esters-and-esterification|ss3|first-term#0",
        "esters-and-esterification|ss3|first-term#1",
        "esters-and-esterification|ss3|first-term#2",
        "esters-and-esterification|ss3|first-term#3",
        "organic-reactions|ss3|first-term#0",
        "organic-reactions|ss3|first-term#1",
        "organic-reactions|ss3|first-term#2",
        "organic-reactions|ss3|first-term#3",
        "amines-and-amides|ss3|first-term#0",
        "amines-and-amides|ss3|first-term#1",
        "amines-and-amides|ss3|first-term#2",
        "amines-and-amides|ss3|first-term#3",
        "polymers|ss3|first-term#0",
        "polymers|ss3|first-term#1",
        "polymers|ss3|first-term#2",
        "polymers|ss3|first-term#3",
        "petrochemicals|ss3|first-term#0",
        "petrochemicals|ss3|first-term#1",
        "petrochemicals|ss3|first-term#2",
        "petrochemicals|ss3|first-term#3",
        "environmental-chemistry|ss3|first-term#0",
        "environmental-chemistry|ss3|first-term#1",
        "environmental-chemistry|ss3|first-term#2",
        "environmental-chemistry|ss3|first-term#3",
        "industrial-chemistry|ss3|first-term#0",
        "industrial-chemistry|ss3|first-term#1",
        "industrial-chemistry|ss3|first-term#2",
        "industrial-chemistry|ss3|first-term#3",
        "revision-and-examination|ss3|first-term#0",
        "revision-and-examination|ss3|first-term#1",
        "revision-and-examination|ss3|first-term#2",
        "revision-and-examination|ss3|first-term#3",
        "functional-groups-and-organic-naming|ss3|first-term#0",
        "functional-groups-and-organic-naming|ss3|first-term#1",
        "functional-groups-and-organic-naming|ss3|first-term#2",
        "functional-groups-and-organic-naming|ss3|first-term#3",
        "addition-and-substitution-reactions|ss3|first-term#0",
        "addition-and-substitution-reactions|ss3|first-term#1",
        "addition-and-substitution-reactions|ss3|first-term#2",
        "addition-and-substitution-reactions|ss3|first-term#3",
        "esterification-and-polymerisation|ss3|first-term#0",
        "esterification-and-polymerisation|ss3|first-term#1",
        "esterification-and-polymerisation|ss3|first-term#2",
        "esterification-and-polymerisation|ss3|first-term#3",
        "crude-oil-fractions-and-uses|ss3|first-term#0",
        "crude-oil-fractions-and-uses|ss3|first-term#1",
        "crude-oil-fractions-and-uses|ss3|first-term#2",
        "crude-oil-fractions-and-uses|ss3|first-term#3",
        "nuclear-chemistry|ss3|second-term#0",
        "nuclear-chemistry|ss3|second-term#1",
        "nuclear-chemistry|ss3|second-term#2",
        "nuclear-chemistry|ss3|second-term#3",
        "radioactivity|ss3|second-term#0",
        "radioactivity|ss3|second-term#1",
        "radioactivity|ss3|second-term#2",
        "radioactivity|ss3|second-term#3",
        "nuclear-fission-and-fusion|ss3|second-term#0",
        "nuclear-fission-and-fusion|ss3|second-term#1",
        "nuclear-fission-and-fusion|ss3|second-term#2",
        "nuclear-fission-and-fusion|ss3|second-term#3",
        "organic-chemistry-revision|ss3|second-term#0",
        "organic-chemistry-revision|ss3|second-term#1",
        "organic-chemistry-revision|ss3|second-term#2",
        "organic-chemistry-revision|ss3|second-term#3",
        "inorganic-chemistry-revision|ss3|second-term#0",
        "inorganic-chemistry-revision|ss3|second-term#1",
        "inorganic-chemistry-revision|ss3|second-term#2",
        "inorganic-chemistry-revision|ss3|second-term#3",
        "chemical-calculations|ss3|second-term#0",
        "chemical-calculations|ss3|second-term#1",
        "chemical-calculations|ss3|second-term#2",
        "chemical-calculations|ss3|second-term#3",
        "practical-chemistry|ss3|second-term#0",
        "practical-chemistry|ss3|second-term#1",
        "practical-chemistry|ss3|second-term#2",
        "practical-chemistry|ss3|second-term#3",
        "qualitative-analysis|ss3|second-term#0",
        "qualitative-analysis|ss3|second-term#1",
        "qualitative-analysis|ss3|second-term#2",
        "qualitative-analysis|ss3|second-term#3",
        "volumetric-analysis|ss3|second-term#0",
        "volumetric-analysis|ss3|second-term#1",
        "volumetric-analysis|ss3|second-term#2",
        "volumetric-analysis|ss3|second-term#3",
        "revision-and-examination|ss3|second-term#0",
        "revision-and-examination|ss3|second-term#1",
        "revision-and-examination|ss3|second-term#2",
        "revision-and-examination|ss3|second-term#3",
        "half-equations-and-redox-cells|ss3|second-term#0",
        "half-equations-and-redox-cells|ss3|second-term#1",
        "half-equations-and-redox-cells|ss3|second-term#2",
        "half-equations-and-redox-cells|ss3|second-term#3",
        "radioactive-decay-and-half-life|ss3|second-term#0",
        "radioactive-decay-and-half-life|ss3|second-term#1",
        "radioactive-decay-and-half-life|ss3|second-term#2",
        "radioactive-decay-and-half-life|ss3|second-term#3",
        "organic-qualitative-tests|ss3|second-term#0",
        "organic-qualitative-tests|ss3|second-term#1",
        "organic-qualitative-tests|ss3|second-term#2",
        "organic-qualitative-tests|ss3|second-term#3",
        "percentage-yield-and-atom-economy|ss3|second-term#0",
        "percentage-yield-and-atom-economy|ss3|second-term#1",
        "percentage-yield-and-atom-economy|ss3|second-term#2",
        "percentage-yield-and-atom-economy|ss3|second-term#3",
        "comprehensive-waec-neco-chemistry-revision|ss3|third-term#0",
        "comprehensive-waec-neco-chemistry-revision|ss3|third-term#1",
        "comprehensive-waec-neco-chemistry-revision|ss3|third-term#2",
        "comprehensive-waec-neco-chemistry-revision|ss3|third-term#3",
        "mole-and-stoichiometry-revision|ss3|third-term#0",
        "mole-and-stoichiometry-revision|ss3|third-term#1",
        "mole-and-stoichiometry-revision|ss3|third-term#2",
        "mole-and-stoichiometry-revision|ss3|third-term#3",
        "organic-chemistry-revision|ss3|third-term#0",
        "organic-chemistry-revision|ss3|third-term#1",
        "organic-chemistry-revision|ss3|third-term#2",
        "organic-chemistry-revision|ss3|third-term#3",
        "inorganic-chemistry-revision|ss3|third-term#0",
        "inorganic-chemistry-revision|ss3|third-term#1",
        "inorganic-chemistry-revision|ss3|third-term#2",
        "inorganic-chemistry-revision|ss3|third-term#3",
        "physical-chemistry-revision|ss3|third-term#0",
        "physical-chemistry-revision|ss3|third-term#1",
        "physical-chemistry-revision|ss3|third-term#2",
        "physical-chemistry-revision|ss3|third-term#3",
        "practical-chemistry-revision|ss3|third-term#0",
        "practical-chemistry-revision|ss3|third-term#1",
        "practical-chemistry-revision|ss3|third-term#2",
        "practical-chemistry-revision|ss3|third-term#3",
        "past-question-strategy|ss3|third-term#0",
        "past-question-strategy|ss3|third-term#1",
        "past-question-strategy|ss3|third-term#2",
        "past-question-strategy|ss3|third-term#3",
        "mock-examination|ss3|third-term#0",
        "mock-examination|ss3|third-term#1",
        "mock-examination|ss3|third-term#2",
        "mock-examination|ss3|third-term#3",
        "waec-style-structured-calculations|ss3|third-term#0",
        "waec-style-structured-calculations|ss3|third-term#1",
        "waec-style-structured-calculations|ss3|third-term#2",
        "waec-style-structured-calculations|ss3|third-term#3",
        "practical-planning-and-variables|ss3|third-term#0",
        "practical-planning-and-variables|ss3|third-term#1",
        "practical-planning-and-variables|ss3|third-term#2",
        "practical-planning-and-variables|ss3|third-term#3",
        "interpreting-tables-and-graphs|ss3|third-term#0",
        "interpreting-tables-and-graphs|ss3|third-term#1",
        "interpreting-tables-and-graphs|ss3|third-term#2",
        "interpreting-tables-and-graphs|ss3|third-term#3",
        "timed-exam-technique|ss3|third-term#0",
        "timed-exam-technique|ss3|third-term#1",
        "timed-exam-technique|ss3|third-term#2",
        "timed-exam-technique|ss3|third-term#3",
    )

    const val INTRODUCTION_TO_CHEMISTRY_SS1_FIRST_TERM_Q0: String = "introduction-to-chemistry|ss1|first-term#0"
    const val INTRODUCTION_TO_CHEMISTRY_SS1_FIRST_TERM_Q1: String = "introduction-to-chemistry|ss1|first-term#1"
    const val INTRODUCTION_TO_CHEMISTRY_SS1_FIRST_TERM_Q2: String = "introduction-to-chemistry|ss1|first-term#2"

    const val CHEMICAL_INDUSTRIES_SS1_FIRST_TERM_Q0: String = "chemical-industries|ss1|first-term#0"
    const val CHEMICAL_INDUSTRIES_SS1_FIRST_TERM_Q1: String = "chemical-industries|ss1|first-term#1"
    const val CHEMICAL_INDUSTRIES_SS1_FIRST_TERM_Q2: String = "chemical-industries|ss1|first-term#2"

    const val PARTICULATE_NATURE_OF_MATTER_SS1_FIRST_TERM_Q0: String = "particulate-nature-of-matter|ss1|first-term#0"
    const val PARTICULATE_NATURE_OF_MATTER_SS1_FIRST_TERM_Q1: String = "particulate-nature-of-matter|ss1|first-term#1"
    const val PARTICULATE_NATURE_OF_MATTER_SS1_FIRST_TERM_Q2: String = "particulate-nature-of-matter|ss1|first-term#2"

    const val SYMBOLS_FORMULAE_AND_EQUATIONS_SS1_FIRST_TERM_Q0: String = "symbols-formulae-and-equations|ss1|first-term#0"
    const val SYMBOLS_FORMULAE_AND_EQUATIONS_SS1_FIRST_TERM_Q1: String = "symbols-formulae-and-equations|ss1|first-term#1"
    const val SYMBOLS_FORMULAE_AND_EQUATIONS_SS1_FIRST_TERM_Q2: String = "symbols-formulae-and-equations|ss1|first-term#2"

    const val CHEMICAL_COMBINATION_SS1_FIRST_TERM_Q0: String = "chemical-combination|ss1|first-term#0"
    const val CHEMICAL_COMBINATION_SS1_FIRST_TERM_Q1: String = "chemical-combination|ss1|first-term#1"
    const val CHEMICAL_COMBINATION_SS1_FIRST_TERM_Q2: String = "chemical-combination|ss1|first-term#2"

    const val STATES_OF_MATTER_SS1_FIRST_TERM_Q0: String = "states-of-matter|ss1|first-term#0"
    const val STATES_OF_MATTER_SS1_FIRST_TERM_Q1: String = "states-of-matter|ss1|first-term#1"
    const val STATES_OF_MATTER_SS1_FIRST_TERM_Q2: String = "states-of-matter|ss1|first-term#2"

    const val ATOMIC_STRUCTURE_SS1_FIRST_TERM_Q0: String = "atomic-structure|ss1|first-term#0"
    const val ATOMIC_STRUCTURE_SS1_FIRST_TERM_Q1: String = "atomic-structure|ss1|first-term#1"
    const val ATOMIC_STRUCTURE_SS1_FIRST_TERM_Q2: String = "atomic-structure|ss1|first-term#2"

    const val PERIODIC_TABLE_BASICS_SS1_FIRST_TERM_Q0: String = "periodic-table-basics|ss1|first-term#0"
    const val PERIODIC_TABLE_BASICS_SS1_FIRST_TERM_Q1: String = "periodic-table-basics|ss1|first-term#1"
    const val PERIODIC_TABLE_BASICS_SS1_FIRST_TERM_Q2: String = "periodic-table-basics|ss1|first-term#2"

    const val CHEMICAL_BONDING_SS1_FIRST_TERM_Q0: String = "chemical-bonding|ss1|first-term#0"
    const val CHEMICAL_BONDING_SS1_FIRST_TERM_Q1: String = "chemical-bonding|ss1|first-term#1"
    const val CHEMICAL_BONDING_SS1_FIRST_TERM_Q2: String = "chemical-bonding|ss1|first-term#2"

    const val IUPAC_NOMENCLATURE_SS1_FIRST_TERM_Q0: String = "iupac-nomenclature|ss1|first-term#0"
    const val IUPAC_NOMENCLATURE_SS1_FIRST_TERM_Q1: String = "iupac-nomenclature|ss1|first-term#1"
    const val IUPAC_NOMENCLATURE_SS1_FIRST_TERM_Q2: String = "iupac-nomenclature|ss1|first-term#2"

    const val REVISION_AND_EXAMINATION_SS1_FIRST_TERM_Q0: String = "revision-and-examination|ss1|first-term#0"
    const val REVISION_AND_EXAMINATION_SS1_FIRST_TERM_Q1: String = "revision-and-examination|ss1|first-term#1"
    const val REVISION_AND_EXAMINATION_SS1_FIRST_TERM_Q2: String = "revision-and-examination|ss1|first-term#2"

    const val LABORATORY_SAFETY_AND_HAZARD_SYMBOLS_SS1_FIRST_TERM_Q0: String = "laboratory-safety-and-hazard-symbols|ss1|first-term#0"
    const val LABORATORY_SAFETY_AND_HAZARD_SYMBOLS_SS1_FIRST_TERM_Q1: String = "laboratory-safety-and-hazard-symbols|ss1|first-term#1"
    const val LABORATORY_SAFETY_AND_HAZARD_SYMBOLS_SS1_FIRST_TERM_Q2: String = "laboratory-safety-and-hazard-symbols|ss1|first-term#2"

    const val PHYSICAL_AND_CHEMICAL_CHANGES_SS1_FIRST_TERM_Q0: String = "physical-and-chemical-changes|ss1|first-term#0"
    const val PHYSICAL_AND_CHEMICAL_CHANGES_SS1_FIRST_TERM_Q1: String = "physical-and-chemical-changes|ss1|first-term#1"
    const val PHYSICAL_AND_CHEMICAL_CHANGES_SS1_FIRST_TERM_Q2: String = "physical-and-chemical-changes|ss1|first-term#2"

    const val MIXTURES_AND_PURE_SUBSTANCES_SS1_FIRST_TERM_Q0: String = "mixtures-and-pure-substances|ss1|first-term#0"
    const val MIXTURES_AND_PURE_SUBSTANCES_SS1_FIRST_TERM_Q1: String = "mixtures-and-pure-substances|ss1|first-term#1"
    const val MIXTURES_AND_PURE_SUBSTANCES_SS1_FIRST_TERM_Q2: String = "mixtures-and-pure-substances|ss1|first-term#2"

    const val VALENCY_AND_SIMPLE_FORMULA_WRITING_SS1_FIRST_TERM_Q0: String = "valency-and-simple-formula-writing|ss1|first-term#0"
    const val VALENCY_AND_SIMPLE_FORMULA_WRITING_SS1_FIRST_TERM_Q1: String = "valency-and-simple-formula-writing|ss1|first-term#1"
    const val VALENCY_AND_SIMPLE_FORMULA_WRITING_SS1_FIRST_TERM_Q2: String = "valency-and-simple-formula-writing|ss1|first-term#2"

    const val GAS_LAWS_SS1_SECOND_TERM_Q0: String = "gas-laws|ss1|second-term#0"
    const val GAS_LAWS_SS1_SECOND_TERM_Q1: String = "gas-laws|ss1|second-term#1"
    const val GAS_LAWS_SS1_SECOND_TERM_Q2: String = "gas-laws|ss1|second-term#2"
    const val GAS_LAWS_SS1_SECOND_TERM_Q3: String = "gas-laws|ss1|second-term#3"

    const val MOLE_CONCEPT_AND_AVOGADRO_CONSTANT_SS1_SECOND_TERM_Q0: String = "mole-concept-and-avogadro-constant|ss1|second-term#0"
    const val MOLE_CONCEPT_AND_AVOGADRO_CONSTANT_SS1_SECOND_TERM_Q1: String = "mole-concept-and-avogadro-constant|ss1|second-term#1"
    const val MOLE_CONCEPT_AND_AVOGADRO_CONSTANT_SS1_SECOND_TERM_Q2: String = "mole-concept-and-avogadro-constant|ss1|second-term#2"
    const val MOLE_CONCEPT_AND_AVOGADRO_CONSTANT_SS1_SECOND_TERM_Q3: String = "mole-concept-and-avogadro-constant|ss1|second-term#3"

    const val SEPARATION_TECHNIQUES_SS1_SECOND_TERM_Q0: String = "separation-techniques|ss1|second-term#0"
    const val SEPARATION_TECHNIQUES_SS1_SECOND_TERM_Q1: String = "separation-techniques|ss1|second-term#1"
    const val SEPARATION_TECHNIQUES_SS1_SECOND_TERM_Q2: String = "separation-techniques|ss1|second-term#2"
    const val SEPARATION_TECHNIQUES_SS1_SECOND_TERM_Q3: String = "separation-techniques|ss1|second-term#3"

    const val ACIDS_SS1_SECOND_TERM_Q0: String = "acids|ss1|second-term#0"
    const val ACIDS_SS1_SECOND_TERM_Q1: String = "acids|ss1|second-term#1"
    const val ACIDS_SS1_SECOND_TERM_Q2: String = "acids|ss1|second-term#2"
    const val ACIDS_SS1_SECOND_TERM_Q3: String = "acids|ss1|second-term#3"

    const val BASES_AND_SALTS_SS1_SECOND_TERM_Q0: String = "bases-and-salts|ss1|second-term#0"
    const val BASES_AND_SALTS_SS1_SECOND_TERM_Q1: String = "bases-and-salts|ss1|second-term#1"
    const val BASES_AND_SALTS_SS1_SECOND_TERM_Q2: String = "bases-and-salts|ss1|second-term#2"
    const val BASES_AND_SALTS_SS1_SECOND_TERM_Q3: String = "bases-and-salts|ss1|second-term#3"

    const val PH_AND_INDICATORS_SS1_SECOND_TERM_Q0: String = "ph-and-indicators|ss1|second-term#0"
    const val PH_AND_INDICATORS_SS1_SECOND_TERM_Q1: String = "ph-and-indicators|ss1|second-term#1"
    const val PH_AND_INDICATORS_SS1_SECOND_TERM_Q2: String = "ph-and-indicators|ss1|second-term#2"
    const val PH_AND_INDICATORS_SS1_SECOND_TERM_Q3: String = "ph-and-indicators|ss1|second-term#3"

    const val WATER_AND_HARDNESS_SS1_SECOND_TERM_Q0: String = "water-and-hardness|ss1|second-term#0"
    const val WATER_AND_HARDNESS_SS1_SECOND_TERM_Q1: String = "water-and-hardness|ss1|second-term#1"
    const val WATER_AND_HARDNESS_SS1_SECOND_TERM_Q2: String = "water-and-hardness|ss1|second-term#2"
    const val WATER_AND_HARDNESS_SS1_SECOND_TERM_Q3: String = "water-and-hardness|ss1|second-term#3"

    const val SOLUBILITY_AND_CRYSTALLIZATION_SS1_SECOND_TERM_Q0: String = "solubility-and-crystallization|ss1|second-term#0"
    const val SOLUBILITY_AND_CRYSTALLIZATION_SS1_SECOND_TERM_Q1: String = "solubility-and-crystallization|ss1|second-term#1"
    const val SOLUBILITY_AND_CRYSTALLIZATION_SS1_SECOND_TERM_Q2: String = "solubility-and-crystallization|ss1|second-term#2"
    const val SOLUBILITY_AND_CRYSTALLIZATION_SS1_SECOND_TERM_Q3: String = "solubility-and-crystallization|ss1|second-term#3"

    const val REVISION_AND_EXAMINATION_SS1_SECOND_TERM_Q0: String = "revision-and-examination|ss1|second-term#0"
    const val REVISION_AND_EXAMINATION_SS1_SECOND_TERM_Q1: String = "revision-and-examination|ss1|second-term#1"
    const val REVISION_AND_EXAMINATION_SS1_SECOND_TERM_Q2: String = "revision-and-examination|ss1|second-term#2"
    const val REVISION_AND_EXAMINATION_SS1_SECOND_TERM_Q3: String = "revision-and-examination|ss1|second-term#3"

    const val RELATIVE_ATOMIC_MASS_AND_FORMULA_MASS_SS1_SECOND_TERM_Q0: String = "relative-atomic-mass-and-formula-mass|ss1|second-term#0"
    const val RELATIVE_ATOMIC_MASS_AND_FORMULA_MASS_SS1_SECOND_TERM_Q1: String = "relative-atomic-mass-and-formula-mass|ss1|second-term#1"
    const val RELATIVE_ATOMIC_MASS_AND_FORMULA_MASS_SS1_SECOND_TERM_Q2: String = "relative-atomic-mass-and-formula-mass|ss1|second-term#2"
    const val RELATIVE_ATOMIC_MASS_AND_FORMULA_MASS_SS1_SECOND_TERM_Q3: String = "relative-atomic-mass-and-formula-mass|ss1|second-term#3"

    const val EMPIRICAL_AND_MOLECULAR_FORMULAE_SS1_SECOND_TERM_Q0: String = "empirical-and-molecular-formulae|ss1|second-term#0"
    const val EMPIRICAL_AND_MOLECULAR_FORMULAE_SS1_SECOND_TERM_Q1: String = "empirical-and-molecular-formulae|ss1|second-term#1"
    const val EMPIRICAL_AND_MOLECULAR_FORMULAE_SS1_SECOND_TERM_Q2: String = "empirical-and-molecular-formulae|ss1|second-term#2"
    const val EMPIRICAL_AND_MOLECULAR_FORMULAE_SS1_SECOND_TERM_Q3: String = "empirical-and-molecular-formulae|ss1|second-term#3"

    const val CONCENTRATION_OF_SOLUTIONS_SS1_SECOND_TERM_Q0: String = "concentration-of-solutions|ss1|second-term#0"
    const val CONCENTRATION_OF_SOLUTIONS_SS1_SECOND_TERM_Q1: String = "concentration-of-solutions|ss1|second-term#1"
    const val CONCENTRATION_OF_SOLUTIONS_SS1_SECOND_TERM_Q2: String = "concentration-of-solutions|ss1|second-term#2"
    const val CONCENTRATION_OF_SOLUTIONS_SS1_SECOND_TERM_Q3: String = "concentration-of-solutions|ss1|second-term#3"

    const val INDICATORS_AND_NEUTRALISATION_SS1_SECOND_TERM_Q0: String = "indicators-and-neutralisation|ss1|second-term#0"
    const val INDICATORS_AND_NEUTRALISATION_SS1_SECOND_TERM_Q1: String = "indicators-and-neutralisation|ss1|second-term#1"
    const val INDICATORS_AND_NEUTRALISATION_SS1_SECOND_TERM_Q2: String = "indicators-and-neutralisation|ss1|second-term#2"
    const val INDICATORS_AND_NEUTRALISATION_SS1_SECOND_TERM_Q3: String = "indicators-and-neutralisation|ss1|second-term#3"

    const val CARBON_AND_ITS_COMPOUNDS_SS1_THIRD_TERM_Q0: String = "carbon-and-its-compounds|ss1|third-term#0"
    const val CARBON_AND_ITS_COMPOUNDS_SS1_THIRD_TERM_Q1: String = "carbon-and-its-compounds|ss1|third-term#1"
    const val CARBON_AND_ITS_COMPOUNDS_SS1_THIRD_TERM_Q2: String = "carbon-and-its-compounds|ss1|third-term#2"
    const val CARBON_AND_ITS_COMPOUNDS_SS1_THIRD_TERM_Q3: String = "carbon-and-its-compounds|ss1|third-term#3"

    const val ALLOTROPES_OF_CARBON_SS1_THIRD_TERM_Q0: String = "allotropes-of-carbon|ss1|third-term#0"
    const val ALLOTROPES_OF_CARBON_SS1_THIRD_TERM_Q1: String = "allotropes-of-carbon|ss1|third-term#1"
    const val ALLOTROPES_OF_CARBON_SS1_THIRD_TERM_Q2: String = "allotropes-of-carbon|ss1|third-term#2"
    const val ALLOTROPES_OF_CARBON_SS1_THIRD_TERM_Q3: String = "allotropes-of-carbon|ss1|third-term#3"

    const val COAL_AND_COKE_SS1_THIRD_TERM_Q0: String = "coal-and-coke|ss1|third-term#0"
    const val COAL_AND_COKE_SS1_THIRD_TERM_Q1: String = "coal-and-coke|ss1|third-term#1"
    const val COAL_AND_COKE_SS1_THIRD_TERM_Q2: String = "coal-and-coke|ss1|third-term#2"
    const val COAL_AND_COKE_SS1_THIRD_TERM_Q3: String = "coal-and-coke|ss1|third-term#3"

    const val CARBON_OXIDES_AND_CARBONATES_SS1_THIRD_TERM_Q0: String = "carbon-oxides-and-carbonates|ss1|third-term#0"
    const val CARBON_OXIDES_AND_CARBONATES_SS1_THIRD_TERM_Q1: String = "carbon-oxides-and-carbonates|ss1|third-term#1"
    const val CARBON_OXIDES_AND_CARBONATES_SS1_THIRD_TERM_Q2: String = "carbon-oxides-and-carbonates|ss1|third-term#2"
    const val CARBON_OXIDES_AND_CARBONATES_SS1_THIRD_TERM_Q3: String = "carbon-oxides-and-carbonates|ss1|third-term#3"

    const val HYDROCARBONS_SS1_THIRD_TERM_Q0: String = "hydrocarbons|ss1|third-term#0"
    const val HYDROCARBONS_SS1_THIRD_TERM_Q1: String = "hydrocarbons|ss1|third-term#1"
    const val HYDROCARBONS_SS1_THIRD_TERM_Q2: String = "hydrocarbons|ss1|third-term#2"
    const val HYDROCARBONS_SS1_THIRD_TERM_Q3: String = "hydrocarbons|ss1|third-term#3"

    const val CRUDE_OIL_AND_NATURAL_GAS_SS1_THIRD_TERM_Q0: String = "crude-oil-and-natural-gas|ss1|third-term#0"
    const val CRUDE_OIL_AND_NATURAL_GAS_SS1_THIRD_TERM_Q1: String = "crude-oil-and-natural-gas|ss1|third-term#1"
    const val CRUDE_OIL_AND_NATURAL_GAS_SS1_THIRD_TERM_Q2: String = "crude-oil-and-natural-gas|ss1|third-term#2"
    const val CRUDE_OIL_AND_NATURAL_GAS_SS1_THIRD_TERM_Q3: String = "crude-oil-and-natural-gas|ss1|third-term#3"

    const val CHEMICAL_INDUSTRIES_SS1_THIRD_TERM_Q0: String = "chemical-industries|ss1|third-term#0"
    const val CHEMICAL_INDUSTRIES_SS1_THIRD_TERM_Q1: String = "chemical-industries|ss1|third-term#1"
    const val CHEMICAL_INDUSTRIES_SS1_THIRD_TERM_Q2: String = "chemical-industries|ss1|third-term#2"
    const val CHEMICAL_INDUSTRIES_SS1_THIRD_TERM_Q3: String = "chemical-industries|ss1|third-term#3"

    const val FERTILIZERS_AND_PLASTICS_SS1_THIRD_TERM_Q0: String = "fertilizers-and-plastics|ss1|third-term#0"
    const val FERTILIZERS_AND_PLASTICS_SS1_THIRD_TERM_Q1: String = "fertilizers-and-plastics|ss1|third-term#1"
    const val FERTILIZERS_AND_PLASTICS_SS1_THIRD_TERM_Q2: String = "fertilizers-and-plastics|ss1|third-term#2"
    const val FERTILIZERS_AND_PLASTICS_SS1_THIRD_TERM_Q3: String = "fertilizers-and-plastics|ss1|third-term#3"

    const val METALLURGY_SS1_THIRD_TERM_Q0: String = "metallurgy|ss1|third-term#0"
    const val METALLURGY_SS1_THIRD_TERM_Q1: String = "metallurgy|ss1|third-term#1"
    const val METALLURGY_SS1_THIRD_TERM_Q2: String = "metallurgy|ss1|third-term#2"
    const val METALLURGY_SS1_THIRD_TERM_Q3: String = "metallurgy|ss1|third-term#3"

    const val REVISION_AND_EXAMINATION_SS1_THIRD_TERM_Q0: String = "revision-and-examination|ss1|third-term#0"
    const val REVISION_AND_EXAMINATION_SS1_THIRD_TERM_Q1: String = "revision-and-examination|ss1|third-term#1"
    const val REVISION_AND_EXAMINATION_SS1_THIRD_TERM_Q2: String = "revision-and-examination|ss1|third-term#2"
    const val REVISION_AND_EXAMINATION_SS1_THIRD_TERM_Q3: String = "revision-and-examination|ss1|third-term#3"

    const val ALKANES_AND_ALKENES_INTRODUCTORY_COMPARISON_SS1_THIRD_TERM_Q0: String = "alkanes-and-alkenes-introductory-comparison|ss1|third-term#0"
    const val ALKANES_AND_ALKENES_INTRODUCTORY_COMPARISON_SS1_THIRD_TERM_Q1: String = "alkanes-and-alkenes-introductory-comparison|ss1|third-term#1"
    const val ALKANES_AND_ALKENES_INTRODUCTORY_COMPARISON_SS1_THIRD_TERM_Q2: String = "alkanes-and-alkenes-introductory-comparison|ss1|third-term#2"
    const val ALKANES_AND_ALKENES_INTRODUCTORY_COMPARISON_SS1_THIRD_TERM_Q3: String = "alkanes-and-alkenes-introductory-comparison|ss1|third-term#3"

    const val AIR_COMPOSITION_AND_POLLUTION_SS1_THIRD_TERM_Q0: String = "air-composition-and-pollution|ss1|third-term#0"
    const val AIR_COMPOSITION_AND_POLLUTION_SS1_THIRD_TERM_Q1: String = "air-composition-and-pollution|ss1|third-term#1"
    const val AIR_COMPOSITION_AND_POLLUTION_SS1_THIRD_TERM_Q2: String = "air-composition-and-pollution|ss1|third-term#2"
    const val AIR_COMPOSITION_AND_POLLUTION_SS1_THIRD_TERM_Q3: String = "air-composition-and-pollution|ss1|third-term#3"

    const val METALS_AND_NON_METALS_PROPERTIES_SS1_THIRD_TERM_Q0: String = "metals-and-non-metals-properties|ss1|third-term#0"
    const val METALS_AND_NON_METALS_PROPERTIES_SS1_THIRD_TERM_Q1: String = "metals-and-non-metals-properties|ss1|third-term#1"
    const val METALS_AND_NON_METALS_PROPERTIES_SS1_THIRD_TERM_Q2: String = "metals-and-non-metals-properties|ss1|third-term#2"
    const val METALS_AND_NON_METALS_PROPERTIES_SS1_THIRD_TERM_Q3: String = "metals-and-non-metals-properties|ss1|third-term#3"

    const val RECYCLING_AND_WASTE_MANAGEMENT_SS1_THIRD_TERM_Q0: String = "recycling-and-waste-management|ss1|third-term#0"
    const val RECYCLING_AND_WASTE_MANAGEMENT_SS1_THIRD_TERM_Q1: String = "recycling-and-waste-management|ss1|third-term#1"
    const val RECYCLING_AND_WASTE_MANAGEMENT_SS1_THIRD_TERM_Q2: String = "recycling-and-waste-management|ss1|third-term#2"
    const val RECYCLING_AND_WASTE_MANAGEMENT_SS1_THIRD_TERM_Q3: String = "recycling-and-waste-management|ss1|third-term#3"

    const val PERIODIC_TABLE_AND_PERIODICITY_SS2_FIRST_TERM_Q0: String = "periodic-table-and-periodicity|ss2|first-term#0"
    const val PERIODIC_TABLE_AND_PERIODICITY_SS2_FIRST_TERM_Q1: String = "periodic-table-and-periodicity|ss2|first-term#1"
    const val PERIODIC_TABLE_AND_PERIODICITY_SS2_FIRST_TERM_Q2: String = "periodic-table-and-periodicity|ss2|first-term#2"

    const val ACIDS_SS2_FIRST_TERM_Q0: String = "acids|ss2|first-term#0"
    const val ACIDS_SS2_FIRST_TERM_Q1: String = "acids|ss2|first-term#1"
    const val ACIDS_SS2_FIRST_TERM_Q2: String = "acids|ss2|first-term#2"
    const val ACIDS_SS2_FIRST_TERM_Q3: String = "acids|ss2|first-term#3"

    const val BASES_AND_ALKALIS_SS2_FIRST_TERM_Q0: String = "bases-and-alkalis|ss2|first-term#0"
    const val BASES_AND_ALKALIS_SS2_FIRST_TERM_Q1: String = "bases-and-alkalis|ss2|first-term#1"
    const val BASES_AND_ALKALIS_SS2_FIRST_TERM_Q2: String = "bases-and-alkalis|ss2|first-term#2"
    const val BASES_AND_ALKALIS_SS2_FIRST_TERM_Q3: String = "bases-and-alkalis|ss2|first-term#3"

    const val REDOX_REACTIONS_SS2_FIRST_TERM_Q0: String = "redox-reactions|ss2|first-term#0"
    const val REDOX_REACTIONS_SS2_FIRST_TERM_Q1: String = "redox-reactions|ss2|first-term#1"
    const val REDOX_REACTIONS_SS2_FIRST_TERM_Q2: String = "redox-reactions|ss2|first-term#2"
    const val REDOX_REACTIONS_SS2_FIRST_TERM_Q3: String = "redox-reactions|ss2|first-term#3"

    const val ELECTROLYSIS_SS2_FIRST_TERM_Q0: String = "electrolysis|ss2|first-term#0"
    const val ELECTROLYSIS_SS2_FIRST_TERM_Q1: String = "electrolysis|ss2|first-term#1"
    const val ELECTROLYSIS_SS2_FIRST_TERM_Q2: String = "electrolysis|ss2|first-term#2"
    const val ELECTROLYSIS_SS2_FIRST_TERM_Q3: String = "electrolysis|ss2|first-term#3"

    const val ELECTROCHEMICAL_CELLS_SS2_FIRST_TERM_Q0: String = "electrochemical-cells|ss2|first-term#0"
    const val ELECTROCHEMICAL_CELLS_SS2_FIRST_TERM_Q1: String = "electrochemical-cells|ss2|first-term#1"
    const val ELECTROCHEMICAL_CELLS_SS2_FIRST_TERM_Q2: String = "electrochemical-cells|ss2|first-term#2"
    const val ELECTROCHEMICAL_CELLS_SS2_FIRST_TERM_Q3: String = "electrochemical-cells|ss2|first-term#3"

    const val CORROSION_AND_RUSTING_SS2_FIRST_TERM_Q0: String = "corrosion-and-rusting|ss2|first-term#0"
    const val CORROSION_AND_RUSTING_SS2_FIRST_TERM_Q1: String = "corrosion-and-rusting|ss2|first-term#1"
    const val CORROSION_AND_RUSTING_SS2_FIRST_TERM_Q2: String = "corrosion-and-rusting|ss2|first-term#2"
    const val CORROSION_AND_RUSTING_SS2_FIRST_TERM_Q3: String = "corrosion-and-rusting|ss2|first-term#3"

    const val SOLUBILITY_SS2_FIRST_TERM_Q0: String = "solubility|ss2|first-term#0"
    const val SOLUBILITY_SS2_FIRST_TERM_Q1: String = "solubility|ss2|first-term#1"
    const val SOLUBILITY_SS2_FIRST_TERM_Q2: String = "solubility|ss2|first-term#2"
    const val SOLUBILITY_SS2_FIRST_TERM_Q3: String = "solubility|ss2|first-term#3"

    const val CHEMICAL_EQUILIBRIUM_SS2_FIRST_TERM_Q0: String = "chemical-equilibrium|ss2|first-term#0"
    const val CHEMICAL_EQUILIBRIUM_SS2_FIRST_TERM_Q1: String = "chemical-equilibrium|ss2|first-term#1"
    const val CHEMICAL_EQUILIBRIUM_SS2_FIRST_TERM_Q2: String = "chemical-equilibrium|ss2|first-term#2"
    const val CHEMICAL_EQUILIBRIUM_SS2_FIRST_TERM_Q3: String = "chemical-equilibrium|ss2|first-term#3"

    const val REVISION_AND_EXAMINATION_SS2_FIRST_TERM_Q0: String = "revision-and-examination|ss2|first-term#0"
    const val REVISION_AND_EXAMINATION_SS2_FIRST_TERM_Q1: String = "revision-and-examination|ss2|first-term#1"
    const val REVISION_AND_EXAMINATION_SS2_FIRST_TERM_Q2: String = "revision-and-examination|ss2|first-term#2"
    const val REVISION_AND_EXAMINATION_SS2_FIRST_TERM_Q3: String = "revision-and-examination|ss2|first-term#3"

    const val ELECTRON_CONFIGURATION_AND_PERIODIC_TRENDS_SS2_FIRST_TERM_Q0: String = "electron-configuration-and-periodic-trends|ss2|first-term#0"
    const val ELECTRON_CONFIGURATION_AND_PERIODIC_TRENDS_SS2_FIRST_TERM_Q1: String = "electron-configuration-and-periodic-trends|ss2|first-term#1"
    const val ELECTRON_CONFIGURATION_AND_PERIODIC_TRENDS_SS2_FIRST_TERM_Q2: String = "electron-configuration-and-periodic-trends|ss2|first-term#2"
    const val ELECTRON_CONFIGURATION_AND_PERIODIC_TRENDS_SS2_FIRST_TERM_Q3: String = "electron-configuration-and-periodic-trends|ss2|first-term#3"

    const val OXIDATION_NUMBERS_AND_REDOX_BALANCING_SS2_FIRST_TERM_Q0: String = "oxidation-numbers-and-redox-balancing|ss2|first-term#0"
    const val OXIDATION_NUMBERS_AND_REDOX_BALANCING_SS2_FIRST_TERM_Q1: String = "oxidation-numbers-and-redox-balancing|ss2|first-term#1"
    const val OXIDATION_NUMBERS_AND_REDOX_BALANCING_SS2_FIRST_TERM_Q2: String = "oxidation-numbers-and-redox-balancing|ss2|first-term#2"
    const val OXIDATION_NUMBERS_AND_REDOX_BALANCING_SS2_FIRST_TERM_Q3: String = "oxidation-numbers-and-redox-balancing|ss2|first-term#3"

    const val ELECTROLYSIS_FARADAY_IDEAS_INTRODUCTORY_SS2_FIRST_TERM_Q0: String = "electrolysis-faraday-ideas-introductory|ss2|first-term#0"
    const val ELECTROLYSIS_FARADAY_IDEAS_INTRODUCTORY_SS2_FIRST_TERM_Q1: String = "electrolysis-faraday-ideas-introductory|ss2|first-term#1"
    const val ELECTROLYSIS_FARADAY_IDEAS_INTRODUCTORY_SS2_FIRST_TERM_Q2: String = "electrolysis-faraday-ideas-introductory|ss2|first-term#2"
    const val ELECTROLYSIS_FARADAY_IDEAS_INTRODUCTORY_SS2_FIRST_TERM_Q3: String = "electrolysis-faraday-ideas-introductory|ss2|first-term#3"

    const val METAL_REACTIVITY_SERIES_SS2_FIRST_TERM_Q0: String = "metal-reactivity-series|ss2|first-term#0"
    const val METAL_REACTIVITY_SERIES_SS2_FIRST_TERM_Q1: String = "metal-reactivity-series|ss2|first-term#1"
    const val METAL_REACTIVITY_SERIES_SS2_FIRST_TERM_Q2: String = "metal-reactivity-series|ss2|first-term#2"
    const val METAL_REACTIVITY_SERIES_SS2_FIRST_TERM_Q3: String = "metal-reactivity-series|ss2|first-term#3"

    const val CHEMICAL_REACTIONS_AND_RATE_SS2_SECOND_TERM_Q0: String = "chemical-reactions-and-rate|ss2|second-term#0"
    const val CHEMICAL_REACTIONS_AND_RATE_SS2_SECOND_TERM_Q1: String = "chemical-reactions-and-rate|ss2|second-term#1"
    const val CHEMICAL_REACTIONS_AND_RATE_SS2_SECOND_TERM_Q2: String = "chemical-reactions-and-rate|ss2|second-term#2"

    const val COLLISION_THEORY_SS2_SECOND_TERM_Q0: String = "collision-theory|ss2|second-term#0"
    const val COLLISION_THEORY_SS2_SECOND_TERM_Q1: String = "collision-theory|ss2|second-term#1"
    const val COLLISION_THEORY_SS2_SECOND_TERM_Q2: String = "collision-theory|ss2|second-term#2"

    const val ACTIVATION_ENERGY_SS2_SECOND_TERM_Q0: String = "activation-energy|ss2|second-term#0"
    const val ACTIVATION_ENERGY_SS2_SECOND_TERM_Q1: String = "activation-energy|ss2|second-term#1"
    const val ACTIVATION_ENERGY_SS2_SECOND_TERM_Q2: String = "activation-energy|ss2|second-term#2"

    const val SULPHUR_AND_ITS_COMPOUNDS_SS2_SECOND_TERM_Q0: String = "sulphur-and-its-compounds|ss2|second-term#0"
    const val SULPHUR_AND_ITS_COMPOUNDS_SS2_SECOND_TERM_Q1: String = "sulphur-and-its-compounds|ss2|second-term#1"
    const val SULPHUR_AND_ITS_COMPOUNDS_SS2_SECOND_TERM_Q2: String = "sulphur-and-its-compounds|ss2|second-term#2"

    const val SULPHURIC_ACID_AND_CONTACT_PROCESS_SS2_SECOND_TERM_Q0: String = "sulphuric-acid-and-contact-process|ss2|second-term#0"
    const val SULPHURIC_ACID_AND_CONTACT_PROCESS_SS2_SECOND_TERM_Q1: String = "sulphuric-acid-and-contact-process|ss2|second-term#1"
    const val SULPHURIC_ACID_AND_CONTACT_PROCESS_SS2_SECOND_TERM_Q2: String = "sulphuric-acid-and-contact-process|ss2|second-term#2"

    const val NITROGEN_AND_ITS_COMPOUNDS_SS2_SECOND_TERM_Q0: String = "nitrogen-and-its-compounds|ss2|second-term#0"
    const val NITROGEN_AND_ITS_COMPOUNDS_SS2_SECOND_TERM_Q1: String = "nitrogen-and-its-compounds|ss2|second-term#1"
    const val NITROGEN_AND_ITS_COMPOUNDS_SS2_SECOND_TERM_Q2: String = "nitrogen-and-its-compounds|ss2|second-term#2"

    const val RENEWABLE_ENERGY_AND_RECYCLING_SS2_SECOND_TERM_Q0: String = "renewable-energy-and-recycling|ss2|second-term#0"
    const val RENEWABLE_ENERGY_AND_RECYCLING_SS2_SECOND_TERM_Q1: String = "renewable-energy-and-recycling|ss2|second-term#1"
    const val RENEWABLE_ENERGY_AND_RECYCLING_SS2_SECOND_TERM_Q2: String = "renewable-energy-and-recycling|ss2|second-term#2"

    const val INDUSTRIAL_CHEMISTRY_SS2_SECOND_TERM_Q0: String = "industrial-chemistry|ss2|second-term#0"
    const val INDUSTRIAL_CHEMISTRY_SS2_SECOND_TERM_Q1: String = "industrial-chemistry|ss2|second-term#1"
    const val INDUSTRIAL_CHEMISTRY_SS2_SECOND_TERM_Q2: String = "industrial-chemistry|ss2|second-term#2"

    const val REVISION_AND_EXAMINATION_SS2_SECOND_TERM_Q0: String = "revision-and-examination|ss2|second-term#0"
    const val REVISION_AND_EXAMINATION_SS2_SECOND_TERM_Q1: String = "revision-and-examination|ss2|second-term#1"
    const val REVISION_AND_EXAMINATION_SS2_SECOND_TERM_Q2: String = "revision-and-examination|ss2|second-term#2"

    const val EQUILIBRIUM_AND_LE_CHATELIER_PRINCIPLE_SS2_SECOND_TERM_Q0: String = "equilibrium-and-le-chatelier-principle|ss2|second-term#0"
    const val EQUILIBRIUM_AND_LE_CHATELIER_PRINCIPLE_SS2_SECOND_TERM_Q1: String = "equilibrium-and-le-chatelier-principle|ss2|second-term#1"
    const val EQUILIBRIUM_AND_LE_CHATELIER_PRINCIPLE_SS2_SECOND_TERM_Q2: String = "equilibrium-and-le-chatelier-principle|ss2|second-term#2"

    const val COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q0: String = "collision-theory-and-rate-graphs|ss2|second-term#0"
    const val COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q1: String = "collision-theory-and-rate-graphs|ss2|second-term#1"
    const val COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2: String = "collision-theory-and-rate-graphs|ss2|second-term#2"

    const val AMMONIA_AND_THE_HABER_PROCESS_SS2_SECOND_TERM_Q0: String = "ammonia-and-the-haber-process|ss2|second-term#0"
    const val AMMONIA_AND_THE_HABER_PROCESS_SS2_SECOND_TERM_Q1: String = "ammonia-and-the-haber-process|ss2|second-term#1"
    const val AMMONIA_AND_THE_HABER_PROCESS_SS2_SECOND_TERM_Q2: String = "ammonia-and-the-haber-process|ss2|second-term#2"

    const val SULFUR_DIOXIDE_AND_ENVIRONMENTAL_EFFECTS_SS2_SECOND_TERM_Q0: String = "sulfur-dioxide-and-environmental-effects|ss2|second-term#0"
    const val SULFUR_DIOXIDE_AND_ENVIRONMENTAL_EFFECTS_SS2_SECOND_TERM_Q1: String = "sulfur-dioxide-and-environmental-effects|ss2|second-term#1"
    const val SULFUR_DIOXIDE_AND_ENVIRONMENTAL_EFFECTS_SS2_SECOND_TERM_Q2: String = "sulfur-dioxide-and-environmental-effects|ss2|second-term#2"

    const val WATER_AND_WATER_TREATMENT_SS2_THIRD_TERM_Q0: String = "water-and-water-treatment|ss2|third-term#0"
    const val WATER_AND_WATER_TREATMENT_SS2_THIRD_TERM_Q1: String = "water-and-water-treatment|ss2|third-term#1"
    const val WATER_AND_WATER_TREATMENT_SS2_THIRD_TERM_Q2: String = "water-and-water-treatment|ss2|third-term#2"

    const val HARDNESS_OF_WATER_SS2_THIRD_TERM_Q0: String = "hardness-of-water|ss2|third-term#0"
    const val HARDNESS_OF_WATER_SS2_THIRD_TERM_Q1: String = "hardness-of-water|ss2|third-term#1"
    const val HARDNESS_OF_WATER_SS2_THIRD_TERM_Q2: String = "hardness-of-water|ss2|third-term#2"

    const val VOLUMETRIC_ANALYSIS_SS2_THIRD_TERM_Q0: String = "volumetric-analysis|ss2|third-term#0"
    const val VOLUMETRIC_ANALYSIS_SS2_THIRD_TERM_Q1: String = "volumetric-analysis|ss2|third-term#1"
    const val VOLUMETRIC_ANALYSIS_SS2_THIRD_TERM_Q2: String = "volumetric-analysis|ss2|third-term#2"

    const val TITRATION_SS2_THIRD_TERM_Q0: String = "titration|ss2|third-term#0"
    const val TITRATION_SS2_THIRD_TERM_Q1: String = "titration|ss2|third-term#1"
    const val TITRATION_SS2_THIRD_TERM_Q2: String = "titration|ss2|third-term#2"

    const val HEAT_OF_NEUTRALISATION_SS2_THIRD_TERM_Q0: String = "heat-of-neutralisation|ss2|third-term#0"
    const val HEAT_OF_NEUTRALISATION_SS2_THIRD_TERM_Q1: String = "heat-of-neutralisation|ss2|third-term#1"
    const val HEAT_OF_NEUTRALISATION_SS2_THIRD_TERM_Q2: String = "heat-of-neutralisation|ss2|third-term#2"

    const val QUALITATIVE_ANALYSIS_SS2_THIRD_TERM_Q0: String = "qualitative-analysis|ss2|third-term#0"
    const val QUALITATIVE_ANALYSIS_SS2_THIRD_TERM_Q1: String = "qualitative-analysis|ss2|third-term#1"
    const val QUALITATIVE_ANALYSIS_SS2_THIRD_TERM_Q2: String = "qualitative-analysis|ss2|third-term#2"

    const val PRACTICAL_CHEMISTRY_SS2_THIRD_TERM_Q0: String = "practical-chemistry|ss2|third-term#0"
    const val PRACTICAL_CHEMISTRY_SS2_THIRD_TERM_Q1: String = "practical-chemistry|ss2|third-term#1"
    const val PRACTICAL_CHEMISTRY_SS2_THIRD_TERM_Q2: String = "practical-chemistry|ss2|third-term#2"

    const val REVISION_AND_EXAMINATION_SS2_THIRD_TERM_Q0: String = "revision-and-examination|ss2|third-term#0"
    const val REVISION_AND_EXAMINATION_SS2_THIRD_TERM_Q1: String = "revision-and-examination|ss2|third-term#1"
    const val REVISION_AND_EXAMINATION_SS2_THIRD_TERM_Q2: String = "revision-and-examination|ss2|third-term#2"

    const val ACID_BASE_TITRATION_CALCULATIONS_SS2_THIRD_TERM_Q0: String = "acid-base-titration-calculations|ss2|third-term#0"
    const val ACID_BASE_TITRATION_CALCULATIONS_SS2_THIRD_TERM_Q1: String = "acid-base-titration-calculations|ss2|third-term#1"
    const val ACID_BASE_TITRATION_CALCULATIONS_SS2_THIRD_TERM_Q2: String = "acid-base-titration-calculations|ss2|third-term#2"

    const val QUALITATIVE_ANALYSIS_COMMON_IONS_SS2_THIRD_TERM_Q0: String = "qualitative-analysis-common-ions|ss2|third-term#0"
    const val QUALITATIVE_ANALYSIS_COMMON_IONS_SS2_THIRD_TERM_Q1: String = "qualitative-analysis-common-ions|ss2|third-term#1"
    const val QUALITATIVE_ANALYSIS_COMMON_IONS_SS2_THIRD_TERM_Q2: String = "qualitative-analysis-common-ions|ss2|third-term#2"

    const val WATER_PURIFICATION_AND_CHLORINATION_SS2_THIRD_TERM_Q0: String = "water-purification-and-chlorination|ss2|third-term#0"
    const val WATER_PURIFICATION_AND_CHLORINATION_SS2_THIRD_TERM_Q1: String = "water-purification-and-chlorination|ss2|third-term#1"
    const val WATER_PURIFICATION_AND_CHLORINATION_SS2_THIRD_TERM_Q2: String = "water-purification-and-chlorination|ss2|third-term#2"

    const val ENERGY_CHANGES_IN_REACTIONS_SS2_THIRD_TERM_Q0: String = "energy-changes-in-reactions|ss2|third-term#0"
    const val ENERGY_CHANGES_IN_REACTIONS_SS2_THIRD_TERM_Q1: String = "energy-changes-in-reactions|ss2|third-term#1"
    const val ENERGY_CHANGES_IN_REACTIONS_SS2_THIRD_TERM_Q2: String = "energy-changes-in-reactions|ss2|third-term#2"

    const val ALKANOIC_ACIDS_SS3_FIRST_TERM_Q0: String = "alkanoic-acids|ss3|first-term#0"
    const val ALKANOIC_ACIDS_SS3_FIRST_TERM_Q1: String = "alkanoic-acids|ss3|first-term#1"
    const val ALKANOIC_ACIDS_SS3_FIRST_TERM_Q2: String = "alkanoic-acids|ss3|first-term#2"
    const val ALKANOIC_ACIDS_SS3_FIRST_TERM_Q3: String = "alkanoic-acids|ss3|first-term#3"

    const val ESTERS_AND_ESTERIFICATION_SS3_FIRST_TERM_Q0: String = "esters-and-esterification|ss3|first-term#0"
    const val ESTERS_AND_ESTERIFICATION_SS3_FIRST_TERM_Q1: String = "esters-and-esterification|ss3|first-term#1"
    const val ESTERS_AND_ESTERIFICATION_SS3_FIRST_TERM_Q2: String = "esters-and-esterification|ss3|first-term#2"
    const val ESTERS_AND_ESTERIFICATION_SS3_FIRST_TERM_Q3: String = "esters-and-esterification|ss3|first-term#3"

    const val ORGANIC_REACTIONS_SS3_FIRST_TERM_Q0: String = "organic-reactions|ss3|first-term#0"
    const val ORGANIC_REACTIONS_SS3_FIRST_TERM_Q1: String = "organic-reactions|ss3|first-term#1"
    const val ORGANIC_REACTIONS_SS3_FIRST_TERM_Q2: String = "organic-reactions|ss3|first-term#2"
    const val ORGANIC_REACTIONS_SS3_FIRST_TERM_Q3: String = "organic-reactions|ss3|first-term#3"

    const val AMINES_AND_AMIDES_SS3_FIRST_TERM_Q0: String = "amines-and-amides|ss3|first-term#0"
    const val AMINES_AND_AMIDES_SS3_FIRST_TERM_Q1: String = "amines-and-amides|ss3|first-term#1"
    const val AMINES_AND_AMIDES_SS3_FIRST_TERM_Q2: String = "amines-and-amides|ss3|first-term#2"
    const val AMINES_AND_AMIDES_SS3_FIRST_TERM_Q3: String = "amines-and-amides|ss3|first-term#3"

    const val POLYMERS_SS3_FIRST_TERM_Q0: String = "polymers|ss3|first-term#0"
    const val POLYMERS_SS3_FIRST_TERM_Q1: String = "polymers|ss3|first-term#1"
    const val POLYMERS_SS3_FIRST_TERM_Q2: String = "polymers|ss3|first-term#2"
    const val POLYMERS_SS3_FIRST_TERM_Q3: String = "polymers|ss3|first-term#3"

    const val PETROCHEMICALS_SS3_FIRST_TERM_Q0: String = "petrochemicals|ss3|first-term#0"
    const val PETROCHEMICALS_SS3_FIRST_TERM_Q1: String = "petrochemicals|ss3|first-term#1"
    const val PETROCHEMICALS_SS3_FIRST_TERM_Q2: String = "petrochemicals|ss3|first-term#2"
    const val PETROCHEMICALS_SS3_FIRST_TERM_Q3: String = "petrochemicals|ss3|first-term#3"

    const val ENVIRONMENTAL_CHEMISTRY_SS3_FIRST_TERM_Q0: String = "environmental-chemistry|ss3|first-term#0"
    const val ENVIRONMENTAL_CHEMISTRY_SS3_FIRST_TERM_Q1: String = "environmental-chemistry|ss3|first-term#1"
    const val ENVIRONMENTAL_CHEMISTRY_SS3_FIRST_TERM_Q2: String = "environmental-chemistry|ss3|first-term#2"
    const val ENVIRONMENTAL_CHEMISTRY_SS3_FIRST_TERM_Q3: String = "environmental-chemistry|ss3|first-term#3"

    const val INDUSTRIAL_CHEMISTRY_SS3_FIRST_TERM_Q0: String = "industrial-chemistry|ss3|first-term#0"
    const val INDUSTRIAL_CHEMISTRY_SS3_FIRST_TERM_Q1: String = "industrial-chemistry|ss3|first-term#1"
    const val INDUSTRIAL_CHEMISTRY_SS3_FIRST_TERM_Q2: String = "industrial-chemistry|ss3|first-term#2"
    const val INDUSTRIAL_CHEMISTRY_SS3_FIRST_TERM_Q3: String = "industrial-chemistry|ss3|first-term#3"

    const val REVISION_AND_EXAMINATION_SS3_FIRST_TERM_Q0: String = "revision-and-examination|ss3|first-term#0"
    const val REVISION_AND_EXAMINATION_SS3_FIRST_TERM_Q1: String = "revision-and-examination|ss3|first-term#1"
    const val REVISION_AND_EXAMINATION_SS3_FIRST_TERM_Q2: String = "revision-and-examination|ss3|first-term#2"
    const val REVISION_AND_EXAMINATION_SS3_FIRST_TERM_Q3: String = "revision-and-examination|ss3|first-term#3"

    const val FUNCTIONAL_GROUPS_AND_ORGANIC_NAMING_SS3_FIRST_TERM_Q0: String = "functional-groups-and-organic-naming|ss3|first-term#0"
    const val FUNCTIONAL_GROUPS_AND_ORGANIC_NAMING_SS3_FIRST_TERM_Q1: String = "functional-groups-and-organic-naming|ss3|first-term#1"
    const val FUNCTIONAL_GROUPS_AND_ORGANIC_NAMING_SS3_FIRST_TERM_Q2: String = "functional-groups-and-organic-naming|ss3|first-term#2"
    const val FUNCTIONAL_GROUPS_AND_ORGANIC_NAMING_SS3_FIRST_TERM_Q3: String = "functional-groups-and-organic-naming|ss3|first-term#3"

    const val ADDITION_AND_SUBSTITUTION_REACTIONS_SS3_FIRST_TERM_Q0: String = "addition-and-substitution-reactions|ss3|first-term#0"
    const val ADDITION_AND_SUBSTITUTION_REACTIONS_SS3_FIRST_TERM_Q1: String = "addition-and-substitution-reactions|ss3|first-term#1"
    const val ADDITION_AND_SUBSTITUTION_REACTIONS_SS3_FIRST_TERM_Q2: String = "addition-and-substitution-reactions|ss3|first-term#2"
    const val ADDITION_AND_SUBSTITUTION_REACTIONS_SS3_FIRST_TERM_Q3: String = "addition-and-substitution-reactions|ss3|first-term#3"

    const val ESTERIFICATION_AND_POLYMERISATION_SS3_FIRST_TERM_Q0: String = "esterification-and-polymerisation|ss3|first-term#0"
    const val ESTERIFICATION_AND_POLYMERISATION_SS3_FIRST_TERM_Q1: String = "esterification-and-polymerisation|ss3|first-term#1"
    const val ESTERIFICATION_AND_POLYMERISATION_SS3_FIRST_TERM_Q2: String = "esterification-and-polymerisation|ss3|first-term#2"
    const val ESTERIFICATION_AND_POLYMERISATION_SS3_FIRST_TERM_Q3: String = "esterification-and-polymerisation|ss3|first-term#3"

    const val CRUDE_OIL_FRACTIONS_AND_USES_SS3_FIRST_TERM_Q0: String = "crude-oil-fractions-and-uses|ss3|first-term#0"
    const val CRUDE_OIL_FRACTIONS_AND_USES_SS3_FIRST_TERM_Q1: String = "crude-oil-fractions-and-uses|ss3|first-term#1"
    const val CRUDE_OIL_FRACTIONS_AND_USES_SS3_FIRST_TERM_Q2: String = "crude-oil-fractions-and-uses|ss3|first-term#2"
    const val CRUDE_OIL_FRACTIONS_AND_USES_SS3_FIRST_TERM_Q3: String = "crude-oil-fractions-and-uses|ss3|first-term#3"

    const val NUCLEAR_CHEMISTRY_SS3_SECOND_TERM_Q0: String = "nuclear-chemistry|ss3|second-term#0"
    const val NUCLEAR_CHEMISTRY_SS3_SECOND_TERM_Q1: String = "nuclear-chemistry|ss3|second-term#1"
    const val NUCLEAR_CHEMISTRY_SS3_SECOND_TERM_Q2: String = "nuclear-chemistry|ss3|second-term#2"
    const val NUCLEAR_CHEMISTRY_SS3_SECOND_TERM_Q3: String = "nuclear-chemistry|ss3|second-term#3"

    const val RADIOACTIVITY_SS3_SECOND_TERM_Q0: String = "radioactivity|ss3|second-term#0"
    const val RADIOACTIVITY_SS3_SECOND_TERM_Q1: String = "radioactivity|ss3|second-term#1"
    const val RADIOACTIVITY_SS3_SECOND_TERM_Q2: String = "radioactivity|ss3|second-term#2"
    const val RADIOACTIVITY_SS3_SECOND_TERM_Q3: String = "radioactivity|ss3|second-term#3"

    const val NUCLEAR_FISSION_AND_FUSION_SS3_SECOND_TERM_Q0: String = "nuclear-fission-and-fusion|ss3|second-term#0"
    const val NUCLEAR_FISSION_AND_FUSION_SS3_SECOND_TERM_Q1: String = "nuclear-fission-and-fusion|ss3|second-term#1"
    const val NUCLEAR_FISSION_AND_FUSION_SS3_SECOND_TERM_Q2: String = "nuclear-fission-and-fusion|ss3|second-term#2"
    const val NUCLEAR_FISSION_AND_FUSION_SS3_SECOND_TERM_Q3: String = "nuclear-fission-and-fusion|ss3|second-term#3"

    const val ORGANIC_CHEMISTRY_REVISION_SS3_SECOND_TERM_Q0: String = "organic-chemistry-revision|ss3|second-term#0"
    const val ORGANIC_CHEMISTRY_REVISION_SS3_SECOND_TERM_Q1: String = "organic-chemistry-revision|ss3|second-term#1"
    const val ORGANIC_CHEMISTRY_REVISION_SS3_SECOND_TERM_Q2: String = "organic-chemistry-revision|ss3|second-term#2"
    const val ORGANIC_CHEMISTRY_REVISION_SS3_SECOND_TERM_Q3: String = "organic-chemistry-revision|ss3|second-term#3"

    const val INORGANIC_CHEMISTRY_REVISION_SS3_SECOND_TERM_Q0: String = "inorganic-chemistry-revision|ss3|second-term#0"
    const val INORGANIC_CHEMISTRY_REVISION_SS3_SECOND_TERM_Q1: String = "inorganic-chemistry-revision|ss3|second-term#1"
    const val INORGANIC_CHEMISTRY_REVISION_SS3_SECOND_TERM_Q2: String = "inorganic-chemistry-revision|ss3|second-term#2"
    const val INORGANIC_CHEMISTRY_REVISION_SS3_SECOND_TERM_Q3: String = "inorganic-chemistry-revision|ss3|second-term#3"

    const val CHEMICAL_CALCULATIONS_SS3_SECOND_TERM_Q0: String = "chemical-calculations|ss3|second-term#0"
    const val CHEMICAL_CALCULATIONS_SS3_SECOND_TERM_Q1: String = "chemical-calculations|ss3|second-term#1"
    const val CHEMICAL_CALCULATIONS_SS3_SECOND_TERM_Q2: String = "chemical-calculations|ss3|second-term#2"
    const val CHEMICAL_CALCULATIONS_SS3_SECOND_TERM_Q3: String = "chemical-calculations|ss3|second-term#3"

    const val PRACTICAL_CHEMISTRY_SS3_SECOND_TERM_Q0: String = "practical-chemistry|ss3|second-term#0"
    const val PRACTICAL_CHEMISTRY_SS3_SECOND_TERM_Q1: String = "practical-chemistry|ss3|second-term#1"
    const val PRACTICAL_CHEMISTRY_SS3_SECOND_TERM_Q2: String = "practical-chemistry|ss3|second-term#2"
    const val PRACTICAL_CHEMISTRY_SS3_SECOND_TERM_Q3: String = "practical-chemistry|ss3|second-term#3"

    const val QUALITATIVE_ANALYSIS_SS3_SECOND_TERM_Q0: String = "qualitative-analysis|ss3|second-term#0"
    const val QUALITATIVE_ANALYSIS_SS3_SECOND_TERM_Q1: String = "qualitative-analysis|ss3|second-term#1"
    const val QUALITATIVE_ANALYSIS_SS3_SECOND_TERM_Q2: String = "qualitative-analysis|ss3|second-term#2"
    const val QUALITATIVE_ANALYSIS_SS3_SECOND_TERM_Q3: String = "qualitative-analysis|ss3|second-term#3"

    const val VOLUMETRIC_ANALYSIS_SS3_SECOND_TERM_Q0: String = "volumetric-analysis|ss3|second-term#0"
    const val VOLUMETRIC_ANALYSIS_SS3_SECOND_TERM_Q1: String = "volumetric-analysis|ss3|second-term#1"
    const val VOLUMETRIC_ANALYSIS_SS3_SECOND_TERM_Q2: String = "volumetric-analysis|ss3|second-term#2"
    const val VOLUMETRIC_ANALYSIS_SS3_SECOND_TERM_Q3: String = "volumetric-analysis|ss3|second-term#3"

    const val REVISION_AND_EXAMINATION_SS3_SECOND_TERM_Q0: String = "revision-and-examination|ss3|second-term#0"
    const val REVISION_AND_EXAMINATION_SS3_SECOND_TERM_Q1: String = "revision-and-examination|ss3|second-term#1"
    const val REVISION_AND_EXAMINATION_SS3_SECOND_TERM_Q2: String = "revision-and-examination|ss3|second-term#2"
    const val REVISION_AND_EXAMINATION_SS3_SECOND_TERM_Q3: String = "revision-and-examination|ss3|second-term#3"

    const val HALF_EQUATIONS_AND_REDOX_CELLS_SS3_SECOND_TERM_Q0: String = "half-equations-and-redox-cells|ss3|second-term#0"
    const val HALF_EQUATIONS_AND_REDOX_CELLS_SS3_SECOND_TERM_Q1: String = "half-equations-and-redox-cells|ss3|second-term#1"
    const val HALF_EQUATIONS_AND_REDOX_CELLS_SS3_SECOND_TERM_Q2: String = "half-equations-and-redox-cells|ss3|second-term#2"
    const val HALF_EQUATIONS_AND_REDOX_CELLS_SS3_SECOND_TERM_Q3: String = "half-equations-and-redox-cells|ss3|second-term#3"

    const val RADIOACTIVE_DECAY_AND_HALF_LIFE_SS3_SECOND_TERM_Q0: String = "radioactive-decay-and-half-life|ss3|second-term#0"
    const val RADIOACTIVE_DECAY_AND_HALF_LIFE_SS3_SECOND_TERM_Q1: String = "radioactive-decay-and-half-life|ss3|second-term#1"
    const val RADIOACTIVE_DECAY_AND_HALF_LIFE_SS3_SECOND_TERM_Q2: String = "radioactive-decay-and-half-life|ss3|second-term#2"
    const val RADIOACTIVE_DECAY_AND_HALF_LIFE_SS3_SECOND_TERM_Q3: String = "radioactive-decay-and-half-life|ss3|second-term#3"

    const val ORGANIC_QUALITATIVE_TESTS_SS3_SECOND_TERM_Q0: String = "organic-qualitative-tests|ss3|second-term#0"
    const val ORGANIC_QUALITATIVE_TESTS_SS3_SECOND_TERM_Q1: String = "organic-qualitative-tests|ss3|second-term#1"
    const val ORGANIC_QUALITATIVE_TESTS_SS3_SECOND_TERM_Q2: String = "organic-qualitative-tests|ss3|second-term#2"
    const val ORGANIC_QUALITATIVE_TESTS_SS3_SECOND_TERM_Q3: String = "organic-qualitative-tests|ss3|second-term#3"

    const val PERCENTAGE_YIELD_AND_ATOM_ECONOMY_SS3_SECOND_TERM_Q0: String = "percentage-yield-and-atom-economy|ss3|second-term#0"
    const val PERCENTAGE_YIELD_AND_ATOM_ECONOMY_SS3_SECOND_TERM_Q1: String = "percentage-yield-and-atom-economy|ss3|second-term#1"
    const val PERCENTAGE_YIELD_AND_ATOM_ECONOMY_SS3_SECOND_TERM_Q2: String = "percentage-yield-and-atom-economy|ss3|second-term#2"
    const val PERCENTAGE_YIELD_AND_ATOM_ECONOMY_SS3_SECOND_TERM_Q3: String = "percentage-yield-and-atom-economy|ss3|second-term#3"

    const val COMPREHENSIVE_WAEC_NECO_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q0: String = "comprehensive-waec-neco-chemistry-revision|ss3|third-term#0"
    const val COMPREHENSIVE_WAEC_NECO_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q1: String = "comprehensive-waec-neco-chemistry-revision|ss3|third-term#1"
    const val COMPREHENSIVE_WAEC_NECO_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q2: String = "comprehensive-waec-neco-chemistry-revision|ss3|third-term#2"
    const val COMPREHENSIVE_WAEC_NECO_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q3: String = "comprehensive-waec-neco-chemistry-revision|ss3|third-term#3"

    const val MOLE_AND_STOICHIOMETRY_REVISION_SS3_THIRD_TERM_Q0: String = "mole-and-stoichiometry-revision|ss3|third-term#0"
    const val MOLE_AND_STOICHIOMETRY_REVISION_SS3_THIRD_TERM_Q1: String = "mole-and-stoichiometry-revision|ss3|third-term#1"
    const val MOLE_AND_STOICHIOMETRY_REVISION_SS3_THIRD_TERM_Q2: String = "mole-and-stoichiometry-revision|ss3|third-term#2"
    const val MOLE_AND_STOICHIOMETRY_REVISION_SS3_THIRD_TERM_Q3: String = "mole-and-stoichiometry-revision|ss3|third-term#3"

    const val ORGANIC_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q0: String = "organic-chemistry-revision|ss3|third-term#0"
    const val ORGANIC_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q1: String = "organic-chemistry-revision|ss3|third-term#1"
    const val ORGANIC_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q2: String = "organic-chemistry-revision|ss3|third-term#2"
    const val ORGANIC_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q3: String = "organic-chemistry-revision|ss3|third-term#3"

    const val INORGANIC_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q0: String = "inorganic-chemistry-revision|ss3|third-term#0"
    const val INORGANIC_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q1: String = "inorganic-chemistry-revision|ss3|third-term#1"
    const val INORGANIC_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q2: String = "inorganic-chemistry-revision|ss3|third-term#2"
    const val INORGANIC_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q3: String = "inorganic-chemistry-revision|ss3|third-term#3"

    const val PHYSICAL_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q0: String = "physical-chemistry-revision|ss3|third-term#0"
    const val PHYSICAL_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q1: String = "physical-chemistry-revision|ss3|third-term#1"
    const val PHYSICAL_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q2: String = "physical-chemistry-revision|ss3|third-term#2"
    const val PHYSICAL_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q3: String = "physical-chemistry-revision|ss3|third-term#3"

    const val PRACTICAL_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q0: String = "practical-chemistry-revision|ss3|third-term#0"
    const val PRACTICAL_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q1: String = "practical-chemistry-revision|ss3|third-term#1"
    const val PRACTICAL_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q2: String = "practical-chemistry-revision|ss3|third-term#2"
    const val PRACTICAL_CHEMISTRY_REVISION_SS3_THIRD_TERM_Q3: String = "practical-chemistry-revision|ss3|third-term#3"

    const val PAST_QUESTION_STRATEGY_SS3_THIRD_TERM_Q0: String = "past-question-strategy|ss3|third-term#0"
    const val PAST_QUESTION_STRATEGY_SS3_THIRD_TERM_Q1: String = "past-question-strategy|ss3|third-term#1"
    const val PAST_QUESTION_STRATEGY_SS3_THIRD_TERM_Q2: String = "past-question-strategy|ss3|third-term#2"
    const val PAST_QUESTION_STRATEGY_SS3_THIRD_TERM_Q3: String = "past-question-strategy|ss3|third-term#3"

    const val MOCK_EXAMINATION_SS3_THIRD_TERM_Q0: String = "mock-examination|ss3|third-term#0"
    const val MOCK_EXAMINATION_SS3_THIRD_TERM_Q1: String = "mock-examination|ss3|third-term#1"
    const val MOCK_EXAMINATION_SS3_THIRD_TERM_Q2: String = "mock-examination|ss3|third-term#2"
    const val MOCK_EXAMINATION_SS3_THIRD_TERM_Q3: String = "mock-examination|ss3|third-term#3"

    const val WAEC_STYLE_STRUCTURED_CALCULATIONS_SS3_THIRD_TERM_Q0: String = "waec-style-structured-calculations|ss3|third-term#0"
    const val WAEC_STYLE_STRUCTURED_CALCULATIONS_SS3_THIRD_TERM_Q1: String = "waec-style-structured-calculations|ss3|third-term#1"
    const val WAEC_STYLE_STRUCTURED_CALCULATIONS_SS3_THIRD_TERM_Q2: String = "waec-style-structured-calculations|ss3|third-term#2"
    const val WAEC_STYLE_STRUCTURED_CALCULATIONS_SS3_THIRD_TERM_Q3: String = "waec-style-structured-calculations|ss3|third-term#3"

    const val PRACTICAL_PLANNING_AND_VARIABLES_SS3_THIRD_TERM_Q0: String = "practical-planning-and-variables|ss3|third-term#0"
    const val PRACTICAL_PLANNING_AND_VARIABLES_SS3_THIRD_TERM_Q1: String = "practical-planning-and-variables|ss3|third-term#1"
    const val PRACTICAL_PLANNING_AND_VARIABLES_SS3_THIRD_TERM_Q2: String = "practical-planning-and-variables|ss3|third-term#2"
    const val PRACTICAL_PLANNING_AND_VARIABLES_SS3_THIRD_TERM_Q3: String = "practical-planning-and-variables|ss3|third-term#3"

    const val INTERPRETING_TABLES_AND_GRAPHS_SS3_THIRD_TERM_Q0: String = "interpreting-tables-and-graphs|ss3|third-term#0"
    const val INTERPRETING_TABLES_AND_GRAPHS_SS3_THIRD_TERM_Q1: String = "interpreting-tables-and-graphs|ss3|third-term#1"
    const val INTERPRETING_TABLES_AND_GRAPHS_SS3_THIRD_TERM_Q2: String = "interpreting-tables-and-graphs|ss3|third-term#2"
    const val INTERPRETING_TABLES_AND_GRAPHS_SS3_THIRD_TERM_Q3: String = "interpreting-tables-and-graphs|ss3|third-term#3"

    const val TIMED_EXAM_TECHNIQUE_SS3_THIRD_TERM_Q0: String = "timed-exam-technique|ss3|third-term#0"
    const val TIMED_EXAM_TECHNIQUE_SS3_THIRD_TERM_Q1: String = "timed-exam-technique|ss3|third-term#1"
    const val TIMED_EXAM_TECHNIQUE_SS3_THIRD_TERM_Q2: String = "timed-exam-technique|ss3|third-term#2"
    const val TIMED_EXAM_TECHNIQUE_SS3_THIRD_TERM_Q3: String = "timed-exam-technique|ss3|third-term#3"

}
