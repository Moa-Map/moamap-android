package com.moamap.app.core.navigation

import androidx.annotation.DrawableRes
import com.moamap.app.R

/** 하단 탭. 적은 순서대로 왼쪽부터 놓인다. */
enum class MainTab(
    val route: String,
    val title: String,
    @param:DrawableRes val iconRes: Int,
) {
    Home("home", "홈", R.drawable.ic_tab_home),
    Map("map", "지도", R.drawable.ic_tab_map),
    Log("log", "로그", R.drawable.ic_tab_log),
    My("my", "마이", R.drawable.ic_tab_my),
}
