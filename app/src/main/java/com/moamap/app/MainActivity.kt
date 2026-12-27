package com.moamap.app

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.moamap.app.core.designsystem.theme.MoaMapTheme
import com.moamap.app.core.navigation.MainTabScreen
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 다크 테마가 없다. 기본값에 맡기면 기기가 다크 모드일 때 상태 바 글자가 흰색이 되어 밝은 배경에 묻힌다.
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(Color.TRANSPARENT, NavigationBarScrim),
        )
        setContent {
            MoaMapTheme {
                MainTabScreen()
            }
        }
    }

    private companion object {
        /** 안드로이드 8 미만은 내비게이션 버튼을 어둡게 못 바꿔 뒤에 까는 색. */
        val NavigationBarScrim = Color.argb(0x80, 0x1B, 0x1B, 0x1B)
    }
}
