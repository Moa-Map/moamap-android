package com.moamap.app.feature.onboarding.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.DragInteraction
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.add
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moamap.app.R
import com.moamap.app.core.designsystem.a11y.A11yLabels
import com.moamap.app.core.designsystem.a11y.a11yLabel
import com.moamap.app.core.designsystem.component.MoaMapButton
import com.moamap.app.core.designsystem.theme.MoaMapPrimitiveColors
import com.moamap.app.core.designsystem.theme.MoaMapRadius
import com.moamap.app.core.designsystem.theme.MoaMapTheme
import com.moamap.app.core.designsystem.theme.moaShadow
import com.moamap.app.feature.onboarding.presentation.component.OnboardingBackground
import com.moamap.app.feature.onboarding.presentation.component.OnboardingHorizontalPadding
import com.moamap.app.feature.onboarding.presentation.component.OnboardingSwitch
import com.moamap.app.feature.onboarding.presentation.component.OnboardingTextField
import com.moamap.app.feature.onboarding.presentation.component.OnboardingTopBar
import com.moamap.app.feature.onboarding.presentation.component.onboardingBottomInsets
import com.moamap.app.feature.onboarding.presentation.component.onboardingSidePadding
import com.moamap.app.feature.onboarding.presentation.component.onboardingTopPadding

/** 검정 4%, 번짐 8. 그림자 토큰에 없는 값이다. */
private val PlaceCardShadow = listOf(Shadow(radius = 8.dp, color = Color(0x0A000000)))

@Composable
internal fun FirstMapScreen(
    uiState: OnboardingUiState,
    onMapNameChange: (String) -> Unit,
    onTogglePlace: (Int) -> Unit,
    onInvitesFriendChange: (Boolean) -> Unit,
    onCreate: () -> Unit,
    onBack: () -> Unit,
    onSkip: () -> Unit,
) {
    val focusManager = LocalFocusManager.current
    val scrollState = rememberScrollState()
    // 키보드가 올라올 때 입력칸을 보이게 하는 자동 스크롤에는 반응하지 않고, 손가락으로 끌 때만 키보드를 내린다.
    LaunchedEffect(scrollState) {
        scrollState.interactionSource.interactions.collect { interaction ->
            if (interaction is DragInteraction.Start) focusManager.clearFocus()
        }
    }
    Column(
        Modifier
            .fillMaxSize()
            .pointerInput(Unit) { detectTapGestures { focusManager.clearFocus() } },
    ) {
        Column(
            Modifier
                .weight(1f)
                .onboardingSidePadding()
                .onboardingTopPadding(),
        ) {
            OnboardingTopBar(onBack = onBack, onSkip = onSkip)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
                    .padding(horizontal = OnboardingHorizontalPadding)
                    .padding(top = 12.dp, bottom = 20.dp),
            ) {
                Text(
                    text = "첫 지도를 만들어요",
                    modifier = Modifier.semantics { heading() },
                    style = MoaMapTheme.typography.title1,
                    color = MoaMapTheme.colors.textNormal,
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "이름이랑 처음 담을 장소를 준비해뒀어요.",
                    style = MoaMapTheme.typography.subtitle2,
                    color = MoaMapTheme.colors.textAssistive,
                )
                Spacer(Modifier.height(27.dp))

                SectionTitle("지도 이름")
                Spacer(Modifier.height(12.dp))
                OnboardingTextField(
                    value = uiState.mapName,
                    onValueChange = onMapNameChange,
                    placeholder = "예) 서촌 카페 지도",
                    label = A11yLabels.mapNameInput,
                )
                Spacer(Modifier.height(20.dp))

                SectionTitle("이런 곳부터 담아볼까요?")
                Spacer(Modifier.height(2.dp))
                Text(
                    text = OnboardingSamples.SUGGESTION_REASON,
                    style = MoaMapTheme.typography.body1,
                    color = MoaMapTheme.colors.textAssistive,
                )
                Spacer(Modifier.height(12.dp))
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OnboardingSamples.suggestedPlaces.forEach { place ->
                        SuggestedPlaceCard(
                            place = place,
                            added = place.id in uiState.addedPlaceIds,
                            onToggle = { onTogglePlace(place.id) },
                        )
                    }
                }
                Spacer(Modifier.height(20.dp))

                SectionTitle("함께할 사람")
                Spacer(Modifier.height(12.dp))
                InviteFriendRow(uiState.invitesFriend, onInvitesFriendChange)
            }
        }
        CreateBar(enabled = uiState.canProceed, onCreate = onCreate)
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(
        text = text,
        modifier = Modifier.semantics { heading() },
        style = MoaMapTheme.typography.title3,
        color = MoaMapTheme.colors.textNormal,
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SuggestedPlaceCard(place: SuggestedPlace, added: Boolean, onToggle: () -> Unit) {
    val shape = RoundedCornerShape(MoaMapRadius.Radius12)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .moaShadow(shape, PlaceCardShadow)
            .background(MoaMapPrimitiveColors.White, shape)
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(painterResource(R.drawable.paw), contentDescription = null, modifier = Modifier.size(51.dp))
        Column(
            modifier = Modifier
                .weight(1f)
                .semantics(mergeDescendants = true) {},
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = place.name,
                style = MoaMapTheme.typography.subtitle3,
                color = MoaMapTheme.colors.textNormal,
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                place.tags.forEach { tag ->
                    Text(
                        text = tag,
                        modifier = Modifier
                            .background(MoaMapPrimitiveColors.Primary50, CircleShape)
                            .padding(horizontal = 10.dp, vertical = 4.dp),
                        style = MoaMapTheme.typography.caption1,
                        color = MoaMapTheme.colors.textAssistive,
                    )
                }
            }
        }
        AddPlaceButton(placeName = place.name, added = added, onClick = onToggle)
    }
}

