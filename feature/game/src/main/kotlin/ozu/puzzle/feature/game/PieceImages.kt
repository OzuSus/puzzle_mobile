package ozu.puzzle.feature.game

import android.graphics.Bitmap
import android.graphics.BitmapShader
import android.graphics.BlurMaskFilter
import android.graphics.Canvas
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.RectF
import android.graphics.Shader
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.toArgb
import kotlin.math.ceil
import kotlin.math.floor
import ozu.puzzle.core.designsystem.PuzzleBoardColors
import ozu.puzzle.core.engine.PieceOutline
import ozu.puzzle.core.engine.PuzzleCut

/** A prepared image and the place of its top left corner in the finished picture, in its own pixels. */
internal class PlacedImage(val image: ImageBitmap, val topLeft: Offset)

/**
 * The pieces of one game, cut out once so that drawing a frame only copies images.
 *
 * @property pixelsPerUnit size of a board unit in pixels of [faces]
 * @property shadows one blurred shadow per piece, [SHADOW_SCALE] times smaller than the faces to save memory
 */
internal class PieceImages private constructor(
    val pixelsPerUnit: Float,
    val faces: List<PlacedImage>,
    val shadows: List<PlacedImage>
) {
    companion object {
        /** Shadows are blurred, so a quarter of the resolution looks the same. */
        const val SHADOW_SCALE = 4

        // In board units.
        private const val EDGE_WIDTH = 1.6f
        private const val SHADOW_BLUR = 5f

        /** Takes a while. Call it outside the main thread. */
        fun cut(picture: Bitmap, cut: PuzzleCut): PieceImages {
            val pixelsPerUnit = picture.width / cut.layout.pictureWidth
            val outlines = List(cut.layout.grid.pieceCount, cut::outlineOf)
            val facePainter = FacePainter(picture, pixelsPerUnit)
            val shadowPainter = ShadowPainter(pixelsPerUnit / SHADOW_SCALE)
            return PieceImages(pixelsPerUnit, outlines.map(facePainter::paint), outlines.map(shadowPainter::paint))
        }

        private class FacePainter(picture: Bitmap, private val scale: Float) {
            private val shader = BitmapShader(picture, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP)
            private val fill = Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG).also { it.shader = shader }
            private val edge =
                Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    style = Paint.Style.STROKE
                    strokeWidth = EDGE_WIDTH * scale
                    // Keeps the line inside the piece.
                    xfermode = PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP)
                }

            fun paint(outline: PieceOutline): PlacedImage =
                paintImage(outline.toPath(scale), margin = 1f, Bitmap.Config.ARGB_8888) { path, left, top ->
                    shader.setLocalMatrix(Matrix().apply { setTranslate(-left, -top) })
                    drawPath(path, fill)
                    val shift = EDGE_WIDTH * scale / 2
                    drawEdge(path, shift, PuzzleBoardColors.pieceHighlight.toArgb())
                    drawEdge(path, -shift, PuzzleBoardColors.pieceShade.toArgb())
                }

            private fun Canvas.drawEdge(path: Path, shift: Float, color: Int) {
                edge.color = color
                save()
                translate(shift, shift)
                drawPath(path, edge)
                restore()
            }
        }

        private class ShadowPainter(private val scale: Float) {
            private val blur = SHADOW_BLUR * scale
            private val paint =
                Paint(Paint.ANTI_ALIAS_FLAG).apply { maskFilter = BlurMaskFilter(blur, BlurMaskFilter.Blur.NORMAL) }

            fun paint(outline: PieceOutline): PlacedImage =
                paintImage(outline.toPath(scale), margin = blur * 2, Bitmap.Config.ALPHA_8) { path, _, _ ->
                    drawPath(path, paint)
                }
        }

        /** Whole pixels for the corner keep the images of joined pieces exactly aligned. */
        private fun paintImage(
            path: Path,
            margin: Float,
            config: Bitmap.Config,
            paint: Canvas.(path: Path, left: Float, top: Float) -> Unit
        ): PlacedImage {
            val bounds = RectF()
            @Suppress("DEPRECATION") // The parameter is unused, but the replacement needs API 36.
            path.computeBounds(bounds, true)
            val left = floor(bounds.left - margin)
            val top = floor(bounds.top - margin)
            val bitmap =
                Bitmap.createBitmap(
                    ceil(bounds.right + margin - left).toInt(),
                    ceil(bounds.bottom + margin - top).toInt(),
                    config
                )
            path.offset(-left, -top)
            Canvas(bitmap).paint(path, left, top)
            // Smaller versions avoid flickering edges when the board is zoomed out.
            bitmap.setHasMipMap(true)
            return PlacedImage(bitmap.asImageBitmap(), Offset(left, top))
        }

        private fun PieceOutline.toPath(scale: Float): Path {
            val path = Path()
            path.moveTo(start.x * scale, start.y * scale)
            for (curve in curves) {
                path.cubicTo(
                    curve.control1.x * scale,
                    curve.control1.y * scale,
                    curve.control2.x * scale,
                    curve.control2.y * scale,
                    curve.end.x * scale,
                    curve.end.y * scale
                )
            }
            path.close()
            return path
        }
    }
}
