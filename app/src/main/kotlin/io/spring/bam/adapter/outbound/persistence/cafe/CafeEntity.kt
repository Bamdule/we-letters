package io.spring.bam.adapter.outbound.persistence.cafe

import jakarta.persistence.*

@Entity
@Table(name = "cafe")
class CafeEntity(

    /** 카페 고유 아이디 **/
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,

    @Column(nullable = false)
    val name: String,
    /** 전화번호 **/
    @Column
    val contact: String?,

    /** 메인 이미지 URL **/
    @Column(name = "main_image_url")
    val mainImageUrl: String? = null,

    /** 도로명 주소 **/
    @Column(name = "street_address")
    val streetAddress: String? = null,      // 예: "서울시 강남구 테헤란로 123"

    /** 상세 주소 **/
    @Column(name = "detail_address")
    val detail: String? = null,            // 예: "2층", "A동 101호"

    /** 우편번호 **/
    @Column(name = "postal_code")
    val postalCode: String? = null         // 예: "06123"
)