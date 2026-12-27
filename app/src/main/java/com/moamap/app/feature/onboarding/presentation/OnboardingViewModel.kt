package com.moamap.app.feature.onboarding.presentation

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

/** 온보딩의 단계와 고른 답. 봤는지는 저장하지 않아 앱을 새로 켜면 첫 화면부터 시작한다. */
@HiltViewModel
class OnboardingViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(OnboardingUiState())
    val uiState: StateFlow<OnboardingUiState> = _uiState.asStateFlow()

    /** 다음 단계로 간다. 첫 지도 만들기에서는 온보딩을 끝내고, 친구와 같이 쓰면 초대 팝업을 띄운다. */
    fun goNext() = _uiState.update { state ->
        if (!state.canProceed) return@update state
        state.copy(
            step = OnboardingStep.entries[state.step.ordinal + 1],
            isInvitePopupVisible = state.step == OnboardingStep.FirstMap && state.invitesFriend,
        )
    }

    fun goBack() = _uiState.update { state ->
        when (state.step) {
            OnboardingStep.Intro, OnboardingStep.Finished -> state
            else -> state.copy(step = OnboardingStep.entries[state.step.ordinal - 1])
        }
    }

    fun skip() = _uiState.update { state -> state.copy(step = OnboardingStep.Finished) }

    fun togglePlaceType(placeType: PlaceType) = _uiState.update { state ->
        state.copy(placeTypes = state.placeTypes.toggle(placeType))
    }

    fun selectTaste(taste: PlaceTaste) = _uiState.update { state -> state.copy(taste = taste) }

    /** 답을 바꾸면 스위치도 새 답에 맞춘 처음 값으로 돌아간다. */
    fun selectCompanion(companion: Companion) = _uiState.update { state ->
        if (state.companion == companion) return@update state
        state.copy(companion = companion, invitesFriendOverride = null)
    }

    fun changeMapName(name: String) = _uiState.update { state -> state.copy(mapName = name) }

    fun togglePlace(placeId: Int) = _uiState.update { state ->
        state.copy(addedPlaceIds = state.addedPlaceIds.toggle(placeId))
    }

    fun setInvitesFriend(invites: Boolean) = _uiState.update { state ->
        state.copy(invitesFriendOverride = invites)
    }

    fun dismissInvitePopup() = _uiState.update { state -> state.copy(isInvitePopupVisible = false) }

    private fun <T> Set<T>.toggle(item: T): Set<T> = if (item in this) this - item else this + item
}
