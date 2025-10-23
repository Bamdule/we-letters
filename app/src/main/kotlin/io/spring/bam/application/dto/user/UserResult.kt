package io.spring.bam.application.dto.user

import java.time.LocalDateTime

data class UserDetailResult(
    val id: Long,
    val name: String,
    val email: String,
    val updatedAt: LocalDateTime? = null,
    val createdAt: LocalDateTime? = null
)
