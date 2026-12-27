package com.moamap.app.core.designsystem

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.moamap.app.R
import com.moamap.app.core.designsystem.theme.MoaMapTheme

// 아이콘 확인판. Android Studio 미리보기에서 시안과 나란히 놓고 보는 용도라 앱 화면 어디에서도 쓰지 않는다.

private val BoardIcons = listOf(
    "tab_home" to R.drawable.ic_tab_home,
    "tab_map" to R.drawable.ic_tab_map,
    "tab_log" to R.drawable.ic_tab_log,
    "tab_my" to R.drawable.ic_tab_my,
    "arrow_left" to R.drawable.ic_arrow_left,
    "arrow_right" to R.drawable.ic_arrow_right,
    "arrow_top" to R.drawable.ic_arrow_top,
    "arrow_bottom" to R.drawable.ic_arrow_bottom,
    "banner_arrow" to R.drawable.ic_banner_arrow,
    "arrown_down_calendar" to R.drawable.ic_arrown_down_calendar,
    "add" to R.drawable.ic_add,
    "close" to R.drawable.ic_close,
    "cancle" to R.drawable.ic_cancle,
    "check" to R.drawable.ic_check,
    "search" to R.drawable.ic_search,
    "reset" to R.drawable.ic_reset,
    "duplicate" to R.drawable.ic_duplicate,
    "link" to R.drawable.ic_link,
    "download" to R.drawable.ic_download,
    "menu_horizontal" to R.drawable.ic_menu_horizontal,
    "menu_vertical" to R.drawable.ic_menu_vertical,
    "alarm" to R.drawable.ic_alarm,
    "setting" to R.drawable.ic_setting,
    "info" to R.drawable.ic_info,
    "friends" to R.drawable.ic_friends,
    "chat" to R.drawable.ic_chat,
    "ping" to R.drawable.ic_ping,
    "calendar" to R.drawable.ic_calendar,
    "log_list" to R.drawable.ic_log_list,
    "heart_filled" to R.drawable.ic_heart_filled,
    "heart_outline" to R.drawable.ic_heart_outline,
    "instagram" to R.drawable.ic_instagram,
)

@Preview(name = "아이콘", widthDp = 393)
@Composable
private fun IconBoard() {
    MoaMapTheme {
        Column(
            modifier = Modifier
                .background(MoaMapTheme.colors.textWhite)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Image(painterResource(R.drawable.logo_text), contentDescription = null)
            BoardIcons.chunked(4).forEach { icons ->
                Row(Modifier.fillMaxWidth()) {
                    icons.forEach { (name, iconRes) ->
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            // 색을 입히지 않고 원본 색 그대로 본다.
                            Image(painterResource(iconRes), contentDescription = null)
                            Text(
                                text = name,
                                style = MoaMapTheme.typography.caption2,
                                color = MoaMapTheme.colors.textAssistive,
                                maxLines = 1,
                            )
                        }
                    }
                }
            }
        }
    }
}
