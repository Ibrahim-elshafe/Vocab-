package vocab

data class Word(val text: String, val left: Int, val top: Int, val right: Int, val bottom: Int)
data class Row(val term: String, val definition: String) { val needsReview get() = term.isBlank() || definition.isBlank() }

fun isArabic(s: String) = s.any { it in '\u0600'..'\u06FF' }
private val separator = Regex("""\s*[=:|\t–—]\s*|\s+-\s+| {2,}""")

private fun join(words: List<Word>): String {
    val rtl = words.any { isArabic(it.text) }
    return words.sortedBy { if (rtl) -it.left else it.left }.joinToString(" ") { it.text }
}

/** Groups boxes into visual rows, then splits each at its widest gap or a separator. */
fun parseRows(words: List<Word>): List<Row> {
    val lines = mutableListOf<MutableList<Word>>()
    for (w in words.sortedBy { it.top + it.bottom }) {
        val line = lines.lastOrNull()
        val first = line?.first()
        if (first != null && (w.top + w.bottom) / 2 in first.top..first.bottom) line.add(w)
        else lines.add(mutableListOf(w))
    }
    return lines.map { split(it.sortedBy(Word::left)) }
}

private fun split(line: List<Word>): Row {
    val height = line.maxOf { it.bottom - it.top }
    val cut = (1 until line.size).maxByOrNull { line[it].left - line[it - 1].right }
    var parts = if (cut != null && line[cut].left - line[cut - 1].right > height * 1.5)
        listOf(join(line.take(cut)), join(line.drop(cut)))
    else join(line).split(separator, limit = 2)
    parts = parts.map { it.trim(' ', '-', ':', '=', '|') }
    if (parts.size < 2) return Row(parts[0], "")
    val (a, b) = parts
    // Mixed pages: non-Arabic is the term. All-Arabic pages: read right to left.
    val swap = isArabic(a) && (!isArabic(b) || isArabic(b))
    return if (swap) Row(b, a) else Row(a, b)
}
