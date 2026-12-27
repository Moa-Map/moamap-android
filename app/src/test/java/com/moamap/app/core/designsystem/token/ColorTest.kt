package com.moamap.app.core.designsystem.token

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import org.junit.Assert.assertEquals
import org.junit.Test

/** 기대값은 design-system v3.0.0 토큰에서 옮겼다. 원색 이름을 거치지 않고 최종 색을 본다. */
class ColorTest {

    private fun assertColor(expected: Long, actual: Color) =
        assertEquals("%08X".format(expected), "%08X".format(actual.toArgb()))

    @Test
    fun `의미 색이 토큰 값과 같다`() {
        val colors = MoaMapLightColors

        assertColor(0xFF0C0D0D, colors.textNormal)
        assertColor(0xFF3D4043, colors.textAlternative)
        assertColor(0xFF6D7378, colors.textAssistive)
        assertColor(0xFFBCBFC2, colors.textDisable)
        assertColor(0xFFFFFFFF, colors.textWhite)
        assertColor(0xFFF7F7F7, colors.backgroundPrimary)
        assertColor(0xFFEBEDF0, colors.backgroundSecondary)
        assertColor(0xFFF33326, colors.statusError)
        assertColor(0xFFFA9538, colors.statusCaution)
        assertColor(0xFF3DC061, colors.statusSuccess)
        assertColor(0xFFF2F2F3, colors.lineNormal)
        assertColor(0xFFE4E5E7, colors.lineAlternative)
    }

    @Test
    fun `비치는 색은 토큰의 투명도를 지킨다`() {
        assertColor(0x33000000, MoaMapLightColors.backgroundDim)
        assertColor(0x66FFFFFF, MoaMapLightColors.backgroundFloating)
    }
}
