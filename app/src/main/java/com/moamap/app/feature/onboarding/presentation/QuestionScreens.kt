package com.moamap.app.feature.onboarding.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moamap.app.R
import com.moamap.app.core.designsystem.a11y.A11yLabels
import com.moamap.app.core.designsystem.theme.MoaMapPrimitiveColors
import com.moamap.app.core.designsystem.theme.MoaMapRadius
import com.moamap.app.core.designsystem.theme.MoaMapTheme
import com.moamap.app.feature.onboarding.presentation.component.OnboardingBackground
import com.moamap.app.feature.onboarding.presentation.component.OnboardingChip
import com.moamap.app.feature.onboarding.presentation.component.OnboardingHorizontalPadding
import com.moamap.app.feature.onboarding.presentation.component.OnboardingScrollPage
import com.moamap.app.feature.onboarding.presentation.component.OnboardingTopBar

private const val QUESTION_COUNT = 3

/** 진행 막대 위 고양이의 왼쪽 위치. 시안(폭 393)의 값을 화면 폭에 맞춰 늘린다. */
private val CatStartRatios = listOf(61f / 393f, 160f / 393f, 262f / 393f)

/** 질문 1. 여러 개를 고른다. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun PlaceTypeQuestionScreen(
    selected: Set<PlaceType>,
    canProceed: Boolean,
    onToggle: (PlaceType) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
    onSkip: () -> Unit,
) {
    QuestionPage(
        number = 1,
        title = "어떤 장소를 모으고 싶나요?",
        description = "마음에 드는 곳을 모두 골라주세요",
        canProceed = canProceed,
        onNext = onNext,
        onBack = onBack,
        onSkip = onSkip,
    ) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            PlaceType.entries.forEach { type ->
                OnboardingChip(type.label, type in selected, onClick = { onToggle(type) }, multiSelect = true)
            }
        }
    }
}

/** 질문 2. 하나만 고른다. */
@Composable
internal fun TasteQuestionScreen(
    selected: PlaceTaste?,
    canProceed: Boolean,
    onSelect: (PlaceTaste) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
    onSkip: () -> Unit,
) {
    QuestionPage(
        number = 2,
        title = "어떤 장소에 가장 마음이 가나요?",
        description = "나의 장소 수집 취향을 골라주세요.",
        canProceed = canProceed,
        onNext = onNext,
        onBack = onBack,
        onSkip = onSkip,
    ) {
        Column(
            modifier = Modifier.selectableGroup(),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            PlaceTaste.entries.forEach { taste ->
                OnboardingChip(taste.label, taste == selected, onClick = { onSelect(taste) }, multiSelect = false)
            }
        }
    }
}

/** 질문 3. 하나만 고른다. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun CompanionQuestionScreen(
    selected: Companion?,
    canProceed: Boolean,
    onSelect: (Companion) -> Unit,
    onNext: () -> Unit,
    onBack: () -> Unit,
    onSkip: () -> Unit,
) {
    QuestionPage(
        number = 3,
        title = "주로 누구랑 같이 가나요?",
        description = "고른 답에 맞춰 첫 지도를 미리 준비해둘게요.",
        canProceed = canProceed,
        onNext = onNext,
        onBack = onBack,
        onSkip = onSkip,
    ) {
        FlowRow(
            modifier = Modifier.selectableGroup(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Companion.entries.forEach { companion ->
                OnboardingChip(
                    text = companion.label,
                    selected = companion == selected,
                    onClick = { onSelect(companion) },
                    multiSelect = false,
                )
            }
        }
    }
}

@Composable
private fun QuestionPage(
    number: Int,
    title: String,
    description: String,
    canProceed: Boolean,
    onNext: () -> Unit,
    onBack: () -> Unit,
    onSkip: () -> Unit,
    chips: @Composable () -> Unit,
) {
    OnboardingScrollPage(
        buttonText = "다음",
        onButtonClick = onNext,
        buttonEnabled = canProceed,
    ) {
        QuestionHeader(number, onBack, onSkip)
        Column(Modifier.padding(horizontal = OnboardingHorizontalPadding)) {
            Text(
                text = title,
                modifier = Modifier.semantics { heading() },
                style = MoaMapTheme.typography.title1,
                color = MoaMapPrimitiveColors.Black,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = description,
                style = MoaMapTheme.typography.subtitle2,
                color = MoaMapTheme.colors.textAssistive,
            )
            Spacer(Modifier.height(24.dp))
            chips()
        }
    }
}

/** 상단 바와 진행 막대. 고양이가 상단 바 아래쪽과 막대에 걸쳐 있어 한 상자에 겹쳐 둔다. */
@Composable
private fun QuestionHeader(number: Int, onBack: () -> Unit, onSkip: () -> Unit) {
    BoxWithConstraints(
        Modifier
            .fillMaxWidth()
            .heightIn(min = 137.dp),
    ) {
        ProgressBar(
            number = number,
            modifier = Modifier
                .padding(horizontal = OnboardingHorizontalPadding)
                .offset(y = 86.dp),
        )
        Image(
            painter = painterResource(R.drawable.cat_question),
            contentDescription = null,
            modifier = Modifier
                .offset(x = maxWidth * CatStartRatios[number - 1], y = 31.dp)
                // 마지막 질문에서는 그림의 빈 여백이 화면 오른쪽 밖으로 나간다.
                .wrapContentSize(Alignment.TopStart, unbounded = true)
                .requiredSize(width = 162.dp, height = 90.dp),
        )
        OnboardingTopBar(onBack = onBack, onSkip = onSkip)
    }
}

@Composable
private fun ProgressBar(number: Int, modifier: Modifier = Modifier) {
    val shape = RoundedCornerShape(MoaMapRadius.Radius12)
    Box(
        modifier
            .fillMaxWidth()
            .height(10.dp)
            .background(MoaMapPrimitiveColors.White, shape)
            .clearAndSetSemantics { contentDescription = A11yLabels.onboardingStep(number, QUESTION_COUNT) },
    ) {
        Box(
            Modifier
                .fillMaxHeight()
                .fillMaxWidth(number / QUESTION_COUNT.toFloat())
                .background(MoaMapPrimitiveColors.Primary950, shape),
        )
    }
}

@Preview(name = "질문 1", widthDp = 393, heightDp = 852)
@Preview(name = "질문 1 · 작은 화면 · 글자 2배", widthDp = 320, heightDp = 480, fontScale = 2f)
@Composable
private fun PlaceTypeQuestionPreview() {
    MoaMapTheme {
        OnboardingBackground {
            PlaceTypeQuestionScreen(setOf(PlaceType.Cafe, PlaceType.Travel), true, {}, {}, {}, {})
        }
    }
}

@Preview(name = "질문 2", widthDp = 393, heightDp = 852)
@Composable
private fun TasteQuestionPreview() {
    MoaMapTheme {
        OnboardingBackground { TasteQuestionScreen(PlaceTaste.Hidden, true, {}, {}, {}, {}) }
    }
}

@Preview(name = "질문 3 · 고르기 전", widthDp = 393, heightDp = 852)
@Composable
private fun CompanionQuestionPreview() {
    MoaMapTheme {
        OnboardingBackground { CompanionQuestionScreen(null, false, {}, {}, {}, {}) }
    }
}
