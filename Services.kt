package vocab

interface OcrEngine { suspend fun read(imageUri: String): List<Word> }
interface Tts { fun speak(text: String, languageTag: String) }
interface Llm {
    suspend fun cards(source: String): List<Row>
    suspend fun explain(card: Card, wrongAnswer: String): String
}
interface ImageGen { suspend fun generate(prompt: String): String }

class MockOcr : OcrEngine {
    override suspend fun read(imageUri: String) = listOf(Word("book", 0, 0, 80, 20), Word("كتاب", 300, 0, 370, 20))
}
class MockLlm : Llm {
    override suspend fun cards(source: String) = listOf(Row("book", "كتاب"))
    override suspend fun explain(card: Card, wrongAnswer: String) =
        "\"$wrongAnswer\" is not \"${card.term}\". It means: ${card.definition}."
}

/** Caches images per prompt and caps new generations. In memory: persist both in data/. */
class GuardedImageGen(private val api: ImageGen, private var budget: Int) : ImageGen {
    private val cache = mutableMapOf<String, String>()
    override suspend fun generate(prompt: String): String {
        val key = prompt.trim().lowercase()
        cache[key]?.let { return it }
        check(budget > 0) { "Image limit reached. Try again later." }
        return api.generate(prompt).also { cache[key] = it; budget-- }
    }
}
