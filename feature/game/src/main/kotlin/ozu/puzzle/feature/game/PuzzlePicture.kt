package ozu.puzzle.feature.game

import android.content.res.Resources
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import kotlin.math.max

/** A picture that can be played. The library of phase 3 replaces this single test picture. */
internal enum class PuzzlePicture(@param:DrawableRes val image: Int, @param:StringRes val title: Int) {
    MountainLake(R.drawable.nature_mountain_lake_01, R.string.game_picture_mountain_lake)
}

/** Longest side of a picture in memory, see docs/PERFORMANCE.md. */
private const val MAX_SIDE = 2048

/** Reads the picture at the size that is needed, or returns null if it cannot be read. */
internal fun Resources.decodePicture(@DrawableRes image: Int): Bitmap? {
    val options = BitmapFactory.Options().apply { inJustDecodeBounds = true }
    BitmapFactory.decodeResource(this, image, options)
    var sampleSize = 1
    while (max(options.outWidth, options.outHeight) / sampleSize > MAX_SIDE) sampleSize *= 2
    return BitmapFactory.decodeResource(
        this,
        image,
        BitmapFactory.Options().apply {
            inSampleSize = sampleSize
            inScaled = false
        }
    )
}
