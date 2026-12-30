package vocab.tv
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.focus.*
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.key.*
import androidx.compose.ui.unit.dp
import androidx.tv.material3.*
import kotlinx.coroutines.delay
import vocab.Card as Flashcard

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun TvFlashcards(cards: List<Flashcard>, handsFree: Boolean, speak: (String) -> Unit, onGrade: (Flashcard, Int) -> Unit) {
    if (cards.isEmpty()) { Text("No cards due"); return }
    var index by remember { mutableIntStateOf(0) }
    var flipped by remember { mutableStateOf(false) }
    val card = cards[index % cards.size]
    val angle by animateFloatAsState(if (flipped) 180f else 0f, label = "flip")
    val focus = remember { FocusRequester() }
    fun next() { flipped = false; index++ }
    LaunchedEffect(Unit) { focus.requestFocus() }
    LaunchedEffect(index, handsFree) {
        if (handsFree) { speak(card.term); delay(4000); flipped = true; speak(card.definition); delay(4000); next() }
    }
    Box(Modifier.fillMaxSize().padding(48.dp), contentAlignment = Alignment.Center) {
        Surface(onClick = { flipped = !flipped }, modifier = Modifier.fillMaxSize(0.8f).focusRequester(focus)
            .graphicsLayer { rotationY = angle; cameraDistance = 16 * density }
            .onPreviewKeyEvent {
                val q = when (it.key) { Key.DirectionLeft -> 1; Key.DirectionRight -> 4; else -> null }
                if (q != null && it.type == KeyEventType.KeyUp) { onGrade(card, q); next() }
                q != null
            }) {
            Box(Modifier.fillMaxSize().graphicsLayer { if (angle > 90f) rotationY = 180f }, contentAlignment = Alignment.Center) {
                Text(if (angle > 90f) card.definition else card.term, style = MaterialTheme.typography.displayLarge)
            }
        }
    }
}
