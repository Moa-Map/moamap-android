package com.moamap.app.core.designsystem.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.moamap.app.R
import com.moamap.app.core.designsystem.a11y.a11yVisibleText
import com.moamap.app.core.designsystem.theme.MoaMapPrimitiveColors
import com.moamap.app.core.designsystem.theme.MoaMapShadow
import com.moamap.app.core.designsystem.theme.MoaMapTheme
import com.moamap.app.core.designsystem.theme.MoaMapTypography
import com.moamap.app.core.designsystem.theme.moaShadow

enum class MoaMapButtonSize(
    internal val height: Dp,
    internal val horizontalPadding: Dp,
    internal val iconSize: Dp,
    internal val textStyle: (MoaMapTypography) -> TextStyle,
) {
    Large(54.dp, 16.dp, 24.dp, { typography -> typography.button0 }),
    Medium(44.dp, 16.dp, 24.dp, { typography -> typography.button1 }),
    Small(36.dp, 16.dp, 24.dp, { typography -> typography.button2 }),
    XSmall(24.dp, 8.dp, 20.dp, { typography -> typography.button4 }),
}

/**
 * 알약 모양 공용 버튼. 시안에 눌린 모양이 없어 눌러도 그대로다.
 *
 * 작은 버튼도 눌리는 영역은 48 이다. Compose 가 48 보다 작은 `clickable` 의 터치 영역만 넓혀 주고 자리는 보이는
 * 크기만큼만 차지한다. Material 버튼이나 `minimumInteractiveComponentSize` 로 바꾸면 자리까지 48 로 커진다.
 *
 * @param iconRes 글자 왼쪽 아이콘. 글자가 이미 버튼을 설명하므로 TalkBack 은 읽지 않는다.
 * @param fillsWidth 켜면 글자 길이 대신 주어진 폭을 채운다.
 */
@Composable
fun MoaMapButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    @DrawableRes iconRes: Int? = null,
    size: MoaMapButtonSize = MoaMapButtonSize.Large,
    fillsWidth: Boolean = false,
    enabled: Boolean = true,
) {
    val contentColor = MoaMapTheme.colors.textWhite
    Row(
        modifier = modifier
            .then(if (fillsWidth) Modifier.fillMaxWidth() else Modifier)
            .then(if (enabled) Modifier.moaShadow(CircleShape, MoaMapShadow.Button) else Modifier)
            .background(
                color = if (enabled) MoaMapPrimitiveColors.Primary950 else MoaMapPrimitiveColors.Primary250,
                shape = CircleShape,
            )
            .clickable(enabled = enabled, role = Role.Button, onClick = onClick)
            .a11yVisibleText(text)
            // 글자 크기를 키운 사용자에게서 글자가 잘리지 않도록 최소 높이로 둔다.
            .heightIn(min = size.height)
            .padding(horizontal = size.horizontalPadding),
        horizontalArrangement = Arrangement.spacedBy(4.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (iconRes != null) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = null,
                modifier = Modifier.size(size.iconSize),
                tint = contentColor,
            )
        }
        Text(
            text = text,
            style = size.textStyle(MoaMapTheme.typography),
            color = contentColor,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

@Preview(name = "버튼", showBackground = true, backgroundColor = 0xFFFFFFFF, widthDp = 393)
@Preview(name = "버튼 · 글자 2배", showBackground = true, backgroundColor = 0xFFFFFFFF, widthDp = 393, fontScale = 2f)
@Composable
private fun MoaMapButtonPreview() {
    MoaMapTheme {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            MoaMapButtonSize.entries.forEach { size ->
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    MoaMapButton("버튼", onClick = {}, size = size)
                    MoaMapButton("버튼", onClick = {}, size = size, iconRes = R.drawable.ic_add)
                    MoaMapButton("버튼", onClick = {}, size = size, iconRes = R.drawable.ic_add, enabled = false)
                }
            }
            MoaMapButton("폭을 채운 버튼", onClick = {}, fillsWidth = true)
            MoaMapButton("폭을 채운 버튼", onClick = {}, fillsWidth = true, enabled = false)
        }
    }
}
