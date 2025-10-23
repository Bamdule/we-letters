package io.spring.bam.adapter.inbound.config.security

import com.fasterxml.jackson.databind.ObjectMapper
import io.spring.bam.application.port.outbound.auth.TokenProviderPort
import org.springframework.boot.autoconfigure.security.servlet.PathRequest
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.builders.WebSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.SecurityFilterChain
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter

@Configuration
@EnableWebSecurity
class SecurityConfig(
    private val tokenProviderPort: TokenProviderPort,
    private val objectMapper: ObjectMapper,
) {

    private val publicEndpoints = arrayOf(
        "/api/auth/**",
        "/docs/**",
    )

    @Bean
    fun passwordEncoder(): PasswordEncoder {
        return BCryptPasswordEncoder()
    }


    @Bean
    fun securityFilterChain(http: HttpSecurity): SecurityFilterChain {
        http
            .csrf { it.disable() } // CSRF 비활성화 (REST API이므로)
            .httpBasic { it.disable() } // HTTP Basic 인증 비활성화
            .sessionManagement { it.sessionCreationPolicy(SessionCreationPolicy.STATELESS) } // 세션 사용 안함
            .authorizeHttpRequests { auth ->
                auth
                    .requestMatchers(*publicEndpoints).permitAll() // '/api/auth/'로 시작하는 모든 요청은 인증 없이 허용
                    .anyRequest().authenticated() // 그 외 모든 요청은 인증 필요
            }
            .addFilterBefore(
                JwtAuthenticationFilter(tokenProviderPort, objectMapper),
                UsernamePasswordAuthenticationFilter::class.java
            )

        return http.build()
    }

    /**
     * 정적 리소스 경로 인증 제외
     */
    @Bean
    fun webSecurityCustomizer(): WebSecurityCustomizer {
        return WebSecurityCustomizer { web: WebSecurity? ->
            web!!.ignoring()
                .requestMatchers(PathRequest.toStaticResources().atCommonLocations())
                .requestMatchers(
                    "/fonts/**",  // 폰트
                    "/docs/**" // API specs. (swagger, restdocs)
                )
        }
    }
}