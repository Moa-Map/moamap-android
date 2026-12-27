package com.moamap.app.feature.onboarding.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moamap.app.core.designsystem.theme.MoaMapPrimitiveColors
import com.moamap.app.core.designsystem.theme.MoaMapShadow
import com.moamap.app.core.designsystem.theme.MoaMapTheme
import com.moamap.app.core.designsystem.theme.moaShadow

private val ChipShape = RoundedCornerShape(24.dp)

/** @param multiSelect 여러 개를 고르는 질문이면 켠다. 낭독기에 체크박스로, 아니면 라디오 버튼으로 알린다. */
@Composable
internal fun OnboardingChip(
    text: String,
    selected: Boolean,
    onClick: () -> Unit,
    multiSelect: Boolean,
    modifier: Modifier = Modifier,
) {
    Text(
        text = text,
        modifier = modifier
            .moaShadow(ChipShape, MoaMapShadow.Default)
            .background(
                color = if (selected) MoaMapPrimitiveColors.Primary750 else MoaMapPrimitiveColors.White,
                shape = ChipShape,
            )
            .then(
                if (multiSelect) {
                    Modifier.toggleable(value = selected, role = Role.Checkbox, onValueChange = { onClick() })
                } else {
                    Modifier.selectable(selected = selected, role = Role.RadioButton, onClick = onClick)
                },
            )
            .padding(horizontal = 24.dp, vertical = 10.dp),
        style = MoaMapTheme.typography.body1,
        color = if (selected) MoaMapTheme.colors.textWhite else MoaMapTheme.colors.textNormal,
    )
}

@Preview(showBackground = true, backgroundColor = 0xFFE9EBED)
@Composable
private fun OnboardingChipPreview() {
    MoaMapTheme {
        Row(Modifier.padding(20.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OnboardingChip("카페", selected = false, onClick = {}, multiSelect = true)
            OnboardingChip("맛집", selected = true, onClick = {}, multiSelect = true)
        }
    }
}