@Composable
private fun AddPlaceButton(placeName: String, added: Boolean, onClick: () -> Unit) {
    val label = if (added) A11yLabels.removePlace(placeName) else A11yLabels.addPlace(placeName)
    Row(
        modifier = Modifier
            .background(
                color = if (added) MoaMapPrimitiveColors.Primary250 else MoaMapPrimitiveColors.Primary950,
                shape = RoundedCornerShape(20.dp),
            )
            .clickable(role = Role.Button, onClick = onClick)
            .a11yLabel(label)
            .padding(horizontal = 12.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(2.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(if (added) R.drawable.ic_check else R.drawable.ic_add),
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = MoaMapTheme.colors.textWhite,
        )
        Text(
            text = if (added) "담음" else "담기",
            style = MoaMapTheme.typography.button2,
            color = MoaMapTheme.colors.textWhite,
        )
    }
}

@Composable
private fun InviteFriendRow(checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 12.dp, vertical = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(painterResource(R.drawable.ic_people_fill), contentDescription = null, modifier = Modifier.size(32.dp))
        Column(
            modifier = Modifier
                .weight(1f)
                .semantics(mergeDescendants = true) {},
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Text(
                text = "친구랑 같이 쓸까요?",
                style = MoaMapTheme.typography.subtitle3,
                color = MoaMapTheme.colors.textNormal,
            )
            Text(
                text = "만들면 바로 초대 링크가 나와요",
                style = MoaMapTheme.typography.caption1,
                color = MoaMapTheme.colors.textAssistive,
            )
        }
        OnboardingSwitch(checked = checked, onCheckedChange = onCheckedChange, label = A11yLabels.inviteToggle)
    }
}

/** 아래 고정 영역. 키보드가 올라오면 그 위로 따라 올라간다. */
@Composable
private fun CreateBar(enabled: Boolean, onCreate: () -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .background(MoaMapTheme.colors.backgroundSecondary),
    ) {
        Box(
            Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(MoaMapTheme.colors.lineNormal),
        )
        MoaMapButton(
            text = "지도 만들기",
            onClick = onCreate,
            modifier = Modifier
                .onboardingSidePadding()
                .windowInsetsPadding(
                    onboardingBottomInsets().union(WindowInsets.ime.add(WindowInsets(bottom = 18.dp))),
                )
                .padding(start = OnboardingHorizontalPadding, end = OnboardingHorizontalPadding, top = 18.dp),
            fillsWidth = true,
            enabled = enabled,
        )
    }
}

@Preview(name = "이름 비어 있음", widthDp = 393, heightDp = 852)
@Preview(name = "작은 화면 · 글자 2배", widthDp = 320, heightDp = 480, fontScale = 2f)
@Composable
private fun FirstMapScreenEmptyPreview() {
    FirstMapScreenPreview(OnboardingUiState(step = OnboardingStep.FirstMap))
}

@Preview(name = "이름 입력 · 혼자", widthDp = 393, heightDp = 852)
@Composable
private fun FirstMapScreenFilledPreview() {
    FirstMapScreenPreview(
        OnboardingUiState(step = OnboardingStep.FirstMap, mapName = "서촌 카페 지도", companion = Companion.Alone),
    )
}

@Composable
private fun FirstMapScreenPreview(uiState: OnboardingUiState) {
    MoaMapTheme {
        OnboardingBackground { FirstMapScreen(uiState, {}, {}, {}, {}, {}, {}) }
    }
}
