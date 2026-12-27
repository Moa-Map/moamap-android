package com.moamap.app.feature.notification.data.repository

import com.moamap.app.feature.notification.domain.model.NotificationKind
import org.junit.Assert.assertEquals
import org.junit.Test

class NotificationKindTest {

    @Test
    fun `모르는 종류는 Unknown 이다`() {
        assertEquals(NotificationKind.MapPostCommented, notificationKindOf("MAP_POST_COMMENTED"))
        assertEquals(NotificationKind.Unknown, notificationKindOf("SOMETHING_NEW"))
        assertEquals(NotificationKind.Unknown, notificationKindOf(null))
    }
}
