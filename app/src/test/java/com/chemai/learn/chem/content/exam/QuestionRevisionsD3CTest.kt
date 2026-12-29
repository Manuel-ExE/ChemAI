package com.chemai.learn.chem.content.exam

import com.chemai.learn.chem.content.curriculum.CurriculumCatalog
import com.chemai.learn.data.local.FakeLearningDao
import com.chemai.learn.data.local.LearningRepository
import com.chemai.learn.domain.exam.ExamBoard
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

/**
 * Stage 6.2-D.3C guards: revision-2 replacements for academically redundant
 * questions. Permanent ids are retained, the frozen revision-1 content is
 * preserved byte-for-byte, current selection serves revision 2, and
 * historical (id, revision 1) resolution is untouched.
 *
 * The expected revision-1 content is NOT derived from the implementation: it
 * comes from the frozen baseline TSV captured pre-D.3A (same loader pattern
 * as [QuestionIdentityTest]). The expected revision-2 content below is the
 * independently reviewed replacement text for each replaced id.
 */
class QuestionRevisionsD3CTest {

    private data class BaselineRow(
        val id: String,
        val topicId: String,
        val level: String,
        val term: String,
        val topicTitle: String,
        val contentKey: String,
        val prompt: String,
        val correctIndex: Int,
        val options: List<String>,
        val explanation: String
    )

    private fun unescape(s: String): String = buildString {
        var i = 0
        while (i < s.length) {
            if (s[i] == '\\' && i + 1 < s.length) {
                when (s[i + 1]) {
                    'n' -> append('\n')
                    'r' -> append('\r')
                    't' -> append('\t')
                    '\\' -> append('\\')
                    else -> {
                        append(s[i])
                        append(s[i + 1])
                    }
                }
                i += 2
            } else {
                append(s[i])
                i++
            }
        }
    }

    private fun loadBaseline(): List<BaselineRow> {
        val stream = javaClass.getResourceAsStream("/exam/question-bank-baseline-3804e08.tsv")
        assertNotNull("frozen baseline resource must be present", stream)
        return stream!!.bufferedReader().readLines().filter { it.isNotEmpty() }.map { line ->
            val f = line.split('\t')
            assertEquals("baseline row must have 11 fields", 11, f.size)
            BaselineRow(
                id = unescape(f[1]),
                topicId = unescape(f[2]),
                level = unescape(f[3]),
                term = unescape(f[4]),
                topicTitle = unescape(f[5]),
                contentKey = unescape(f[6]),
                prompt = unescape(f[7]),
                correctIndex = f[8].toInt(),
                options = f[9].split('\u001F').map { unescape(it) },
                explanation = unescape(f[10])
            )
        }
    }

    private val baseline: List<BaselineRow> by lazy { loadBaseline() }
    private val baselineById: Map<String, BaselineRow> by lazy { baseline.associateBy { it.id } }

    /** One expected revision-2 replacement (independently reviewed text). */
    private data class ExpectedRev2(
        val prompt: String,
        val options: List<String>,
        val correctIndex: Int,
        val explanation: String
    )

    @Test
    fun permanentIdsPreservedAndActiveCountUnchanged() {
        // The active bank still holds exactly the 439 frozen ids — no id was
        // added, removed, or duplicated by publishing revision 2.
        assertEquals(439, QuestionIds.all.size)
        assertEquals(439, ExamQuestionBank.size)
        assertEquals(439, ExamQuestionBank.all.map { it.id }.toSet().size)
        assertEquals(439, ExamQuestionBank.current.size)
        assertEquals(439, ExamQuestionBank.current.map { it.id }.toSet().size)
        assertEquals(
            baseline.map { it.id }.toSet(),
            ExamQuestionBank.current.map { it.id }.toSet()
        )
        // Exactly the reviewed ids carry a revision 2 — no more, no fewer.
        val withRev2 = QuestionIds.all.filter {
            ExamQuestionBank.revisions.revisionsOf(it).size > 1
        }.toSet()
        assertEquals(REPLACED_IDS, withRev2)
        assertEquals(32, withRev2.size)
    }

