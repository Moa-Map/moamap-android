package com.moamap.app.feature.onboarding.presentation

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moamap.app.R
import com.moamap.app.core.designsystem.theme.MoaMapPrimitiveColors
import com.moamap.app.core.designsystem.theme.MoaMapRadius
import com.moamap.app.core.designsystem.theme.MoaMapShadow
import com.moamap.app.core.designsystem.theme.MoaMapTheme
import com.moamap.app.core.designsystem.theme.moaShadow
import com.moamap.app.feature.onboarding.presentation.component.OnboardingBackground
import com.moamap.app.feature.onboarding.presentation.component.OnboardingHorizontalPadding
import com.moamap.app.feature.onboarding.presentation.component.OnboardingScrollPage
import com.moamap.app.feature.onboarding.presentation.component.OnboardingTopBar

// 시안의 색이 토큰에 없다.
private val RowTitleColor = Color(0xFF8D949A)
private val RowValueColor = Color(0xFF1A1C1E)

@Composable
internal fun ResultScreen(
    onNext: () -> Unit,
    onBack: () -> Unit,
    onSkip: () -> Unit,
) {
    OnboardingScrollPage(buttonText = "첫 지도 만들기", onButtonClick = onNext) {
        Box(Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(R.drawable.cat_result),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 12.dp)
                    .size(width = 216.dp, height = 144.dp),
            )
            OnboardingTopBar(onBack = onBack, onSkip = onSkip)
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = OnboardingHorizontalPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.height(14.dp))
            Text(
                text = OnboardingSamples.RESULT_BADGE,
                modifier = Modifier
                    .background(MoaMapPrimitiveColors.White, CircleShape)
                    .padding(horizontal = 24.dp, vertical = 8.dp),
                style = MoaMapTheme.typography.button0,
                color = MoaMapTheme.colors.textNormal,
            )
            Spacer(Modifier.height(12.dp))
            Text(
                text = OnboardingSamples.RESULT_TITLE,
                modifier = Modifier.semantics { heading() },
                style = MoaMapTheme.typography.display2,
                color = MoaMapTheme.colors.textNormal,
                textAlign = TextAlign.Center,
            )
            Spacer(Modifier.height(46.dp))
            PreparedCard()
        }
    }
}

@Composable
private fun PreparedCard() {
    val shape = RoundedCornerShape(MoaMapRadius.Radius16)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .moaShadow(shape, MoaMapShadow.Default)
            .background(MoaMapPrimitiveColors.White, shape)
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(
            text = "이렇게 준비해뒀어요",
            modifier = Modifier.semantics { heading() },
            style = MoaMapTheme.typography.title3,
            color = MoaMapTheme.colors.textNormal,
        )
        Text(
            text = OnboardingSamples.RESULT_CARD_DESCRIPTION,
            style = MoaMapTheme.typography.body3,
            color = MoaMapTheme.colors.textAssistive,
        )
        // 줄끼리는 간격 없이 붙는다. 카드의 간격 4 가 줄 사이에 들어가지 않게 묶는다.
        Column {
            PreparedRow(R.drawable.ic_tab_map, "첫 지도 이름", OnboardingSamples.RESULT_MAP_NAME)
            PreparedRow(R.drawable.ic_friends, "함께할 사람", OnboardingSamples.RESULT_COMPANION)
            PreparedRow(R.drawable.ic_ping, "처음 담을 장소", OnboardingSamples.RESULT_PLACES)
        }
    }
}

@Composable
private fun PreparedRow(@DrawableRes iconRes: Int, title: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .semantics(mergeDescendants = true) {}
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(MoaMapPrimitiveColors.Primary950, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(iconRes),
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = MoaMapTheme.colors.textWhite,
            )
        }
        Column {
            Text(text = title, style = MoaMapTheme.typography.body3, color = RowTitleColor)
            Text(text = value, style = MoaMapTheme.typography.subtitle3, color = RowValueColor)
        }
    }
}

@Preview(widthDp = 393, heightDp = 852)
@Preview(name = "작은 화면 · 글자 2배", widthDp = 320, heightDp = 480, fontScale = 2f)
@Composable
private fun ResultScreenPreview() {
    MoaMapTheme {
        OnboardingBackground { ResultScreen(onNext = {}, onBack = {}, onSkip = {}) }
    }
}
