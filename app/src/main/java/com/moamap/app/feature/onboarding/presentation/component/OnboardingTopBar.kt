package com.moamap.app.feature.onboarding.presentation.component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moamap.app.R
import com.moamap.app.core.designsystem.a11y.A11yLabels
import com.moamap.app.core.designsystem.a11y.a11yLabel
import com.moamap.app.core.designsystem.a11y.a11yVisibleText
import com.moamap.app.core.designsystem.component.floatingBlur
import com.moamap.app.core.designsystem.component.floatingShadow
import com.moamap.app.core.designsystem.theme.MoaMapTheme

private const val SKIP_TEXT = "건너뛰기"

@Composable
internal fun OnboardingTopBar(
    onBack: () -> Unit,
    onSkip: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 52.dp)
            .padding(start = 18.dp, end = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BackButton(onBack)
        Box(
            modifier = Modifier
                .clickable(role = Role.Button, onClick = onSkip)
                .a11yVisibleText(SKIP_TEXT)
                .heightIn(min = 48.dp)
                // 글자 오른쪽 끝이 화면에서 20 이 되도록 눌리는 영역만 넓힌다.
                .padding(horizontal = 12.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = SKIP_TEXT,
                style = MoaMapTheme.typography.button3,
                color = MoaMapTheme.colors.textAssistive,
            )
        }
    }
}

@Composable
private fun BackButton(onClick: () -> Unit) {
    Box(Modifier.size(44.dp)) {
        Box(
            Modifier
                .matchParentSize()
                .floatingShadow(CircleShape),
        )
        Box(
            modifier = Modifier
                .matchParentSize()
                .floatingBlur(LocalOnboardingHazeState.current, CircleShape)
                .clickable(role = Role.Button, onClick = onClick)
                .a11yLabel(A11yLabels.back),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_arrow_left),
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = MoaMapTheme.colors.textNormal,
            )
        }
    }
}

@Preview(widthDp = 393)
@Composable
private fun OnboardingTopBarPreview() {
    MoaMapTheme { OnboardingTopBar(onBack = {}, onSkip = {}) }
}
