package io.spring.bam.application.dto.cafe


data class CreateCafeCommand(
    val name: String,
    /** 전화번호 **/
    val contact: String?,
    /** 메인 이미지 URL **/
    val mainImageUrl: String? = null,
    /** 도로명 주소 **/
    val streetAddress: String? = null,      // 예: "서울시 강남구 테헤란로 123"
    /** 상세 주소 **/
    val detail: String? = null,            // 예: "2층", "A동 101호"
    /** 우편번호 **/
    val postalCode: String? = null         // 예: "06123"
)