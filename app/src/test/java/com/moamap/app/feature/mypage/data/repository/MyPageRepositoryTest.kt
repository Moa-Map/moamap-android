package com.moamap.app.feature.mypage.data.repository

import com.moamap.app.feature.mypage.data.remote.BlockedUserDto
import com.moamap.app.feature.mypage.data.remote.InquiryCreatedDto
import com.moamap.app.feature.mypage.data.remote.InquiryRequestDto
import com.moamap.app.feature.mypage.data.remote.InquiryService
import com.moamap.app.feature.mypage.data.remote.NoticeDto
import com.moamap.app.feature.mypage.domain.model.BlockedUser
import com.moamap.app.feature.mypage.domain.model.InquiryType
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test
import java.time.Instant

class MyPageRepositoryTest {

    @Test
    fun `차단한 사람의 빈 값은 화면에 맞게 바꾼다`() {
        val user = BlockedUserDto(userId = 7L, nickname = null, profileImageUrl = " ").toBlockedUser()

        assertEquals(BlockedUser(7L, "", null), user)
    }

    @Test
    fun `문의는 앞뒤 공백을 떼고 보낸다`() = runTest {
        val requests = mutableListOf<InquiryRequestDto>()
        val service = object : InquiryService {
            override suspend fun createInquiry(request: InquiryRequestDto): InquiryCreatedDto {
                requests += request
                return InquiryCreatedDto(inquiryId = 1L)
            }
        }

        InquiryRepositoryImpl(service).sendInquiry(
            type = InquiryType.TECHNICAL,
            replyEmail = "  me@moamap.com ",
            content = "\n지도가 안 열려요  ",
        )

        assertEquals(
            listOf(InquiryRequestDto(type = "TECHNICAL", replyEmail = "me@moamap.com", content = "지도가 안 열려요")),
            requests,
        )
    }

    /** 서버는 `Z` 를 붙인 UTC 로 준다. 초 미만은 버린다. */
    @Test
    fun `공지 등록 시각은 UTC 로 읽는다`() {
        val notice = NoticeDto(noticeId = 1L, title = "점검", content = "본문", createdAt = "2026-10-19T15:30:00.123456Z")
            .toNotice()

        assertEquals(Instant.parse("2026-10-19T15:30:00Z").toEpochMilli(), notice.createdAtMillis)
    }
}
