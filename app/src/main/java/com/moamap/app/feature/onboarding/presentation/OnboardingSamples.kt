package com.moamap.app.feature.onboarding.presentation

/** 추천 장소 하나. 예시는 이름이 모두 같아 [id] 로 구분한다. */
data class SuggestedPlace(
    val id: Int,
    val name: String,
    val tags: List<String>,
)

/** 서버를 붙이기 전까지 쓰는 시안의 예시 값. 고른 답과 상관없이 고정이다. */
object OnboardingSamples {
    const val RESULT_BADGE = "친구랑 · 숨은 곳 수집가"
    const val RESULT_TITLE = "모아 님은\n숨은 카페 수집가에요"
    const val RESULT_CARD_DESCRIPTION = "친구랑 갈 카페 지도, 바로 만들어볼까요?"
    const val RESULT_MAP_NAME = "숨은 카페 모음"
    const val RESULT_COMPANION = "친구 초대 링크"
    const val RESULT_PLACES = "카페 추천 3곳"

    const val SUGGESTION_REASON = "숨은 카페 취향으로 골랐어요"
    val suggestedPlaces = List(3) { index ->
        SuggestedPlace(id = index, name = "을지로 한약방 커피", tags = listOf("로스터리", "중구"))
    }
    val initiallyAddedPlaceIds = setOf(suggestedPlaces.first().id)

    const val INVITE_TITLE = "분위기 좋은 카페 모음을 만들었어요!"
    const val INVITE_LINK = "moamap.app/i/xcnx32"
}
