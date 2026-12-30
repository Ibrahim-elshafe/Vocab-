package vocab
import kotlin.math.roundToInt

data class SrsState(val reps: Int = 0, val intervalDays: Int = 0, val ease: Double = 2.5, val dueDay: Long = 0)

/** SM-2. quality: 0..5, below 3 is a lapse. */
fun review(s: SrsState, quality: Int, today: Long): SrsState {
    require(quality in 0..5)
    if (quality < 3) return s.copy(reps = 0, intervalDays = 1, dueDay = today + 1)
    val days = when (s.reps) { 0 -> 1; 1 -> 6; else -> (s.intervalDays * s.ease).roundToInt() }
    val miss = 5 - quality
    val ease = maxOf(1.3, s.ease + 0.1 - miss * (0.08 + miss * 0.02))
    return SrsState(s.reps + 1, days, ease, today + days)
}
