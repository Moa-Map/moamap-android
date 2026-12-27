package com.moamap.app.feature.onboarding.presentation

/** 온보딩 단계. 적은 순서대로 나아간다. */
enum class OnboardingStep {
    Intro,
    PlaceTypeQuestion,
    TasteQuestion,
    CompanionQuestion,
    Result,
    FirstMap,

    /** 끝내거나 건너뛰었다. 4탭 화면을 보여주고 온보딩으로 돌아가지 않는다. */
    Finished,
}

enum class PlaceType(val label: String) {
    Cafe("카페"),
    Restaurant("맛집"),
    Culture("전시 · 문화 공간"),
    Travel("여행지 · 휴양지"),
    Nature("자연 · 산책 명소"),
    Shopping("쇼핑 · 편집숍"),
    Other("그 외"),
}

enum class PlaceTaste(val label: String) {
    Mood("분위기가 좋은 곳"),
    Experience("특별한 경험을 할 수 있는 곳"),
    Popular("요즘 인기 있는 핫플"),
    Hidden("아는 사람만 아는 숨은 장소"),
    Comfortable("오래 머물고 싶은 편안한 곳"),
}

enum class Companion(val label: String) {
    Alone("혼자"),
    Friend("친구"),
    Partner("연인"),
    Other("기타"),
}

data class OnboardingUiState(
    val step: OnboardingStep = OnboardingStep.Intro,
    val placeTypes: Set<PlaceType> = emptySet(),
    val taste: PlaceTaste? = null,
    val companion: Companion? = null,
    val mapName: String = "",
    val addedPlaceIds: Set<Int> = OnboardingSamples.initiallyAddedPlaceIds,
    /** 스위치를 직접 눌러 정한 값. 누르기 전에는 null 이고 질문 3 의 답을 따른다. */
    val invitesFriendOverride: Boolean? = null,
    val isInvitePopupVisible: Boolean = false,
) {
    val invitesFriend: Boolean
        get() = invitesFriendOverride ?: (companion != Companion.Alone)

    /** 지금 단계의 아래 버튼을 누를 수 있는지. */
    val canProceed: Boolean
        get() = when (step) {
            OnboardingStep.PlaceTypeQuestion -> placeTypes.isNotEmpty()
            OnboardingStep.TasteQuestion -> taste != null
            OnboardingStep.CompanionQuestion -> companion != null
            OnboardingStep.FirstMap -> mapName.isNotBlank()
            OnboardingStep.Intro, OnboardingStep.Result -> true
            OnboardingStep.Finished -> false
        }
}
