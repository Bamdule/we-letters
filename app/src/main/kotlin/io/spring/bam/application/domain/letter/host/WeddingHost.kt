package io.spring.bam.application.domain.letter.host

class WeddingHost(
    val name: String,
    val phoneNumber: String? = null,
    val type: WeddingHostType
)