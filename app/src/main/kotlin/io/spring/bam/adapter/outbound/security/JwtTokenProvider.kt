package io.spring.bam.adapter.outbound.security

import io.github.oshai.kotlinlogging.KotlinLogging
import io.jsonwebtoken.*
import io.jsonwebtoken.io.Decoders
import io.jsonwebtoken.security.Keys.hmacShaKeyFor
import io.jsonwebtoken.security.SignatureException
import io.spring.bam.adapter.inbound.config.security.CustomUserDetails
import io.spring.bam.application.dto.auth.GenerateTokenCommand
import io.spring.bam.application.dto.auth.TokenResult
import io.spring.bam.application.port.outbound.auth.TokenProviderPort
import org.springframework.beans.factory.annotation.Value
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.Authentication
import org.springframework.stereotype.Component
import java.util.*

@Component
class JwtTokenProvider(
    @param:Value("\${jwt.secret}") private val secretKey: String
) : TokenProviderPort {
    private val logger = KotlinLogging.logger {}

    // HMAC-SHA 키 생성
    private val key = hmacShaKeyFor(Decoders.BASE64.decode(secretKey))
    private val accessTokenExpirationMillis: Long = 1000 * 60 * 60 // 1시간
    private val refreshTokenExpirationMillis: Long = 24 * 1000 * 60 * 60 // 24시간

    override fun generateToken(generateTokenCommand: GenerateTokenCommand): TokenResult {

        val accessTokenExpiresAt = Date(System.currentTimeMillis() + accessTokenExpirationMillis)
        val accessToken = Jwts.builder()
            .setSubject(generateTokenCommand.id.toString())
            .claim("purpose", "access")
            .claim("role", "USER")
            .setIssuedAt(Date())
            .setExpiration(accessTokenExpiresAt)
            .signWith(key, SignatureAlgorithm.HS256)
            .compact()

        val refreshTokenExpiresAt = Date(System.currentTimeMillis() + refreshTokenExpirationMillis)
        val refreshToken = Jwts.builder()
            .claim("purpose", "refresh")
            .setSubject(generateTokenCommand.id.toString())
            .setIssuedAt(Date())
            .setExpiration(refreshTokenExpiresAt)
            .signWith(key, SignatureAlgorithm.HS256)
            .compact()

        return TokenResult(
            accessToken = accessToken,
            accessTokenExpiresIn = toSeconds(accessTokenExpirationMillis),
            refreshToken = refreshToken,
            refreshTokenExpiresIn = toSeconds(refreshTokenExpirationMillis)
        )
    }

    override fun refreshToken(token: String) {
        TODO("Not yet implemented")
    }

    override fun validateToken(token: String): Boolean {
        try {
            parseClaims(token)
            return true
        } catch (e: SignatureException) {
            throw JwtAuthenticationException("Invalid JWT signature")
        } catch (e: MalformedJwtException) {
            throw JwtAuthenticationException("Invalid JWT token")
        } catch (e: ExpiredJwtException) {
            throw JwtAuthenticationException("Expired JWT token")
        } catch (e: UnsupportedJwtException) {
            throw JwtAuthenticationException("Unsupported JWT token")
        } catch (e: IllegalArgumentException) {
            throw JwtAuthenticationException("JWT claims string is empty")
        }
    }


    override fun getAuthentication(token: String): Authentication? {
        val claims = parseClaims(token)

        val role = claims.get("role", String::class.java)

        val userDetails = CustomUserDetails(
            userId = claims.subject.toLong(),
            role = role
        )

        return UsernamePasswordAuthenticationToken(userDetails, "", userDetails.authorities)
    }

    private fun parseClaims(token: String): Claims {
        return Jwts.parserBuilder()
            .setSigningKey(key)
            .build()
            .parseClaimsJws(token)
            .body
    }
}

private fun toSeconds(accessTokenExpiresIn: Long): Long = accessTokenExpiresIn / 1000