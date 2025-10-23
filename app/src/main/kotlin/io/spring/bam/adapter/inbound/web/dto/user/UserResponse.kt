package io.spring.bam.adapter.inbound.web.dto.user

import io.spring.bam.application.dto.user.UserDetailResult
import java.time.LocalDateTime

data class FindUserResponse(
    val id: Long,
    val name: String,
    val email: String,
    val updatedAt: LocalDateTime?,
    val createdAt: LocalDateTime?
) {
    companion object {
        fun toResponse(result: UserDetailResult): FindUserResponse =
            FindUserResponse(result.id, result.name, result.email, result.updatedAt, result.createdAt)
    }
}