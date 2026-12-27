package com.moamap.app.feature.onboarding.presentation.component

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moamap.app.R
import com.moamap.app.core.designsystem.a11y.A11yLabels
import com.moamap.app.core.designsystem.a11y.a11yLabel
import com.moamap.app.core.designsystem.theme.MoaMapPrimitiveColors
import com.moamap.app.core.designsystem.theme.MoaMapShadow
import com.moamap.app.core.designsystem.theme.MoaMapTheme
import com.moamap.app.core.designsystem.theme.moaShadow

/** @param label 낭독기가 읽을 이름. 단어장(`A11yLabels`)의 문구를 넘긴다. */
@Composable
internal fun OnboardingTextField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    label: String,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current
    val textStyle = MoaMapTheme.typography.body3
    Row(
        modifier = modifier
            .fillMaxWidth()
            .moaShadow(CircleShape, MoaMapShadow.Default)
            .background(MoaMapPrimitiveColors.White, CircleShape),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier
                .weight(1f)
                // `a11yLabel` 을 쓰면 입력칸이라는 정보까지 지워진다. 여기서는 이름만 덧붙인다.
                .semantics { contentDescription = label },
            textStyle = textStyle.copy(color = MoaMapTheme.colors.textAlternative),
            singleLine = true,
            cursorBrush = SolidColor(MoaMapTheme.colors.textNormal),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            keyboardActions = KeyboardActions(onDone = { focusManager.clearFocus() }),
            decorationBox = { innerTextField ->
                Box(
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .padding(start = 16.dp, end = if (value.isEmpty()) 16.dp else 0.dp),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    if (value.isEmpty()) {
                        Text(
                            text = placeholder,
                            // 안내 글이 입력한 글자처럼 읽히지 않게 한다.
                            modifier = Modifier.clearAndSetSemantics {},
                            style = textStyle,
                            color = MoaMapTheme.colors.textDisable,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                    innerTextField()
                }
            },
        )
        if (value.isNotEmpty()) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clickable(role = Role.Button, onClick = { onValueChange("") })
                    .a11yLabel(A11yLabels.clearText)
                    .padding(end = 14.dp),
                contentAlignment = Alignment.CenterEnd,
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_cancle),
                    contentDescription = null,
                    // 아이콘 파일의 안쪽 여백이 시안보다 넓다. 24 로 그려야 보이는 원이 시안처럼 16 이 된다.
                    modifier = Modifier.size(24.dp),
                    tint = MoaMapPrimitiveColors.Primary550,
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFE9EBED, widthDp = 393)
@Composable
private fun OnboardingTextFieldPreview() {
    MoaMapTheme {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            OnboardingTextField("", onValueChange = {}, placeholder = "예) 서촌 카페 지도", label = "")
            OnboardingTextField("서촌 카페 지도", onValueChange = {}, placeholder = "", label = "")
        }
    }
}
