package ozu.puzzle.feature.game

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import org.junit.Assert.assertEquals
import org.junit.Test
import ozu.puzzle.core.engine.BoardSize

class BoardCameraTest {
    @Test
    fun `whole board fits and is centred on a tall screen`() {
        val camera = BoardCamera.fit(BoardSize(1000f, 1000f), Size(500f, 900f))

        assertEquals(BoardCamera(scale = 0.5f, offset = Offset(0f, 200f)), camera)
    }

    @Test
    fun `whole board fits and is centred on a wide screen`() {
        val camera = BoardCamera.fit(BoardSize(1000f, 1000f), Size(900f, 500f))

        assertEquals(BoardCamera(scale = 0.5f, offset = Offset(200f, 0f)), camera)
    }
}
