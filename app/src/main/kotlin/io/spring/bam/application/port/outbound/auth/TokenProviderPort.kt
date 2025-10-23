package io.spring.bam.application.port.outbound.auth

import io.spring.bam.application.dto.auth.GenerateTokenCommand
import io.spring.bam.application.dto.auth.TokenResult
import org.springframework.security.core.Authentication

interface TokenProviderPort {
    fun generateToken(generateTokenCommand: GenerateTokenCommand): TokenResult
    fun refreshToken(token: String)

    fun validateToken(token: String): Boolean
    fun getAuthentication(token: String): Authentication?
}