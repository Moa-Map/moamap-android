package com.moamap.app.core.designsystem.a11y

/**
 * 접근성 이름 단어장. 화면 낭독기와 자동화 도구가 이 이름으로 요소를 찾는다.
 *
 * - 문구는 여기에만 쓴다. 화면에 직접 쓰지 않는다.
 * - iOS `A11yLabel.swift` 와 키 · 문구를 똑같이 맞춘다. 한쪽을 바꾸면 다른 쪽도 바꾼다.
 * - 보이는 글자가 곧 이름인 버튼은 넣지 않는다. 선택 · 켜짐 같은 상태는 이름 대신 시맨틱으로 알린다.
 */
@Suppress("ConstPropertyName") // iOS 와 키 이름을 같게 둔다.
object A11yLabels {
    const val back = "뒤로가기"
    const val clearText = "입력 지우기"
    const val loginGoogle = "구글로 로그인"
    const val loginKakao = "카카오로 로그인"
    const val mapNameInput = "지도 이름"
    const val inviteToggle = "친구랑 같이 쓰기"
    const val copyInviteLink = "초대 링크 복사"

    fun addPlace(placeName: String) = "$placeName 담기"

    fun removePlace(placeName: String) = "$placeName 담기 취소"

    fun onboardingStep(current: Int, total: Int) = "${total}단계 중 ${current}단계"
}
