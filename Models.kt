package vocab

data class Deck(val id: String, val title: String, val folderId: String? = null, val tags: List<String> = emptyList(),
    val isPublic: Boolean = false, val updatedAt: Long = 0, val deleted: Boolean = false)
data class Card(val id: String, val deckId: String, val term: String, val definition: String, val ipa: String? = null,
    val example: String? = null, val partOfSpeech: String? = null, val distractors: List<String> = emptyList(),
    val starred: Boolean = false, val srs: SrsState = SrsState(), val updatedAt: Long = 0, val deleted: Boolean = false)
enum class Mode { FLASHCARDS, LEARN, TEST, MATCH }
data class StudySession(val id: String, val deckId: String, val mode: Mode, val startedAt: Long, val endedAt: Long? = null)
data class ReviewLog(val id: String, val sessionId: String, val cardId: String, val quality: Int,
    val answeredWith: String?, val at: Long)
enum class JobStatus { QUEUED, RUNNING, NEEDS_REVIEW, DONE, FAILED }
data class ScanJob(val id: String, val imageUri: String, val status: JobStatus, val rows: List<Row> = emptyList(), val error: String? = null)
data class AIJob(val id: String, val kind: String, val prompt: String, val status: JobStatus, val resultRef: String? = null, val error: String? = null)
