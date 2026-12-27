package com.moamap.app.core.designsystem.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import org.junit.Assert.assertEquals
import org.junit.Test

/** 기대값은 design-system v3.0.0 `tokens/semantic/typography.json` 에서 옮겼다. */
class TypeTest {

    private fun assertStyle(
        name: String,
        style: TextStyle,
        size: Float,
        weight: FontWeight,
        lineHeight: Float,
        letterSpacing: Float,
    ) {
        assertEquals("$name 크기", size, style.fontSize.value, TOLERANCE)
        assertEquals("$name 굵기", weight, style.fontWeight)
        assertEquals("$name 줄 높이", lineHeight, style.lineHeight.value, TOLERANCE)
        assertEquals("$name 자간", letterSpacing, style.letterSpacing.value, TOLERANCE)
        assertEquals("$name 글꼴", Pretendard, style.fontFamily)
        assertEquals("$name 줄 높이 여백", LineHeightStyle.Trim.None, style.lineHeightStyle?.trim)
    }

    @Test
    fun `글자 스타일 20종이 토큰 값과 같다`() {
        val t = MoaMapTypographyTokens

        assertStyle("display1", t.display1, 32f, FontWeight.Bold, 41.6f, -0.64f)
        assertStyle("display2", t.display2, 28f, FontWeight.Bold, 36.4f, -0.56f)
        assertStyle("title1", t.title1, 24f, FontWeight.Bold, 31.2f, -0.48f)
        assertStyle("title2", t.title2, 20f, FontWeight.Bold, 26f, -0.40f)
        assertStyle("title3", t.title3, 18f, FontWeight.Bold, 23.4f, -0.36f)
        assertStyle("subtitle1", t.subtitle1, 16f, FontWeight.Bold, 20.8f, -0.32f)
        assertStyle("subtitle2", t.subtitle2, 16f, FontWeight.SemiBold, 20.8f, -0.32f)
        assertStyle("subtitle3", t.subtitle3, 15f, FontWeight.SemiBold, 19.5f, -0.30f)
        assertStyle("body1", t.body1, 15f, FontWeight.Medium, 22.5f, -0.30f)
        assertStyle("body2", t.body2, 15f, FontWeight.Normal, 22.5f, -0.30f)
        assertStyle("body3", t.body3, 14f, FontWeight.Medium, 21f, -0.28f)
        assertStyle("body4", t.body4, 14f, FontWeight.Normal, 21f, -0.28f)
        assertStyle("button0", t.button0, 16f, FontWeight.SemiBold, 22.4f, -0.32f)
        assertStyle("button1", t.button1, 16f, FontWeight.Normal, 22.4f, -0.32f)
        assertStyle("button2", t.button2, 14f, FontWeight.SemiBold, 18.2f, 0f)
        assertStyle("button3", t.button3, 14f, FontWeight.Normal, 18.2f, -0.28f)
        assertStyle("button4", t.button4, 12f, FontWeight.Normal, 16.8f, -0.24f)
        assertStyle("caption0", t.caption0, 12f, FontWeight.Medium, 15.6f, -0.24f)
        assertStyle("caption1", t.caption1, 12f, FontWeight.Normal, 15.6f, -0.24f)
        assertStyle("caption2", t.caption2, 11f, FontWeight.Normal, 14.3f, -0.22f)
    }

    private companion object {
        const val TOLERANCE = 0.001f
    }
}