    @Test
    fun revision1RemainsByteIdenticalToFrozenBaselineForEveryId() {
        baseline.forEach { row ->
            val rev1 = ExamQuestionBank.byIdAndRevision(row.id, 1)
            assertNotNull("revision 1 missing for ${row.id}", rev1)
            assertEquals(1, rev1!!.revision)
            assertEquals(row.topicId, rev1.topicId)
            assertEquals(row.level, rev1.level)
            assertEquals(row.term, rev1.term)
            assertEquals(row.topicTitle, rev1.topicTitle)
            assertEquals(row.contentKey, rev1.contentKey)
            assertEquals("prompt of ${row.id}", row.prompt, rev1.prompt)
            assertEquals("options of ${row.id}", row.options, rev1.options)
            assertEquals("correctIndex of ${row.id}", row.correctIndex, rev1.correctIndex)
            assertEquals("explanation of ${row.id}", row.explanation, rev1.explanation)
            // The frozen `all` list is still exactly the revision-1 bank.
            val frozen = ExamQuestionBank.all.single { it.id == row.id }
            assertEquals(rev1, frozen)
        }
    }

    @Test
    fun revision2ResolvesWithReviewedContentAndSameScope() {
        EXPECTED_REV2.forEach { (id, expected) ->
            val base = baselineById.getValue(id)
            val rev2 = ExamQuestionBank.byIdAndRevision(id, 2)
            assertNotNull("revision 2 missing for $id", rev2)
            assertEquals(2, rev2!!.revision)
            assertEquals("prompt of $id", expected.prompt, rev2.prompt)
            assertEquals("options of $id", expected.options, rev2.options)
            assertEquals("correctIndex of $id", expected.correctIndex, rev2.correctIndex)
            assertEquals("explanation of $id", expected.explanation, rev2.explanation)
            // Same topic/level/term scope as revision 1.
            assertEquals(base.topicId, rev2.topicId)
            assertEquals(base.level, rev2.level)
            assertEquals(base.term, rev2.term)
            assertEquals(base.topicTitle, rev2.topicTitle)
            assertEquals(base.contentKey, rev2.contentKey)
            // Well-formed single-answer question.
            assertEquals(4, rev2.options.size)
            assertTrue(rev2.prompt.isNotBlank())
            assertTrue(rev2.correctIndex in rev2.options.indices)
            assertEquals(4, rev2.options.toSet().size)
            // Registration state.
            assertEquals(listOf(1, 2), ExamQuestionBank.revisions.revisionsOf(id))
            assertTrue(ExamQuestionBank.revisions.contains(id, 1))
            assertTrue(ExamQuestionBank.revisions.contains(id, 2))
        }
    }

    @Test
    fun currentLookupReturnsNewestRevisionAndSelectionServesIt() {
        REPLACED_IDS.forEach { id ->
            val current = ExamQuestionBank.byId(id)
            assertNotNull("current lookup failed for $id", current)
            assertEquals("byId must return revision 2 for $id", 2, current!!.revision)
            assertEquals(ExamQuestionBank.byIdAndRevision(id, 2), current)
            // `current` (and therefore papers/levels/boards) serves rev 2.
            val inCurrent = ExamQuestionBank.current.single { it.id == id }
            assertEquals(2, inCurrent.revision)
            assertEquals(current, inCurrent)
        }
        // Unreplaced ids still serve revision 1 everywhere.
        QuestionIds.all.filter { it !in REPLACED_IDS }.forEach { id ->
            assertEquals(1, ExamQuestionBank.byId(id)!!.revision)
            assertEquals(listOf(1), ExamQuestionBank.revisions.revisionsOf(id))
        }
        // Board papers draw current revisions only.
        ExamBoard.entries.forEach { board ->
            val paper = ExamQuestionBank.paper(board, seed = 7L)
            paper.forEach { q ->
                assertEquals(
                    "paper must serve the current revision of ${q.id}",
                    ExamQuestionBank.byId(q.id), q
                )
            }
        }
        // Topic quizzes (currentPracticeFor) also serve revision 2.
        val topic = CurriculumCatalog.resolveTopic(
            "organic-chemistry-revision|ss3|third-term"
        )!!
        val practice = CurriculumCatalog.currentPracticeFor(topic)
        val rev2First = ExamQuestionBank.byIdAndRevision(
            "organic-chemistry-revision|ss3|third-term#0", 2
        )!!
        assertEquals(rev2First.prompt, practice[0].prompt)
        assertEquals(rev2First.options, practice[0].options)
        assertEquals(rev2First.correctIndex, practice[0].correctIndex)
        // The frozen template source is untouched.
        val frozen = CurriculumCatalog.practiceFor(topic)
        assertEquals(baselineById.getValue("organic-chemistry-revision|ss3|third-term#0").prompt, frozen[0].prompt)
    }

