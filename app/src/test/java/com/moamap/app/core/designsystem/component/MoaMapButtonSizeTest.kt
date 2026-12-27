package com.moamap.app.core.designsystem.component

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.moamap.app.core.designsystem.theme.MoaMapTypographyTokens
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MoaMapButtonSizeTest {

    private val typography = MoaMapTypographyTokens

    private fun assertSize(size: MoaMapButtonSize, height: Dp, textStyle: TextStyle, padding: Dp, icon: Dp) {
        assertEquals("$size 높이", height, size.height)
        assertEquals("$size 글자", textStyle, size.textStyle(typography))
        assertEquals("$size 좌우 여백", padding, size.horizontalPadding)
        assertEquals("$size 아이콘", icon, size.iconSize)
    }

    @Test
    fun `크기 4종이 시안 값과 같다`() {
        assertSize(MoaMapButtonSize.Large, 54.dp, typography.button0, padding = 16.dp, icon = 24.dp)
        assertSize(MoaMapButtonSize.Medium, 44.dp, typography.button1, padding = 16.dp, icon = 24.dp)
        assertSize(MoaMapButtonSize.Small, 36.dp, typography.button2, padding = 16.dp, icon = 24.dp)
        assertSize(MoaMapButtonSize.XSmall, 24.dp, typography.button4, padding = 8.dp, icon = 20.dp)
    }

    /** 높이는 최소 높이라, 내용이 더 크면 버튼이 시안보다 커진다. */
    @Test
    fun `기본 글자 크기에서 글자와 아이콘이 버튼 높이를 넘지 않는다`() {
        MoaMapButtonSize.entries.forEach { size ->
            assertTrue("$size 글자", size.textStyle(typography).lineHeight.value <= size.height.value)
            assertTrue("$size 아이콘", size.iconSize <= size.height)
        }
    }
}
