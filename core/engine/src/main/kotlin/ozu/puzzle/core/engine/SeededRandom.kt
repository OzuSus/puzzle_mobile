package ozu.puzzle.core.engine

/**
 * SplitMix64 random numbers.
 *
 * Saved games store only the seed, so the sequence must never change. `kotlin.random.Random` does not promise
 * that between Kotlin versions.
 */
internal class SeededRandom(private var state: Long) {
    fun nextLong(): Long {
        state += -0x61c8864680b583ebL
        var mixed = state
        mixed = (mixed xor (mixed ushr 30)) * -0x40a7b892e31b1a47L
        mixed = (mixed xor (mixed ushr 27)) * -0x6b2fb644ecceee15L
        return mixed xor (mixed ushr 31)
    }

    /** From 0 (included) to 1 (excluded), using the 24 bits that fit into a float. */
    fun nextFloat(): Float = (nextLong() ushr 40) / (1 shl 24).toFloat()

    fun nextFloat(from: Float, until: Float): Float = from + (until - from) * nextFloat()

    fun nextInt(until: Int): Int = (nextFloat() * until).toInt().coerceAtMost(until - 1)

    fun nextBoolean(): Boolean = nextLong() < 0
}
