package com.moamap.app.core.designsystem.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.dp

/**
 * 모서리. 값은 design-system 저장소 v3.0.0 `tokens/primitive/radius.json`.
 * 완전히 둥근 모서리(`full`)는 숫자 대신 `CircleShape` 를 쓴다.
 */
object MoaMapRadius {
    val Radius12 = 12.dp
    val Radius16 = 16.dp
}

/** 배경 흐림. 값은 design-system 저장소 v3.0.0 `tokens/primitive/blur.json`. */
object MoaMapBlur {
    val Blur10 = 10.dp
}

/**
 * 그림자. 값은 design-system 저장소 v3.0.0 `tokens/semantic/shadow.json`.
 * 겹이 여럿이면 토큰에 적힌 순서대로 앞의 것이 위에 온다. 적용은 [moaShadow] 로 한다.
 */
object MoaMapShadow {
    val Default = listOf(Shadow(radius = 4.dp, color = Color(0x0D000000)))
    val Button = listOf(Shadow(radius = 10.dp, color = Color(0x1A000000)))
    val Floating = listOf(
        Shadow(radius = 0.dp, color = Color(0x0A171817), spread = 1.dp),
        Shadow(radius = 30.dp, color = Color(0x24232D37), offset = DpOffset(0.dp, 10.dp)),
    )
}

/** [shape] 안쪽까지 깔린다. 바탕이 비치는 부품은 안쪽을 따로 잘라내야 어두워지지 않는다. */
fun Modifier.moaShadow(shape: Shape, shadows: List<Shadow>): Modifier =
    // 먼저 붙인 것이 아래에 그려진다.
    shadows.asReversed().fold(this) { modifier, shadow -> modifier.dropShadow(shape, shadow) }

@Preview(name = "모서리·그림자", widthDp = 393)
@Composable
private fun EffectBoard() {
    MoaMapTheme {
        Column(
            modifier = Modifier
                .background(MoaMapTheme.colors.backgroundPrimary)
                .padding(horizontal = 20.dp, vertical = 40.dp),
            verticalArrangement = Arrangement.spacedBy(40.dp),
        ) {
            EffectCard("모서리 12 · 그림자 default", MoaMapRadius.Radius12, MoaMapShadow.Default)
            EffectCard("모서리 16 · 그림자 button", MoaMapRadius.Radius16, MoaMapShadow.Button)
            EffectCard("모서리 16 · 그림자 floating", MoaMapRadius.Radius16, MoaMapShadow.Floating)
        }
    }
}

@Composable
private fun EffectCard(title: String, radius: Dp, shadows: List<Shadow>) {
    val shape = RoundedCornerShape(radius)
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(96.dp)
            .moaShadow(shape, shadows)
            .background(MoaMapTheme.colors.textWhite, shape),
        contentAlignment = Alignment.Center,
    ) {
        Text(text = title, style = MoaMapTheme.typography.body1, color = MoaMapTheme.colors.textNormal)
    }
}
