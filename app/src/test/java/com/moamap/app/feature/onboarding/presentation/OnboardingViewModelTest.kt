package com.moamap.app.feature.onboarding.presentation

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class OnboardingViewModelTest {

    private val viewModel = OnboardingViewModel()
    private val state get() = viewModel.uiState.value

    /** 질문에 답하며 첫 지도 만들기까지 간다. */
    private fun goToFirstMap(companion: Companion = Companion.Friend) {
        viewModel.goNext()
        viewModel.togglePlaceType(PlaceType.Cafe)
        viewModel.goNext()
        viewModel.selectTaste(PlaceTaste.Hidden)
        viewModel.goNext()
        viewModel.selectCompanion(companion)
        viewModel.goNext()
        viewModel.goNext()
        assertEquals(OnboardingStep.FirstMap, state.step)
    }

    @Test
    fun `첫 화면에서 시작하고 아무것도 고르지 않은 상태다`() {
        assertEquals(OnboardingStep.Intro, state.step)
        assertTrue(state.placeTypes.isEmpty())
        assertEquals(null, state.taste)
        assertEquals(null, state.companion)
    }

    @Test
    fun `질문 1은 여러 개를 고르고 다시 누르면 빠진다`() {
        viewModel.togglePlaceType(PlaceType.Cafe)
        viewModel.togglePlaceType(PlaceType.Travel)
        assertEquals(setOf(PlaceType.Cafe, PlaceType.Travel), state.placeTypes)

        viewModel.togglePlaceType(PlaceType.Cafe)
        assertEquals(setOf(PlaceType.Travel), state.placeTypes)
    }

    @Test
    fun `질문 2와 3은 마지막에 고른 하나만 남는다`() {
        viewModel.selectTaste(PlaceTaste.Mood)
        viewModel.selectTaste(PlaceTaste.Popular)
        viewModel.selectCompanion(Companion.Friend)
        viewModel.selectCompanion(Companion.Partner)

        assertEquals(PlaceTaste.Popular, state.taste)
        assertEquals(Companion.Partner, state.companion)
    }

    @Test
    fun `질문마다 고른 것이 없으면 다음으로 가지 못한다`() {
        viewModel.goNext()
        val answers = listOf(
            OnboardingStep.PlaceTypeQuestion to { viewModel.togglePlaceType(PlaceType.Cafe) },
            OnboardingStep.TasteQuestion to { viewModel.selectTaste(PlaceTaste.Mood) },
            OnboardingStep.CompanionQuestion to { viewModel.selectCompanion(Companion.Friend) },
        )
        answers.forEach { (step, answer) ->
            assertFalse(state.canProceed)
            viewModel.goNext()
            assertEquals(step, state.step)

            answer()
            assertTrue(state.canProceed)
            viewModel.goNext()
        }
        assertEquals(OnboardingStep.Result, state.step)
    }

    @Test
    fun `뒤로 가면 앞 단계로 가고 고른 답은 남는다`() {
        goToFirstMap()
        val visited = List(5) {
            viewModel.goBack()
            state.step
        }

        assertEquals(OnboardingStep.entries.take(5).reversed(), visited)
        assertEquals(setOf(PlaceType.Cafe), state.placeTypes)
        assertEquals(PlaceTaste.Hidden, state.taste)
        assertEquals(Companion.Friend, state.companion)
    }

    @Test
    fun `첫 화면과 끝난 뒤에는 뒤로 갈 단계가 없다`() {
        viewModel.goBack()
        assertEquals(OnboardingStep.Intro, state.step)

        viewModel.skip()
        viewModel.goBack()
        assertEquals(OnboardingStep.Finished, state.step)
    }

    @Test
    fun `건너뛰면 스위치가 켜져 있어도 팝업 없이 끝난다`() {
        goToFirstMap()
        assertTrue(state.invitesFriend)
        viewModel.skip()

        assertEquals(OnboardingStep.Finished, state.step)
        assertFalse(state.isInvitePopupVisible)
    }

    @Test
    fun `지도 이름이 비었거나 공백뿐이면 만들지 못한다`() {
        goToFirstMap()
        listOf("", "   ", "\n").forEach { name ->
            viewModel.changeMapName(name)
            assertFalse(state.canProceed)
            viewModel.goNext()
            assertEquals(OnboardingStep.FirstMap, state.step)
        }

        viewModel.changeMapName("서촌 카페")
        assertTrue(state.canProceed)
    }

    @Test
    fun `스위치는 혼자면 꺼진 채, 아니면 켜진 채 시작한다`() {
        val initialValues = Companion.entries.associateWith { companion ->
            viewModel.selectCompanion(companion)
            state.invitesFriend
        }

        assertEquals(Companion.entries.associateWith { it != Companion.Alone }, initialValues)
    }

    @Test
    fun `직접 바꾼 스위치는 남고 질문 3의 답을 바꾸면 처음 값으로 돌아간다`() {
        viewModel.selectCompanion(Companion.Friend)
        viewModel.setInvitesFriend(false)
        viewModel.selectCompanion(Companion.Friend)
        assertFalse(state.invitesFriend)

        viewModel.selectCompanion(Companion.Partner)
        assertTrue(state.invitesFriend)
    }

    @Test
    fun `스위치가 켜져 있으면 팝업이 뜨고 나중에 할게요로 닫힌다`() {
        goToFirstMap(Companion.Friend)
        viewModel.changeMapName("서촌 카페")
        viewModel.goNext()
        assertEquals(OnboardingStep.Finished, state.step)
        assertTrue(state.isInvitePopupVisible)

        viewModel.dismissInvitePopup()
        assertFalse(state.isInvitePopupVisible)
    }

    @Test
    fun `스위치가 꺼져 있으면 팝업 없이 끝난다`() {
        goToFirstMap(Companion.Alone)
        viewModel.changeMapName("서촌 카페")
        viewModel.goNext()

        assertEquals(OnboardingStep.Finished, state.step)
        assertFalse(state.isInvitePopupVisible)
    }

    @Test
    fun `추천 장소는 처음에 첫 카드만 담겨 있고 누르면 서로 바뀐다`() {
        val (first, second) = OnboardingSamples.suggestedPlaces.map { place -> place.id }
        assertEquals(setOf(first), state.addedPlaceIds)

        viewModel.togglePlace(second)
        viewModel.togglePlace(first)
        assertEquals(setOf(second), state.addedPlaceIds)
    }
}
