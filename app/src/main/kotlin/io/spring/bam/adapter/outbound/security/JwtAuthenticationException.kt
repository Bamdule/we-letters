package io.spring.bam.adapter.outbound.security

import org.springframework.security.core.AuthenticationException

class JwtAuthenticationException(message: String) : AuthenticationException(message)