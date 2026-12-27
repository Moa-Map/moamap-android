package com.moamap.app.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.moamap.app.feature.onboarding.presentation.InviteFriendDialog
import com.moamap.app.feature.onboarding.presentation.OnboardingScreen
import com.moamap.app.feature.onboarding.presentation.OnboardingStep
import com.moamap.app.feature.onboarding.presentation.OnboardingViewModel

/** 앱의 시작점. 온보딩을 끝내거나 건너뛰면 4탭 화면으로 바뀌고, 뒤로 가도 온보딩으로 돌아가지 않는다. */
@Composable
fun MoaMapApp(onboardingViewModel: OnboardingViewModel = hiltViewModel()) {
    val onboarding by onboardingViewModel.uiState.collectAsStateWithLifecycle()

    if (onboarding.step != OnboardingStep.Finished) {
        OnboardingScreen(uiState = onboarding, viewModel = onboardingViewModel)
        return
    }
    MainTabScreen()
    if (onboarding.isInvitePopupVisible) {
        InviteFriendDialog(onDismiss = onboardingViewModel::dismissInvitePopup)
    }
}
