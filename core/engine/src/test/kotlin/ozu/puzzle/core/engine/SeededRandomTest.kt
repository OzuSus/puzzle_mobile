package ozu.puzzle.core.engine

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SeededRandomTest {
    @Test
    fun `sequence matches the published SplitMix64 values`() {
        val random = SeededRandom(1234567)

        // Reference output of SplitMix64. If this changes, saved games are cut differently.
        assertEquals(6457827717110365317, random.nextLong())
        assertEquals(3203168211198807973, random.nextLong())
    }

    @Test
    fun `numbers stay in the requested range`() {
        val random = SeededRandom(1)

        repeat(10_000) {
            assertTrue(random.nextFloat() in 0f..<1f)
            assertTrue(random.nextFloat(2f, 3f) in 2f..3f)
            assertTrue(random.nextInt(6) in 0..5)
        }
    }
}
