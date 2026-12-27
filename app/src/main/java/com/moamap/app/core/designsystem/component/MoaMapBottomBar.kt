package com.moamap.app.core.designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moamap.app.core.designsystem.a11y.a11yLabel
import com.moamap.app.core.designsystem.theme.MoaMapPrimitiveColors
import com.moamap.app.core.designsystem.theme.MoaMapTheme
import com.moamap.app.core.navigation.MainTab
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.rememberHazeState

private val BarShape = CircleShape

/**
 * 화면 아래에 떠 있는 알약 모양 탭 바. 시안은 아이콘만 있어 탭 이름은 TalkBack 으로만 읽는다.
 *
 * @param hazeState 바 뒤로 비칠 화면. 그 화면에 `hazeSource` 를 걸어 둔다.
 */
@Composable
fun MoaMapBottomBar(
    selectedTab: MainTab,
    onTabClick: (MainTab) -> Unit,
    hazeState: HazeState,
    modifier: Modifier = Modifier,
) {
    Box(modifier) {
        Box(
            Modifier
                .matchParentSize()
                .floatingShadow(BarShape),
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .floatingBlur(hazeState, BarShape)
                .padding(4.dp)
                .selectableGroup(),
        ) {
            MainTab.entries.forEach { tab ->
                TabItem(
                    tab = tab,
                    selected = tab == selectedTab,
                    onClick = { onTabClick(tab) },
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun TabItem(
    tab: MainTab,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .height(48.dp)
            .clip(BarShape)
            .background(if (selected) MoaMapPrimitiveColors.Primary950 else Color.Transparent)
            .selectable(selected = selected, role = Role.Tab, onClick = onClick)
            .a11yLabel(tab.title),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = painterResource(tab.iconRes),
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = if (selected) MoaMapTheme.colors.textWhite else MoaMapTheme.colors.textNormal,
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFF7F7F7, widthDp = 393)
@Composable
private fun MoaMapBottomBarPreview() {
    MoaMapTheme {
        MoaMapBottomBar(
            selectedTab = MainTab.Home,
            onTabClick = {},
            hazeState = rememberHazeState(),
            modifier = Modifier.padding(20.dp),
        )
    }
}