    @Test
    fun historicalIndicesStayValidAgainstOriginalOptions() {
        // For every replaced id, revision 1's ordered options and key are the
        // frozen ones, so a stored chosenIndex still means what it meant when
        // recorded. Revision 2 is a different question behind the same id.
        REPLACED_IDS.forEach { id ->
            val base = baselineById.getValue(id)
            val rev1 = ExamQuestionBank.byIdAndRevision(id, 1)!!
            assertEquals(base.options, rev1.options)
            assertEquals(base.options[base.correctIndex], rev1.options[rev1.correctIndex])
            val rev2 = ExamQuestionBank.byIdAndRevision(id, 2)!!
            assertTrue("revision 2 must be genuinely new content for $id", rev2.prompt != rev1.prompt)
        }
        // Spot-check the protected Q223 behaviour inside the same contract.
        val q223 = ExamQuestionBank.byIdAndRevision(
            QuestionIds.COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2, 1
        )!!
        assertEquals("5 cm³/s", q223.options[1])
        assertEquals("1.67 cm³/s", q223.options[q223.correctIndex])
        assertEquals(0, q223.correctIndex)
        // Q223 itself was NOT replaced.
        assertEquals(
            listOf(1),
            ExamQuestionBank.revisions.revisionsOf(
                QuestionIds.COLLISION_THEORY_AND_RATE_GRAPHS_SS2_SECOND_TERM_Q2
            )
        )
    }

    @Test
    fun unknownIdsAndRevisionsNeverFallBack() {
        REPLACED_IDS.forEach { id ->
            assertNull(ExamQuestionBank.byIdAndRevision(id, 3))
            assertNull(ExamQuestionBank.byIdAndRevision(id, 0))
            assertNull(ExamQuestionBank.byIdAndRevision(id, -1))
            assertNull(ExamQuestionBank.byIdAndRevision(id, 99))
        }
        assertNull(ExamQuestionBank.byIdAndRevision("no-such-question", 1))
        assertNull(ExamQuestionBank.byIdAndRevision("no-such-question", 2))
        assertNull(ExamQuestionBank.byId("no-such-question"))
        assertTrue(ExamQuestionBank.revisions.revisionsOf("no-such-question").isEmpty())
    }

    @Test
    fun duplicateRevisionRegistrationIsRejected() {
        // Isolated registry: re-registering any existing (id, revision) —
        // revision 1 or the new revision 2 — must throw, never overwrite.
        val registry = buildQuestionRevisionRegistry(ExamQuestionBank.all)
        val replacedId = "chemical-industries|ss1|first-term#0"
        val rev2 = ExamQuestionBank.byIdAndRevision(replacedId, 2)!!
        registry.register(rev2)
        assertEquals(listOf(1, 2), registry.revisionsOf(replacedId))
        try {
            registry.register(rev2.copy(prompt = "tampered"))
            fail("re-registering revision 2 must throw")
        } catch (expected: IllegalStateException) {
            assertTrue(expected.message!!.contains(replacedId))
        }
        try {
            registry.register(rev2)
            fail("re-registering the identical revision 2 must throw")
        } catch (expected: IllegalStateException) {
            // expected
        }
        assertEquals(rev2, registry.byIdAndRevision(replacedId, 2))
        assertEquals(2, registry.byId(replacedId)!!.revision)
    }

