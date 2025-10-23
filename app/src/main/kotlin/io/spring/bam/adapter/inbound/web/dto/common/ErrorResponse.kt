package io.spring.bam.adapter.inbound.web.dto.common

data class ErrorResponse constructor(
    val code: String,
    val message: String,
    val errors: List<FieldErrorDetail>? = null
)
