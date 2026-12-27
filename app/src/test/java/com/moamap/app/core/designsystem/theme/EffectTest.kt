package com.moamap.app.core.designsystem.theme

import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp
import org.junit.Assert.assertEquals
import org.junit.Test

/** 기대값은 design-system v3.0.0 토큰에서 옮겼다. */
class EffectTest {

    private fun assertShadow(shadow: Shadow, argb: Long, blur: Dp, spread: Dp = 0.dp, y: Dp = 0.dp) {
        assertEquals("%08X".format(argb), "%08X".format(shadow.color.toArgb()))
        assertEquals(blur, shadow.radius)
        assertEquals(spread, shadow.spread)
        assertEquals(DpOffset(0.dp, y), shadow.offset)
    }

    @Test
    fun `모서리와 흐림이 토큰 값과 같다`() {
        assertEquals(12.dp, MoaMapRadius.Radius12)
        assertEquals(16.dp, MoaMapRadius.Radius16)
        assertEquals(10.dp, MoaMapBlur.Blur10)
    }

    @Test
    fun `한 겹 그림자가 토큰 값과 같다`() {
        assertShadow(MoaMapShadow.Default.single(), 0x0D000000, blur = 4.dp)
        assertShadow(MoaMapShadow.Button.single(), 0x1A000000, blur = 10.dp)
    }

    @Test
    fun `떠 있는 그림자는 테두리와 번짐 두 겹이다`() {
        val (outline, blurred) = MoaMapShadow.Floating

        assertEquals(2, MoaMapShadow.Floating.size)
        assertShadow(outline, 0x0A171817, blur = 0.dp, spread = 1.dp)
        assertShadow(blurred, 0x24232D37, blur = 30.dp, y = 10.dp)
    }
}