    @Test
    fun newRecordsStorePresentedRevisionWhileHistoricalStayIntact() = runBlocking {
        val dao = FakeLearningDao()
        val repo = LearningRepository(dao)
        val replacedId = "chemical-industries|ss1|first-term#0"

        // A historical revision-1 wrong answer resolves against rev 1 and is
        // left untouched by later revision-2 activity.
        repo.recordWrongAnswer(replacedId, "chemical-industries|ss1|first-term", 1, 19_000L, questionRevision = 1)
        // A new wrong answer against the presented revision 2 stores 2.
        repo.recordWrongAnswer(replacedId, "chemical-industries|ss1|first-term", 0, 19_001L, questionRevision = 2)
        val wrong = repo.wrongAnswers.first()
        assertEquals(2, wrong.size)
        assertEquals(setOf(1, 2), wrong.map { it.questionRevision }.toSet())
        // Each stored index resolves against its own revision's options.
        wrong.forEach { row ->
            val resolved = ExamQuestionBank.byIdAndRevision(row.questionId, row.questionRevision)
            assertNotNull(resolved)
            assertTrue(row.chosenIndex in resolved!!.options.indices)
        }
        val rev1Row = wrong.single { it.questionRevision == 1 }
        assertEquals(
            baselineById.getValue(replacedId).options[rev1Row.chosenIndex],
            ExamQuestionBank.byIdAndRevision(replacedId, 1)!!.options[rev1Row.chosenIndex]
        )

        // Bookmarks likewise: the presented revision is what gets stored.
        assertTrue(repo.toggleBookmark(replacedId, "chemical-industries|ss1|first-term", questionRevision = 2))
        assertEquals(2, dao.bookmark(replacedId, 2)?.questionRevision)
        assertNull(dao.bookmark(replacedId, 1))
        assertEquals(2, repo.bookmarks.first().single().questionRevision)
    }

