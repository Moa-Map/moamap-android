package com.moamap.app.core.navigation

import com.moamap.app.R
import org.junit.Assert.assertEquals
import org.junit.Test

class MainTabTest {

    @Test
    fun `탭은 홈·지도·로그·마이 순서다`() {
        assertEquals(listOf("홈", "지도", "로그", "마이"), MainTab.entries.map { tab -> tab.title })
    }

    @Test
    fun `탭마다 제 아이콘을 쓴다`() {
        assertEquals(
            listOf(R.drawable.ic_tab_home, R.drawable.ic_tab_map, R.drawable.ic_tab_log, R.drawable.ic_tab_my),
            MainTab.entries.map { tab -> tab.iconRes },
        )
    }

    /** 주소가 겹치면 내비게이션이 두 탭을 한 화면으로 본다. */
    @Test
    fun `탭의 주소는 서로 다르다`() {
        assertEquals(MainTab.entries.size, MainTab.entries.map { tab -> tab.route }.toSet().size)
    }
}
