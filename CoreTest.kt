package vocab
import kotlin.test.*

class CoreTest {
    @Test fun intervalsGrow() {
        var s = review(SrsState(), 5, 100); assertEquals(101, s.dueDay)
        s = review(s, 5, 101); assertEquals(6, s.intervalDays)
        assertTrue(review(s, 4, 107).intervalDays > 6)
    }
    @Test fun lapseResetsButKeepsEase() {
        val s = review(SrsState(4, 30, 2.2), 1, 0)
        assertEquals(0, s.reps); assertEquals(1, s.intervalDays); assertEquals(2.2, s.ease)
    }
    @Test fun splitsColumns() = assertEquals(listOf(Row("book", "كتاب")),
        parseRows(listOf(Word("كتاب", 300, 2, 370, 22), Word("book", 0, 0, 80, 20))))
    @Test fun splitsSeparator() = assertEquals(Row("ice cream", "helado"),
        parseRows(listOf(Word("ice cream - helado", 0, 0, 200, 20))).single())
    @Test fun flagsMissingDefinition() =
        assertTrue(parseRows(listOf(Word("alone", 0, 0, 50, 20))).single().needsReview)
}