    companion object {
        /** The 32 ids published as revision 2 in Stage 6.2-D.3C. */
        val REPLACED_IDS: Set<String> = setOf(
            "chemical-industries|ss1|first-term#0",
            "symbols-formulae-and-equations|ss1|first-term#0",
            "bases-and-salts|ss1|second-term#0",
            "bases-and-salts|ss1|second-term#2",
            "water-and-hardness|ss1|second-term#0",
            "water-and-hardness|ss1|second-term#1",
            "chemical-industries|ss1|third-term#2",
            "chemical-industries|ss1|third-term#3",
            "revision-and-examination|ss1|third-term#1",
            "revision-and-examination|ss1|third-term#3",
            "alkanes-and-alkenes-introductory-comparison|ss1|third-term#2",
            "periodic-table-and-periodicity|ss2|first-term#2",
            "equilibrium-and-le-chatelier-principle|ss2|second-term#0",
            "organic-reactions|ss3|first-term#0",
            "industrial-chemistry|ss3|first-term#0",
            "industrial-chemistry|ss3|first-term#1",
            "industrial-chemistry|ss3|first-term#3",
            "revision-and-examination|ss3|first-term#2",
            "functional-groups-and-organic-naming|ss3|first-term#0",
            "organic-chemistry-revision|ss3|second-term#1",
            "practical-chemistry|ss3|second-term#0",
            "half-equations-and-redox-cells|ss3|second-term#0",
            "comprehensive-waec-neco-chemistry-revision|ss3|third-term#2",
            "mole-and-stoichiometry-revision|ss3|third-term#3",
            "organic-chemistry-revision|ss3|third-term#0",
            "organic-chemistry-revision|ss3|third-term#1",
            "organic-chemistry-revision|ss3|third-term#2",
            "organic-chemistry-revision|ss3|third-term#3",
            "physical-chemistry-revision|ss3|third-term#0",
            "physical-chemistry-revision|ss3|third-term#1",
            "practical-chemistry-revision|ss3|third-term#2",
            "past-question-strategy|ss3|third-term#1"
        )

        private val EXPECTED_REV2: Map<String, ExpectedRev2> = mapOf(
            "chemical-industries|ss1|first-term#0" to ExpectedRev2(
                "In the Contact process, the catalyst is supported on a material that provides",
                listOf("a large surface area for the gases to pass over", "a supply of hydrogen gas", "a strongly acidic solution", "protection from the heat of the reaction"),
                0,
                "The vanadium(V) oxide catalyst in the Contact process is spread over a large surface so that the reacting gases come into contact with as much catalyst as possible, which increases the rate of reaction."
            ),
            "symbols-formulae-and-equations|ss1|first-term#0" to ExpectedRev2(
                "In the formula 3H₂O, what does the number 3 show?",
                listOf("There are three hydrogen atoms in one water molecule", "There are three water molecules", "There are three oxygen atoms in one water molecule", "There are six water molecules"),
                1,
                "The coefficient 3 before H₂O means three molecules of water. Each molecule contains two hydrogen atoms and one oxygen atom; the coefficient multiplies the whole formula."
            ),
            "bases-and-salts|ss1|second-term#0" to ExpectedRev2(
                "Which equation correctly represents the reaction between copper(II) oxide and dilute sulfuric acid?",
                listOf("CuO + H₂SO₄ → CuSO₄ + H₂O", "CuO + H₂SO₄ → Cu₂SO₄ + H₂O", "CuO + H₂SO₄ → CuSO₄ + H₂ (gas evolved)", "CuO + H₂SO₄ → CuSO₃ + H₂O"),
                0,
                "Copper(II) oxide is a basic oxide. It reacts with sulfuric acid to form copper(II) sulfate and water: CuO + H₂SO₄ → CuSO₄ + H₂O."
            ),
            "bases-and-salts|ss1|second-term#2" to ExpectedRev2(
                "Which salt is formed when hydrochloric acid is completely neutralised by potassium hydroxide?",
                listOf("Potassium chloride", "Potassium carbonate", "Potassium sulfate", "Potassium nitrate"),
                0,
                "Hydrochloric acid provides chloride ions and potassium hydroxide provides potassium ions. They react to form potassium chloride and water: HCl + KOH → KCl + H₂O."
            ),
            "water-and-hardness|ss1|second-term#0" to ExpectedRev2(
                "When water containing calcium hydrogencarbonate is boiled, what change helps remove its temporary hardness?",
                listOf("Calcium carbonate forms as an insoluble solid", "Calcium sulphate forms as an insoluble solid", "Sodium chloride forms and settles out", "Calcium hydrogencarbonate becomes more soluble"),
                0,
                "On boiling, dissolved calcium hydrogencarbonate decomposes to form insoluble calcium carbonate, carbon dioxide and water. The calcium carbonate precipitate can be separated from the water, reducing its temporary hardness."
            ),
            "water-and-hardness|ss1|second-term#1" to ExpectedRev2(
                "A sample of hard water remains hard after boiling. Which dissolved salt could be responsible?",
                listOf("Calcium sulphate", "Calcium hydrogencarbonate", "Sodium chloride", "Potassium nitrate"),
                0,
                "Calcium sulphate dissolves to give calcium ions that cause permanent hardness, which is not removed by boiling. Calcium hydrogencarbonate causes temporary hardness and can be decomposed by boiling; sodium chloride and potassium nitrate do not cause hardness."
            ),
            "chemical-industries|ss1|third-term#2" to ExpectedRev2(
                "In the Contact process, which substances react to form sulphur trioxide?",
                listOf("Sulphur dioxide and oxygen", "Sulphur trioxide and hydrogen", "Sulphur and hydrogen", "Sulphur dioxide and nitrogen"),
                0,
                "Sulphur dioxide reacts with oxygen to form sulphur trioxide in the Contact process: 2SO₂ + O₂ ⇌ 2SO₃."
            ),
            "chemical-industries|ss1|third-term#3" to ExpectedRev2(
                "In an industrial reaction, a catalyst is used mainly to",
                listOf("increase the rate of reaction without being used up overall", "increase the amount of product allowed by the equilibrium", "supply one of the reactants", "make the reaction exothermic"),
                0,
                "A catalyst increases the rate of a reaction and is regenerated, so it is not used up overall. It does not change the equilibrium position or turn an endothermic reaction into an exothermic one."
            ),
            "revision-and-examination|ss1|third-term#1" to ExpectedRev2(
                "When methane burns completely in excess oxygen, which products are formed?",
                listOf("Carbon dioxide and water", "Carbon monoxide and water", "Carbon dioxide and hydrogen", "Carbon and water"),
                0,
                "Complete combustion of methane in sufficient oxygen produces carbon dioxide and water. The carbon and hydrogen atoms in methane are oxidised to these products."
            ),
            "revision-and-examination|ss1|third-term#3" to ExpectedRev2(
                "Which feature of metallic bonding helps explain why a metal can be hammered into a sheet?",
                listOf("Layers of positive metal ions can slide past one another while remaining attracted to delocalised electrons.", "Metal atoms are joined by rigid covalent bonds that all break when the metal is hammered.", "The metal's electrons leave the solid, allowing its positive ions to spread apart.", "The layers are held together only by weak forces, so they separate easily when struck."),
                0,
                "In the usual model of metallic bonding, positive metal ions are arranged in layers and attracted to delocalised electrons. When a metal is hammered, the layers can slide while this attraction continues, so the metal changes shape rather than shattering easily."
            ),
            "alkanes-and-alkenes-introductory-comparison|ss1|third-term#2" to ExpectedRev2(
                "Which statement correctly compares ethane and ethene?",
                listOf("Ethane contains a carbon-carbon double bond, while ethene contains only single bonds.", "Ethane contains only single carbon-carbon bonds, while ethene contains a carbon-carbon double bond.", "Both ethane and ethene contain a carbon-carbon double bond.", "Neither ethane nor ethene contains carbon-carbon bonds."),
                1,
                "Ethane is a saturated alkane with a single carbon-carbon bond. Ethene is an unsaturated alkene with a carbon-carbon double bond."
            ),
            "periodic-table-and-periodicity|ss2|first-term#2" to ExpectedRev2(
                "Down Group 1 from lithium to caesium, the metallic character of the elements generally",
                listOf("increases", "decreases", "remains the same", "changes irregularly"),
                0,
                "Metallic character increases down Group 1. The outer electron is farther from the nucleus and is more easily lost, so the elements show stronger metallic behaviour down the group."
            ),
            "equilibrium-and-le-chatelier-principle|ss2|second-term#0" to ExpectedRev2(
                "For the equilibrium N₂(g) + 3H₂(g) ⇌ 2NH₃(g), what happens when more nitrogen gas is added at equilibrium?",
                listOf("The equilibrium shifts to the left", "The equilibrium shifts to the right", "The equilibrium does not shift", "The reaction stops"),
                1,
                "Adding nitrogen increases the concentration of a reactant. The system responds by using some of the added nitrogen, so the equilibrium shifts to the right and forms more ammonia."
            ),
            "organic-reactions|ss3|first-term#0" to ExpectedRev2(
                "When ethanol is warmed with excess acidified potassium dichromate (an oxidising agent), the main organic product is",
                listOf("ethanoic acid", "ethyl ethanoate", "ethene", "ethane"),
                0,
                "Oxidation of ethanol with an oxidising agent such as excess acidified potassium dichromate converts the alcohol into ethanoic acid. This is different from esterification, in which ethanol reacts with an acid to form an ester."
            ),
            "industrial-chemistry|ss3|first-term#0" to ExpectedRev2(
                "Why is the Haber process operated at a moderate temperature rather than at a very low temperature?",
                listOf("A moderate temperature gives a useful reaction rate, although a lower temperature would favour a greater equilibrium yield of ammonia", "A moderate temperature makes the reaction irreversible", "A moderate temperature increases the equilibrium constant compared with every lower temperature", "A moderate temperature removes the need to recycle unreacted gases"),
                0,
                "The forward Haber reaction is exothermic, so a lower temperature would favour ammonia at equilibrium, but the reaction would proceed too slowly for practical production. A moderate temperature is a compromise that gives a useful rate while maintaining a reasonable yield."
            ),
            "industrial-chemistry|ss3|first-term#1" to ExpectedRev2(
                "After the gases leave the Haber reactor, the mixture is cooled. What is the main purpose of this step?",
                listOf("To liquefy ammonia so it can be separated from unreacted nitrogen and hydrogen", "To convert ammonia back into nitrogen and hydrogen", "To dissolve the iron catalyst in the product mixture", "To raise the reactor temperature and speed up the reaction"),
                0,
                "Cooling condenses ammonia, allowing it to be separated from the nitrogen and hydrogen, which remain gaseous under the separation conditions. The unreacted gases can then be returned to the reactor."
            ),
            "industrial-chemistry|ss3|first-term#3" to ExpectedRev2(
                "In the Haber process, the nitrogen used as a reactant is obtained mainly from",
                listOf("air", "limestone", "crude oil", "seawater"),
                0,
                "Nitrogen makes up about 78% of air, so air is the main source of nitrogen for the Haber process. The other listed substances are not the source of its nitrogen feedstock."
            ),
            "revision-and-examination|ss3|first-term#2" to ExpectedRev2(
                "In a chemistry examination, what is normally required by the instruction 'explain'?",
                listOf("Give reasons or show how or why something happens", "List names without giving any details", "Draw an apparatus and label its parts", "Calculate a numerical answer from given data"),
                0,
                "'Explain' requires reasons or an account of how or why something happens; it asks for more than simply naming or listing items."
            ),
            "functional-groups-and-organic-naming|ss3|first-term#0" to ExpectedRev2(
                "What is the correct name of the compound CH₃CH₂CH₂CH₃?",
                listOf("2-methylpropane", "butane", "but-1-ene", "butan-1-ol"),
                1,
                "The structure has a continuous chain of four carbon atoms and only single bonds, so its IUPAC name is butane."
            ),
            "organic-chemistry-revision|ss3|second-term#1" to ExpectedRev2(
                "When ethanol reacts with sodium, which gas is released?",
                listOf("Hydrogen", "Oxygen", "Carbon dioxide", "Nitrogen"),
                0,
                "Ethanol reacts with sodium to form sodium ethoxide and hydrogen gas. The hydrogen is released as bubbles."
            ),
            "practical-chemistry|ss3|second-term#0" to ExpectedRev2(
                "Before filling a burette for a titration, it should be rinsed with",
                listOf("distilled water only", "the solution that will be placed in the burette", "the indicator solution", "a suspension of the solid being analysed"),
                1,
                "Rinsing the burette with the solution it will contain removes leftover water or other substances that could dilute or contaminate the solution and affect the titration result."
            ),
            "half-equations-and-redox-cells|ss3|second-term#0" to ExpectedRev2(
                "Which is the correctly written oxidation half-equation for magnesium forming Mg²⁺ ions?",
                listOf("Mg → Mg²⁺ + 2e⁻", "Mg + 2e⁻ → Mg²⁺", "Mg → Mg²⁺ + e⁻", "Mg²⁺ + 2e⁻ → Mg"),
                0,
                "A magnesium atom loses two electrons to form an Mg²⁺ ion. The electrons appear on the product side, and Mg → Mg²⁺ + 2e⁻ balances both atoms and charge."
            ),
            "comprehensive-waec-neco-chemistry-revision|ss3|third-term#2" to ExpectedRev2(
                "At s.t.p., what volume is occupied by 0.25 mol of a gas?",
                listOf("2.8 dm³", "5.6 dm³", "11.2 dm³", "22.4 dm³"),
                1,
                "At s.t.p., 1 mol of gas occupies 22.4 dm³. Therefore, 0.25 mol occupies 0.25 × 22.4 = 5.6 dm³."
            ),
            "mole-and-stoichiometry-revision|ss3|third-term#3" to ExpectedRev2(
                "In the reaction 2H₂ + O₂ → 2H₂O, how many moles of water can form from 3 mol of oxygen if hydrogen is in excess?",
                listOf("2 mol", "3 mol", "5 mol", "6 mol"),
                3,
                "The balanced equation shows that 1 mol of O₂ forms 2 mol of H₂O. Therefore, 3 mol of O₂ forms 3 × 2 = 6 mol of H₂O when hydrogen is in excess."
            ),
            "organic-chemistry-revision|ss3|third-term#0" to ExpectedRev2(
                "When ethene is reacted with steam over a phosphoric acid catalyst, the main organic product is",
                listOf("ethanol", "ethane", "ethanoic acid", "ethene"),
                0,
                "Ethene adds water across its carbon–carbon double bond in the presence of a phosphoric acid catalyst. This hydration reaction forms ethanol."
            ),
            "organic-chemistry-revision|ss3|third-term#1" to ExpectedRev2(
                "When ethanol is heated with concentrated tetraoxosulphate(VI) acid at about 170 °C, the main organic product is",
                listOf("ethene", "ethyl ethanoate", "ethanoic acid", "ethane"),
                0,
                "Hot concentrated acid removes water from ethanol (dehydration), forming ethene. This is different from esterification, which uses lower temperatures and forms an ester."
            ),
            "organic-chemistry-revision|ss3|third-term#2" to ExpectedRev2(
                "Which test distinguishes a saturated hydrocarbon from an unsaturated one?",
                listOf("Bromine water is decolourised by the unsaturated compound only", "Both compounds decolourise bromine water equally", "Only the saturated compound decolourises bromine water", "Litmus paper changes colour with the unsaturated compound"),
                0,
                "An unsaturated hydrocarbon contains a carbon–carbon double bond, so it adds bromine and decolourises bromine water. A saturated hydrocarbon has only single bonds and does not decolourise bromine water under these conditions."
            ),
            "organic-chemistry-revision|ss3|third-term#3" to ExpectedRev2(
                "Which compound is the monomer from which poly(ethene) is made?",
                listOf("ethene", "ethane", "methane", "ethanoic acid"),
                0,
                "Poly(ethene) is formed by addition polymerisation, in which many small ethene molecules join together. Ethene is therefore the monomer of poly(ethene)."
            ),
            "physical-chemistry-revision|ss3|third-term#0" to ExpectedRev2(
                "For the equilibrium 2NO₂(g) ⇌ N₂O₄(g), which change makes the mixture become lighter in colour?",
                listOf("Increasing the pressure", "Raising the temperature", "Adding more NO₂", "Removing some N₂O₄"),
                0,
                "NO₂ is brown and N₂O₄ is colourless. Increasing the pressure shifts the equilibrium towards the side with fewer gas molecules, N₂O₄, so less brown NO₂ is present and the mixture becomes lighter."
            ),
            "physical-chemistry-revision|ss3|third-term#1" to ExpectedRev2(
                "A catalyst is added to a reversible reaction that has not yet reached equilibrium. What is its effect?",
                listOf("It shifts the equilibrium towards the products.", "It shifts the equilibrium towards the reactants.", "It helps the reaction reach equilibrium sooner without changing the equilibrium composition.", "It changes the equilibrium constant."),
                2,
                "A catalyst speeds up both the forward and reverse reactions, so equilibrium is reached sooner. It does not change the equilibrium position or the equilibrium constant."
            ),
            "practical-chemistry-revision|ss3|third-term#2" to ExpectedRev2(
                "When reading a burette during a titration, the eye should be level with",
                listOf("the top of the liquid column", "the bottom of the meniscus", "the midpoint of the liquid column", "the burette tap"),
                1,
                "The volume is read at the bottom of the meniscus with the eye level with it, so that the reading is not distorted by looking from above or below."
            ),
            "past-question-strategy|ss3|third-term#1" to ExpectedRev2(
                "When a question asks you to compare two substances, the best response is to",
                listOf("state relevant similarities and differences", "give only the name of one substance", "write an unrelated definition", "copy the question without answering"),
                0,
                "To compare two substances, identify relevant properties they share and/or how those properties differ, making the comparison clear for each substance."
            )
        )
    }
}
