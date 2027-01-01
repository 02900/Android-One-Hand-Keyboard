package com.onehandkeyboard.ui

import android.graphics.Color
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class KeyboardPaletteTest {
    private val palette = KeyboardPalette(Color.BLACK, Color.BLUE, Color.DKGRAY, Color.WHITE, Color.LTGRAY)

    @Test
    fun `full opacity keeps the palette as it is`() {
        assertSame(palette, palette.withOpacity(1f))
    }

    @Test
    fun `lower opacity fades the background and the keys only`() {
        val faded = palette.withOpacity(0.5f)

        assertEquals(128, Color.alpha(faded.root))
        assertEquals(128, Color.alpha(faded.primaryFill))
        assertEquals(128, Color.alpha(faded.secondaryFill))
        assertEquals(Color.WHITE, faded.primaryText)
        assertEquals(Color.LTGRAY, faded.secondaryText)
        // The preview bubble stays solid: its text is the opaque key color.
        assertEquals(Color.WHITE, faded.bubbleFill)
        assertEquals(Color.BLUE, faded.bubbleText)
    }
}
