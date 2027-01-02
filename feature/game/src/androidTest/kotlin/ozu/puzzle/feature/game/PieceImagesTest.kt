package ozu.puzzle.feature.game

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import kotlin.math.abs
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import ozu.puzzle.core.engine.PuzzleCut
import ozu.puzzle.core.engine.PuzzleLayout

@RunWith(AndroidJUnit4::class)
class PieceImagesTest {
    private val resources = InstrumentationRegistry.getInstrumentation().targetContext.resources

    @Test
    fun piecesAtTheirHomeShowThePictureAgain() {
        val picture = Bitmap.createBitmap(600, 400, Bitmap.Config.ARGB_8888)
        Canvas(picture).apply {
            drawColor(Color.rgb(200, 120, 40))
            drawRect(0f, 0f, 300f, 400f, Paint().apply { color = Color.rgb(40, 120, 200) })
        }
        val cut = PuzzleCut(PuzzleLayout.forImage(600, 400, targetPieces = 24), seed = 1)

        val pieces = PieceImages.cut(picture, cut)
        val joined = Bitmap.createBitmap(600, 400, Bitmap.Config.ARGB_8888)
        Canvas(joined).apply {
            pieces.faces.forEach { drawBitmap(it.image.asAndroidBitmap(), it.topLeft.x, it.topLeft.y, null) }
        }

        assertEquals(24, pieces.faces.size)
        assertEquals(24, pieces.shadows.size)
        // The middle of every piece is free of edge lines.
        for (row in 0 until 4) {
            for (column in 0 until 6) {
                val x = column * 100 + 50
                val y = row * 100 + 50
                assertEquals("Piece at $row, $column", picture.getPixel(x, y), joined.getPixel(x, y))
            }
        }
        // No holes between joined pieces.
        for (y in 1 until 399) {
            for (x in 1 until 599) assertTrue("Hole at $x, $y", Color.alpha(joined.getPixel(x, y)) > 150)
        }
    }

    @Test
    fun testPictureHasTheSizeRequiredByTheGuide() {
        val picture = checkNotNull(resources.decodePicture(PuzzlePicture.MountainLake.image))

        assertEquals(2048, picture.width)
        assertTrue(abs(picture.width / picture.height.toFloat() - 1.5f) < 0.01f)
    }
}
