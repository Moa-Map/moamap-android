package com.moamap.app.feature.onboarding.presentation.component

import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.moamap.app.core.designsystem.a11y.a11yLabel
import com.moamap.app.core.designsystem.theme.MoaMapPrimitiveColors
import com.moamap.app.core.designsystem.theme.MoaMapTheme

/** @param label 낭독기가 읽을 이름. 단어장(`A11yLabels`)의 문구를 넘긴다. */
@Composable
internal fun OnboardingSwitch(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
) {
    val thumbOffset by animateDpAsState(if (checked) 20.dp else 0.dp, label = "switchThumb")
    Box(
        modifier = modifier
            .size(width = 44.dp, height = 24.dp)
            .background(
                color = if (checked) MoaMapPrimitiveColors.Primary950 else MoaMapPrimitiveColors.Primary350,
                shape = CircleShape,
            )
            .toggleable(value = checked, role = Role.Switch, onValueChange = onCheckedChange)
            .a11yLabel(label)
            .padding(3.dp),
    ) {
        Box(
            Modifier
                .offset { IntOffset(thumbOffset.roundToPx(), 0) }
                .size(18.dp)
                .background(MoaMapPrimitiveColors.White, CircleShape),
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFE9EBED)
@Composable
private fun OnboardingSwitchPreview() {
    MoaMapTheme {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OnboardingSwitch(checked = true, onCheckedChange = {}, label = "")
            OnboardingSwitch(checked = false, onCheckedChange = {}, label = "")
        }
    }
}
