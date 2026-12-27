package com.moamap.app.feature.onboarding.presentation.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.add
import androidx.compose.foundation.layout.displayCutout
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.moamap.app.R
import com.moamap.app.core.designsystem.component.MoaMapButton
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState

internal val OnboardingHorizontalPadding = 20.dp

private val PaperColor = Color(0xFFE9EBED)

/** 뒤로 버튼이 흐려서 비출 배경. */
internal val LocalOnboardingHazeState = staticCompositionLocalOf { HazeState() }

/** 온보딩 전체에 깔리는 종이 배경. 단계가 바뀌어도 그림을 다시 읽지 않도록 바깥에 한 번만 둔다. */
@Composable
internal fun OnboardingBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit,
) {
    val hazeState = rememberHazeState()
    Box(modifier.fillMaxSize()) {
        Box(
            Modifier
                .matchParentSize()
                .hazeSource(hazeState)
                .background(PaperColor),
        ) {
            Image(
                painter = painterResource(R.drawable.bg_paper),
                contentDescription = null,
                modifier = Modifier.matchParentSize(),
                contentScale = ContentScale.Crop,
                alpha = 0.4f,
            )
        }
        CompositionLocalProvider(LocalOnboardingHazeState provides hazeState) { content() }
    }
}

/** 상태 바 아래 20. 시안의 상단 바가 시작하는 자리다. */
@Composable
internal fun Modifier.onboardingTopPadding(): Modifier =
    windowInsetsPadding(
        WindowInsets.statusBars
            .union(WindowInsets.displayCutout)
            .add(WindowInsets(top = 20.dp))
            .only(WindowInsetsSides.Top),
    )

/** 가로 화면에서 옆에 붙는 내비게이션 버튼 · 카메라 구멍을 피한다. */
@Composable
internal fun Modifier.onboardingSidePadding(): Modifier =
    windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal))

/** 시안은 화면 바닥에서 48 띄운다. 3버튼 내비게이션처럼 바가 높으면 그 위로 20 을 띄운다. */
@Composable
internal fun onboardingBottomInsets(): WindowInsets =
    WindowInsets.navigationBars
        .add(WindowInsets(bottom = 20.dp))
        .union(WindowInsets(bottom = 48.dp))
        .only(WindowInsetsSides.Bottom)

/** 내용은 스크롤되고 아래 큰 버튼은 늘 보이는 화면. */
@Composable
internal fun OnboardingScrollPage(
    buttonText: String,
    onButtonClick: () -> Unit,
    modifier: Modifier = Modifier,
    buttonEnabled: Boolean = true,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier
            .fillMaxSize()
            .onboardingSidePadding(),
    ) {
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .onboardingTopPadding()
                .padding(bottom = 12.dp),
            content = content,
        )
        MoaMapButton(
            text = buttonText,
            onClick = onButtonClick,
            modifier = Modifier
                .windowInsetsPadding(onboardingBottomInsets())
                .padding(horizontal = OnboardingHorizontalPadding),
            fillsWidth = true,
            enabled = buttonEnabled,
        )
    }
}
