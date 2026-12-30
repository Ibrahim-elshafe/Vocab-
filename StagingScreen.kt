package vocab.mobile
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import vocab.Row as Pair2

@Composable
fun StagingScreen(initial: List<Pair2>, onImport: (List<Pair2>) -> Unit) {
    val rows = remember(initial) { mutableStateListOf<Pair2>().apply { addAll(initial) } }
    Column(Modifier.fillMaxSize().safeDrawingPadding().padding(16.dp)) {
        LazyColumn(Modifier.weight(1f)) {
            itemsIndexed(rows) { i, r ->
                Card(Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                    Column(Modifier.padding(8.dp)) {
                        OutlinedTextField(r.term, { rows[i] = r.copy(term = it) }, label = { Text("Term") }, isError = r.term.isBlank())
                        OutlinedTextField(r.definition, { rows[i] = r.copy(definition = it) }, label = { Text("Definition") }, isError = r.definition.isBlank())
                        Row {
                            TextButton({ rows[i] = Pair2(r.definition, r.term) }) { Text("Swap") }
                            TextButton({ rows.add(i + 1, Pair2("", "")) }) { Text("Add below") }
                            if (i > 0) TextButton({
                                val p = rows[i - 1]
                                rows[i - 1] = Pair2("${p.term} ${r.term}".trim(), "${p.definition} ${r.definition}".trim())
                                rows.removeAt(i)
                            }) { Text("Merge up") }
                            TextButton({ rows.removeAt(i) }) { Text("Delete") }
                        }
                    }
                }
            }
        }
        Button({ onImport(rows.toList()) }, Modifier.fillMaxWidth(),
            enabled = rows.isNotEmpty() && rows.none { it.needsReview }) { Text("Import ${rows.size} cards") }
    }
}
