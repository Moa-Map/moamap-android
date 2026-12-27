package com.moamap.app.core.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.add
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.tappableElement
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.moamap.app.core.designsystem.component.MoaMapBottomBar
import com.moamap.app.core.designsystem.theme.MoaMapTheme
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState

/** 새 앱의 뼈대. 탭 내용이 만들어지면 [ComingSoonScreen] 자리를 바꾼다. */
@Composable
fun MainTabScreen(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val selectedTab = MainTab.entries.find { tab -> tab.route == currentRoute } ?: MainTab.Home
    val hazeState = rememberHazeState()

    Box(modifier.fillMaxSize()) {
        NavHost(
            navController = navController,
            startDestination = MainTab.Home.route,
            modifier = Modifier
                .fillMaxSize()
                .hazeSource(hazeState),
            enterTransition = { EnterTransition.None },
            exitTransition = { ExitTransition.None },
        ) {
            MainTab.entries.forEach { tab ->
                composable(tab.route) { ComingSoonScreen(title = tab.title) }
            }
        }
        MoaMapBottomBar(
            selectedTab = selectedTab,
            onTabClick = navController::navigateToTab,
            hazeState = hazeState,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .windowInsetsPadding(bottomBarInsets())
                .padding(horizontal = 20.dp),
        )
    }
}

/**
 * 시안은 화면 맨 아래에서 20 띄운다. 제스처 바는 얇아서 그 20 안에 두되 겹치지 않을 만큼만 올리고,
 * 3버튼은 버튼(`tappableElement`) 위로 20 을 띄운다. 가로 화면에서 옆에 붙는 버튼 · 카메라 구멍도 피한다.
 */
@Composable
private fun bottomBarInsets(): WindowInsets =
    WindowInsets.navigationBars
        .union(WindowInsets.tappableElement.add(WindowInsets(bottom = 20.dp)))
        .only(WindowInsetsSides.Bottom)
        .union(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal))

/** 떠나는 탭의 상태를 저장하고 가는 탭의 상태를 되살린다. 뒤로 가기는 홈 탭을 거쳐 앱을 나간다. */
private fun NavHostController.navigateToTab(tab: MainTab) {
    navigate(tab.route) {
        popUpTo(MainTab.Home.route) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
private fun ComingSoonScreen(title: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MoaMapTheme.colors.backgroundPrimary),
        verticalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = title,
            style = MoaMapTheme.typography.title2,
            color = MoaMapTheme.colors.textNormal,
        )
        Text(
            text = "준비 중이에요",
            style = MoaMapTheme.typography.body2,
            color = MoaMapTheme.colors.textAssistive,
        )
    }
}

@Preview(widthDp = 393, heightDp = 852)
@Composable
private fun MainTabScreenPreview() {
    MoaMapTheme {
        MainTabScreen()
    }
}
