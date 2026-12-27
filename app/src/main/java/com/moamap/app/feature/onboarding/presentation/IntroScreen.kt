package com.moamap.app.feature.onboarding.presentation

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moamap.app.R
import com.moamap.app.core.designsystem.a11y.A11yLabels
import com.moamap.app.core.designsystem.a11y.a11yLabel
import com.moamap.app.core.designsystem.theme.MoaMapTheme
import com.moamap.app.feature.onboarding.presentation.component.OnboardingBackground
import com.moamap.app.feature.onboarding.presentation.component.OnboardingHorizontalPadding
import com.moamap.app.feature.onboarding.presentation.component.onboardingBottomInsets
import com.moamap.app.feature.onboarding.presentation.component.onboardingSidePadding

// 로그인 버튼 색은 두 회사의 브랜드 지침 값이라 디자인 시스템 토큰이 아니다.
private val GoogleBorder = Color(0xFF747775)
private val GoogleText = Color(0xD91F1F1F)
private val KakaoContainer = Color(0xFFFEE500)
private val KakaoText = Color(0xD9000000)

/** 첫 화면. 로그인은 아직 붙이지 않아 어느 버튼이든 [onLoginClick] 으로 질문 1 로 간다. */
@Composable
internal fun IntroScreen(
    onLoginClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BoxWithConstraints(
        modifier
            .fillMaxSize()
            .onboardingSidePadding(),
    ) {
        // 시안(높이 852)은 버튼 아래가 143 비어 있다. 화면 높이에 맞춰 같은 비율로 둔다.
        val designBottomSpace = maxHeight * (143f / 852f)
        Column(Modifier.fillMaxSize()) {
            BoxWithConstraints(Modifier.weight(1f)) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .heightIn(min = maxHeight)
                        .statusBarsPadding(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    // 시안의 위 여백 208 에서 상태 바 자리를 뺀 만큼과 아래 여백 109 의 비율.
                    Spacer(Modifier.weight(160f))
                    Image(
                        painter = painterResource(R.drawable.cat_intro),
                        contentDescription = null,
                        modifier = Modifier.size(width = 306.dp, height = 204.dp),
                    )
                    Spacer(Modifier.height(14.dp))
                    Image(
                        painter = painterResource(R.drawable.logo_text),
                        contentDescription = null,
                        modifier = Modifier.size(width = 200.dp, height = 56.dp),
                    )
                    Spacer(Modifier.weight(109f))
                }
            }
            Column(
                modifier = Modifier
                    .windowInsetsPadding(onboardingBottomInsets().union(WindowInsets(bottom = designBottomSpace)))
                    .padding(horizontal = OnboardingHorizontalPadding),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                LoginButton(
                    text = "Google 로그인",
                    label = A11yLabels.loginGoogle,
                    logoRes = R.drawable.logo_google,
                    containerColor = Color.White,
                    contentColor = GoogleText,
                    border = BorderStroke(1.dp, GoogleBorder),
                    onClick = onLoginClick,
                )
                LoginButton(
                    text = "카카오 로그인",
                    label = A11yLabels.loginKakao,
                    logoRes = R.drawable.logo_kakao,
                    containerColor = KakaoContainer,
                    contentColor = KakaoText,
                    onClick = onLoginClick,
                )
            }
        }
    }
}

@Composable
private fun LoginButton(
    text: String,
    label: String,
    @DrawableRes logoRes: Int,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit,
    border: BorderStroke? = null,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(containerColor, CircleShape)
            .then(if (border != null) Modifier.border(border, CircleShape) else Modifier)
            .clickable(role = Role.Button, onClick = onClick)
            .a11yLabel(label)
            .heightIn(min = 53.dp)
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(painterResource(logoRes), contentDescription = null, modifier = Modifier.size(24.dp))
        Text(
            text = text,
            style = MoaMapTheme.typography.button0,
            color = contentColor,
        )
    }
}

@Preview(widthDp = 393, heightDp = 852)
@Preview(name = "작은 화면 · 글자 2배", widthDp = 320, heightDp = 480, fontScale = 2f)
@Composable
private fun IntroScreenPreview() {
    MoaMapTheme {
        OnboardingBackground { IntroScreen(onLoginClick = {}) }
    }
}
