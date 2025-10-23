package io.spring.bam.adapter.inbound.web.dto.common

data class FieldErrorDetail(
    val field: String,
    val value: Any?,
    val reason: String
)