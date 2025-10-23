package io.spring.bam.application.domain.letter.hall

/**
 * 웨딩 홀
 */
class WeddingHall(
    /** 웨딩홀 이름 **/
    val name: String,
    /** 웨딩홀 도로명 주소 **/
    val streetAddress: String,
    /** 웨딩홀 지번 주소**/
    val lotNumberAddress: String?,
    /** 웨딩홀 상세 주소 **/
    val detail: String?,
    /** 웨딩홀 우편번호 **/
    val postalCode: String?,
    /** 웨딩홀 지도 URL **/
    val mapImageUrl: String?,
    /** 웨딩홀 전화번호 **/
    val contact: String?,
    /** 웨딩홀 오시는 길 설명 **/
    val directions: String?
) {
}