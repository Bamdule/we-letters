package io.spring.bam.application.dto.auth

import io.spring.bam.application.domain.user.User
import java.time.LocalDateTime

data class UserSignUpResult(
    val id: Long,
    val name: String,
    val email: String,
    val updatedAt: LocalDateTime?,
    val createdAt: LocalDateTime?
) {
    companion object {
        fun from(user: User) = UserSignUpResult(
            id = user.id!!,
            name = user.name,
            email = user.email,
            updatedAt = user.updatedAt,
            createdAt = user.createdAt
        )
    }
}

data class TokenResult(
    val accessToken: String,
    val accessTokenExpiresIn: Long,
    val refreshToken: String,
    val refreshTokenExpiresIn: Long
)