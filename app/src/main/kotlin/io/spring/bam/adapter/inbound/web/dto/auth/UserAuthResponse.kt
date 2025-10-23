package io.spring.bam.adapter.inbound.web.dto.auth

import io.spring.bam.application.dto.auth.TokenResult
import io.spring.bam.application.dto.auth.UserSignUpResult
import java.time.LocalDateTime


data class UserSignUpResponse(
    val id: Long,
    val name: String,
    val email: String,
    val createdAt: LocalDateTime?
) {
    companion object {
        fun from(result: UserSignUpResult): UserSignUpResponse {
            return UserSignUpResponse(result.id, result.name, result.email, result.createdAt)
        }
    }
}

data class UserTokenResponse(
    val accessToken: String,
    val accessTokenExpiresIn: Long,
    val refreshToken: String,
    val refreshTokenExpiresIn: Long
) {
    companion object {
        fun from(result: TokenResult) =
            UserTokenResponse(
                accessToken = result.accessToken,
                result.accessTokenExpiresIn,
                result.refreshToken,
                result.refreshTokenExpiresIn
            )
    }
}


