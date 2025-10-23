package io.spring.bam.application.domain.letter

import io.spring.bam.application.domain.letter.gallery.WeddingGallery
import io.spring.bam.application.domain.letter.hall.WeddingHall
import io.spring.bam.application.domain.letter.host.WeddingHost
import io.spring.bam.application.domain.user.User
import java.time.LocalDate
import java.time.LocalTime

/**
 * 웨딩 카드 엔티티
 */
class WeddingLetter(
    val id: Long,
    /** 웨딩 날짜 **/
    val weddingDate: LocalDate,

    /** 웨딩 시간 **/
    val weddingTime: LocalTime,

    /** 소개 제목 **/
    val introduceTitle: String,

    /** 소제목 **/
    val introduceSubTitle: String,

    /** 소개 내용 **/
    val introduceContents: String,

    /** 웨딩 홀 정보  **/
    val weddingHall: WeddingHall,

    /** 웨딩 당사자 정보 (신랑, 신부, 그 외 가족들) **/
    val weddingHosts: List<WeddingHost> = emptyList(),

    /** 웨딩 사진 목록 **/
    val weddingGalleries: List<WeddingGallery> = emptyList(),

    /** 회원 정보 **/
    val user: User
) {
}