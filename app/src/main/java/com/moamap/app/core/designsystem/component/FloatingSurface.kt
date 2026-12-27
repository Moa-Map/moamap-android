package com.moamap.app.core.designsystem.component

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.addOutline
import androidx.compose.ui.graphics.drawscope.clipPath
import com.moamap.app.core.designsystem.theme.MoaMapBlur
import com.moamap.app.core.designsystem.theme.MoaMapShadow
import com.moamap.app.core.designsystem.theme.MoaMapTheme
import com.moamap.app.core.designsystem.theme.moaShadow
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.HazeTint
import dev.chrisbanes.haze.hazeEffect

/** 화면 위에 떠 있는 부품의 바탕. [hazeState] 가 가리키는 화면을 흐려서 비춘다. */
@Composable
internal fun Modifier.floatingBlur(hazeState: HazeState, shape: Shape): Modifier {
    val color = MoaMapTheme.colors.backgroundFloating
    return this
        .clip(shape)
        .hazeEffect(
            state = hazeState,
            style = HazeStyle(
                tint = HazeTint(color),
                blurRadius = MoaMapBlur.Blur10,
                // 시안에 없는 노이즈는 끈다.
                noiseFactor = 0f,
                fallbackTint = HazeTint(color),
            ),
        ) {
            // Haze 는 안드로이드 12 미만에서 흐림을 끈다. 그러면 밑의 글자가 아이콘과 겹쳐 보인다.
            blurEnabled = true
        }
}

/**
 * 떠 있는 부품은 바탕이 비쳐 보이므로 [MoaMapShadow.Floating] 을 [shape] 바깥에만 남긴다.
 * 안쪽까지 깔리면 부품이 어두워진다. 내용을 잘라내므로 부품과 같은 크기의 빈 상자에 건다.
 */
internal fun Modifier.floatingShadow(shape: Shape): Modifier = this
    .drawWithCache {
        val inside = Path().apply { addOutline(shape.createOutline(size, layoutDirection, this@drawWithCache)) }
        onDrawWithContent {
            clipPath(inside, ClipOp.Difference) { this@onDrawWithContent.drawContent() }
        }
    }
    .moaShadow(shape, MoaMapShadow.Floating)
