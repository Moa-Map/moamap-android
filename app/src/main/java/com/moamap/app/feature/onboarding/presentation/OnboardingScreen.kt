package com.moamap.app.feature.onboarding.presentation

import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.moamap.app.feature.onboarding.presentation.component.OnboardingBackground

/** 단계에 맞는 온보딩 화면을 보여준다. 첫 화면에서 뒤로 가면 앱을 나간다. */
@Composable
internal fun OnboardingScreen(
    uiState: OnboardingUiState,
    viewModel: OnboardingViewModel,
    modifier: Modifier = Modifier,
) {
    BackHandler(enabled = uiState.step != OnboardingStep.Intro, onBack = viewModel::goBack)

    OnboardingBackground(modifier) {
        when (uiState.step) {
            OnboardingStep.Intro -> IntroScreen(onLoginClick = viewModel::goNext)

            OnboardingStep.PlaceTypeQuestion -> PlaceTypeQuestionScreen(
                selected = uiState.placeTypes,
                canProceed = uiState.canProceed,
                onToggle = viewModel::togglePlaceType,
                onNext = viewModel::goNext,
                onBack = viewModel::goBack,
                onSkip = viewModel::skip,
            )

            OnboardingStep.TasteQuestion -> TasteQuestionScreen(
                selected = uiState.taste,
                canProceed = uiState.canProceed,
                onSelect = viewModel::selectTaste,
                onNext = viewModel::goNext,
                onBack = viewModel::goBack,
                onSkip = viewModel::skip,
            )

            OnboardingStep.CompanionQuestion -> CompanionQuestionScreen(
                selected = uiState.companion,
                canProceed = uiState.canProceed,
                onSelect = viewModel::selectCompanion,
                onNext = viewModel::goNext,
                onBack = viewModel::goBack,
                onSkip = viewModel::skip,
            )

            OnboardingStep.Result -> ResultScreen(
                onNext = viewModel::goNext,
                onBack = viewModel::goBack,
                onSkip = viewModel::skip,
            )

            OnboardingStep.FirstMap -> FirstMapScreen(
                uiState = uiState,
                onMapNameChange = viewModel::changeMapName,
                onTogglePlace = viewModel::togglePlace,
                onInvitesFriendChange = viewModel::setInvitesFriend,
                onCreate = viewModel::goNext,
                onBack = viewModel::goBack,
                onSkip = viewModel::skip,
            )

            OnboardingStep.Finished -> Unit
        }
    }
}
