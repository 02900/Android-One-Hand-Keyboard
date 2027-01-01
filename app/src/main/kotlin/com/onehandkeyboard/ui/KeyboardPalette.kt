package com.onehandkeyboard.ui

import android.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.core.graphics.ColorUtils
import com.onehandkeyboard.core.design.tokens.DesignTokens
import kotlin.math.roundToInt

/**
 * Colors used by [KeyboardView], resolved once per theme (no allocations while drawing).
 *
 * Letter keys (the 3×3 block) use the primary colors; the control column and the bottom
 * row use the secondary ones.
 */
class KeyboardPalette(
    val root: Int,
    val primaryFill: Int,
    val secondaryFill: Int,
    val primaryText: Int,
    val secondaryText: Int,
    /** The preview bubble inverts the primary key colors so it stands out. */
    val bubbleFill: Int = primaryText,
    val bubbleText: Int = primaryFill,
) {
    val primaryPressed: Int = ColorUtils.blendARGB(primaryFill, primaryText, PRESSED_BLEND)
    val secondaryPressed: Int = ColorUtils.blendARGB(secondaryFill, secondaryText, PRESSED_BLEND)

    /**
     * The same palette with see-through fills ([opacity] from 0 to 1). Labels and the preview
     * bubble stay solid so they remain readable.
     */
    fun withOpacity(opacity: Float): KeyboardPalette {
        if (opacity >= 1f) return this
        return KeyboardPalette(
            root = faded(root, opacity),
            primaryFill = faded(primaryFill, opacity),
            secondaryFill = faded(secondaryFill, opacity),
            primaryText = primaryText,
            secondaryText = secondaryText,
            bubbleFill = bubbleFill,
            bubbleText = bubbleText,
        )
    }

    fun fill(primary: Boolean) = if (primary) primaryFill else secondaryFill

    fun pressed(primary: Boolean) = if (primary) primaryPressed else secondaryPressed

    fun text(primary: Boolean) = if (primary) primaryText else secondaryText

    companion object {
        private const val PRESSED_BLEND = 0.18f

        fun from(tokens: DesignTokens) =
            KeyboardPalette(
                root = tokens.colors.backgroundRoot.toArgb(),
                primaryFill = tokens.colors.backgroundPrimary.toArgb(),
                secondaryFill = tokens.colors.backgroundSecondary.toArgb(),
                primaryText = tokens.colors.contentPrimary.toArgb(),
                secondaryText = tokens.colors.contentSecondary.toArgb(),
            )

        private fun faded(
            color: Int,
            opacity: Float,
        ): Int = ColorUtils.setAlphaComponent(color, (Color.alpha(color) * opacity.coerceIn(0f, 1f)).roundToInt())

        private const val GRID_SIZE = 4
        private const val LETTER_BLOCK_SIZE = 3

        /** Letter block: rows 0–2, columns 0–2. */
        fun isPrimaryCell(cellIndex: Int): Boolean =
            cellIndex / GRID_SIZE < LETTER_BLOCK_SIZE && cellIndex % GRID_SIZE < LETTER_BLOCK_SIZE
    }
}
