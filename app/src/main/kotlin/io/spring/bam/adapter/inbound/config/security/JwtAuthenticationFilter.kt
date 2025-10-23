package io.spring.bam.adapter.inbound.config.security

import com.fasterxml.jackson.databind.ObjectMapper
import io.spring.bam.adapter.outbound.security.JwtAuthenticationException
import io.spring.bam.application.port.outbound.auth.TokenProviderPort
import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.http.MediaType
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.filter.OncePerRequestFilter
import java.io.IOException

class JwtAuthenticationFilter(
    private val tokenProviderPort: TokenProviderPort,
    private val objectMapper: ObjectMapper // JSON 변환을 위해 ObjectMapper 주입
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {

        try {
            val token = resolveToken(request)

            if (token != null && tokenProviderPort.validateToken(token)) {
                val authentication = tokenProviderPort.getAuthentication(token)
                SecurityContextHolder.getContext().authentication = authentication
            }

            filterChain.doFilter(request, response)
        } catch (e: JwtAuthenticationException) {
            logger.warn(e.message)
            setErrorResponse(response, 401, "INVALID_TOKEN", e.message ?: "Invalid Token")
        } catch (e: Exception) {
            logger.error("Unhandled exception in JwtAuthenticationFilter", e)
            setErrorResponse(response, 500, "INTERNAL_SERVER_ERROR", "Internal Server Error")
        }
    }

    private fun resolveToken(request: HttpServletRequest): String? {
        val bearerToken = request.getHeader("Authorization")
        return if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
            bearerToken.substring(7)
        } else {
            null
        }
    }

    private fun setErrorResponse(response: HttpServletResponse, status: Int, code: String, message: String) {
        response.status = status
        response.contentType = MediaType.APPLICATION_JSON_VALUE
        response.characterEncoding = "UTF-8"

        val errorResponse = mapOf(
            "code" to code,
            "message" to message
        )

        try {
            response.writer.write(objectMapper.writeValueAsString(errorResponse))
        } catch (e: IOException) {
            logger.error("Error writing error response", e)
        }
    }

}