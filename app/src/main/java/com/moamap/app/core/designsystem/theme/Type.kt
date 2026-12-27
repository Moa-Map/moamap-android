package com.moamap.app.core.designsystem.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.unit.sp
import com.moamap.app.R

internal val Pretendard = FontFamily(
    Font(R.font.pretendard_regular, FontWeight.Normal),
    Font(R.font.pretendard_medium, FontWeight.Medium),
    Font(R.font.pretendard_semibold, FontWeight.SemiBold),
    Font(R.font.pretendard_bold, FontWeight.Bold),
)

/** 글자 스타일 20종. 값은 design-system 저장소 v3.0.0 `tokens/semantic/typography.json`. 전부 Pretendard 다. */
@Immutable
data class MoaMapTypography(
    val display1: TextStyle,
    val display2: TextStyle,
    val title1: TextStyle,
    val title2: TextStyle,
    val title3: TextStyle,
    val subtitle1: TextStyle,
    val subtitle2: TextStyle,
    val subtitle3: TextStyle,
    val body1: TextStyle,
    val body2: TextStyle,
    val body3: TextStyle,
    val body4: TextStyle,
    val button0: TextStyle,
    val button1: TextStyle,
    val button2: TextStyle,
    val button3: TextStyle,
    val button4: TextStyle,
    val caption0: TextStyle,
    val caption1: TextStyle,
    val caption2: TextStyle,
)

/**
 * 자간은 토큰의 px 값을 그대로 쓴다(대부분 글자 크기의 -2%).
 *
 * Compose 는 기본으로 첫 줄 위와 마지막 줄 아래의 줄 높이 여백을 잘라낸다. 시안은 한 줄짜리 글자도 줄 높이만큼
 * 자리를 차지하므로 자르지 않고 위아래에 반씩 나눈다.
 */
private fun pretendard(
    size: Int,
    weight: FontWeight,
    lineHeightRatio: Double,
    letterSpacing: Double,
) = TextStyle(
    fontFamily = Pretendard,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = (size * lineHeightRatio).sp,
    letterSpacing = letterSpacing.sp,
    lineHeightStyle = LineHeightStyle(
        alignment = LineHeightStyle.Alignment.Center,
        trim = LineHeightStyle.Trim.None,
    ),
)

internal val MoaMapTypographyTokens = MoaMapTypography(
    display1 = pretendard(32, FontWeight.Bold, 1.3, -0.64),
    display2 = pretendard(28, FontWeight.Bold, 1.3, -0.56),
    title1 = pretendard(24, FontWeight.Bold, 1.3, -0.48),
    title2 = pretendard(20, FontWeight.Bold, 1.3, -0.40),
    title3 = pretendard(18, FontWeight.Bold, 1.3, -0.36),
    subtitle1 = pretendard(16, FontWeight.Bold, 1.3, -0.32),
    subtitle2 = pretendard(16, FontWeight.SemiBold, 1.3, -0.32),
    subtitle3 = pretendard(15, FontWeight.SemiBold, 1.3, -0.30),
    body1 = pretendard(15, FontWeight.Medium, 1.5, -0.30),
    body2 = pretendard(15, FontWeight.Normal, 1.5, -0.30),
    body3 = pretendard(14, FontWeight.Medium, 1.5, -0.28),
    body4 = pretendard(14, FontWeight.Normal, 1.5, -0.28),
    button0 = pretendard(16, FontWeight.SemiBold, 1.4, -0.32),
    button1 = pretendard(16, FontWeight.Normal, 1.4, -0.32),
    button2 = pretendard(14, FontWeight.SemiBold, 1.3, 0.0),
    button3 = pretendard(14, FontWeight.Normal, 1.3, -0.28),
    button4 = pretendard(12, FontWeight.Normal, 1.4, -0.24),
    caption0 = pretendard(12, FontWeight.Medium, 1.3, -0.24),
    caption1 = pretendard(12, FontWeight.Normal, 1.3, -0.24),
    caption2 = pretendard(11, FontWeight.Normal, 1.3, -0.22),
)
