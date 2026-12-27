package com.moamap.app.feature.onboarding.presentation

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import androidx.core.view.WindowCompat
import com.moamap.app.R
import com.moamap.app.core.designsystem.a11y.A11yLabels
import com.moamap.app.core.designsystem.a11y.a11yLabel
import com.moamap.app.core.designsystem.a11y.a11yVisibleText
import com.moamap.app.core.designsystem.theme.MoaMapPrimitiveColors
import com.moamap.app.core.designsystem.theme.MoaMapRadius
import com.moamap.app.core.designsystem.theme.MoaMapShadow
import com.moamap.app.core.designsystem.theme.MoaMapTheme
import com.moamap.app.core.designsystem.theme.moaShadow

/**
 * 지도를 만든 뒤 뜨는 친구 초대 팝업. 별도 창이라 떠 있는 동안 뒤 화면은 낭독기에 잡히지 않는다.
 *
 * 링크 복사와 카톡 초대는 아직 붙이지 않아 눌러도 아무 일도 하지 않는다.
 */
@Composable
internal fun InviteFriendDialog(onDismiss: () -> Unit) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnClickOutside = false,
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false,
        ),
    ) {
        val view = LocalView.current
        SideEffect {
            val window = (view.parent as? DialogWindowProvider)?.window ?: return@SideEffect
            // 어둡기는 아래 상자가 토큰 색으로 칠한다. 창의 기본 어둡기가 겹치지 않게 끈다.
            window.setDimAmount(0f)
            // 팝업 창은 상태 바와 내비게이션 버튼을 흰색으로 되돌린다. 20% 만 어두워서 뒤 화면처럼 검은색이 읽힌다.
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = true
                isAppearanceLightNavigationBars = true
            }
        }
        // 화면 전체를 덮어야 상태 바와 내비게이션 바까지 어두워지고 위의 색 설정도 먹는다.
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MoaMapTheme.colors.backgroundDim)
                .safeDrawingPadding()
                .padding(20.dp),
            contentAlignment = Alignment.Center,
        ) {
            InviteFriendCard(onDismiss)
        }
    }
}

@Composable
private fun InviteFriendCard(onDismiss: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .widthIn(max = 320.dp)
            .background(MoaMapPrimitiveColors.White, RoundedCornerShape(MoaMapRadius.Radius16))
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = OnboardingSamples.INVITE_TITLE,
            modifier = Modifier.semantics { heading() },
            style = MoaMapTheme.typography.title3,
            color = MoaMapTheme.colors.textNormal,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "친구를 초대해서 같이 모아봐요",
            style = MoaMapTheme.typography.body1,
            color = MoaMapTheme.colors.textAssistive,
            textAlign = TextAlign.Center,
        )
        // 그림 위아래의 빈 여백이 글자 · 링크 칸과 12 씩 겹친다.
        Box(Modifier.height(124.dp), contentAlignment = Alignment.Center) {
            Image(
                painter = painterResource(R.drawable.cat_invite),
                contentDescription = null,
                modifier = Modifier.requiredSize(148.dp),
            )
        }
        InviteLinkRow()
        Spacer(Modifier.height(16.dp))
        DialogButton(
            text = "카톡으로 초대하기",
            containerColor = MoaMapPrimitiveColors.Black,
            contentColor = MoaMapTheme.colors.textWhite,
            onClick = {},
            modifier = Modifier.moaShadow(CircleShape, MoaMapShadow.Button),
        )
        DialogButton(
            text = "나중에 할게요",
            containerColor = Color.Transparent,
            contentColor = MoaMapTheme.colors.textAssistive,
            onClick = onDismiss,
        )
    }
}

@Composable
private fun InviteLinkRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MoaMapTheme.colors.lineAlternative, RoundedCornerShape(MoaMapRadius.Radius12))
            .heightIn(min = 50.dp)
            .padding(start = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(R.drawable.ic_link),
            contentDescription = null,
            modifier = Modifier.size(20.dp),
            tint = MoaMapTheme.colors.textAssistive,
        )
        Text(
            text = OnboardingSamples.INVITE_LINK,
            modifier = Modifier
                .weight(1f)
                .padding(start = 9.dp),
            style = MoaMapTheme.typography.body4,
            color = MoaMapTheme.colors.textAssistive,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        Row(
            modifier = Modifier
                .clickable(role = Role.Button, onClick = {})
                .a11yLabel(A11yLabels.copyInviteLink)
                .heightIn(min = 48.dp)
                // 아이콘 파일의 안쪽 여백 2 를 뺀 값이다. 보이는 간격은 시안처럼 글자와 4, 칸 오른쪽 끝과 21 이다.
                .padding(start = 12.dp, end = 21.dp),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_duplicate),
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = MoaMapTheme.colors.textNormal,
            )
            Text(
                text = "복사",
                style = MoaMapTheme.typography.button2,
                color = MoaMapTheme.colors.textNormal,
            )
        }
    }
}

/** 팝업에만 있는 높이 48 버튼. 공용 버튼에는 이 크기가 없다. */
@Composable
private fun DialogButton(
    text: String,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(containerColor, CircleShape)
            .clickable(role = Role.Button, onClick = onClick)
            .a11yVisibleText(text)
            .heightIn(min = 48.dp)
            .padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = text,
            style = MoaMapTheme.typography.button0,
            color = contentColor,
        )
    }
}

@Preview(widthDp = 393, showBackground = true, backgroundColor = 0xFFC6C6C6)
@Preview(name = "글자 2배", widthDp = 393, showBackground = true, backgroundColor = 0xFFC6C6C6, fontScale = 2f)
@Composable
private fun InviteFriendCardPreview() {
    MoaMapTheme {
        InviteFriendCard(onDismiss = {}, modifier = Modifier.padding(20.dp))
    }
}
