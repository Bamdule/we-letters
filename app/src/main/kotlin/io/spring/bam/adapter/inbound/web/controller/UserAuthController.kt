package io.spring.bam.adapter.inbound.web.controller

import io.spring.bam.adapter.inbound.web.dto.auth.UserLoginRequest
import io.spring.bam.adapter.inbound.web.dto.auth.UserSignUpRequest
import io.spring.bam.adapter.inbound.web.dto.auth.UserSignUpResponse
import io.spring.bam.adapter.inbound.web.dto.auth.UserTokenResponse
import io.spring.bam.adapter.inbound.web.dto.common.ApiResponse
import io.spring.bam.application.port.inbound.auth.UserAuthUseCase
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RequestMapping("/api/auth")
@RestController
class UserAuthController(
    private val userAuthUseCase: UserAuthUseCase
) {
    @PostMapping("/sign-up")
    fun signUp(@Valid @RequestBody request: UserSignUpRequest): ApiResponse<UserSignUpResponse> {
        val result = userAuthUseCase.signup(request.toCommand())
        return ApiResponse.success(UserSignUpResponse.from(result))
    }

    @PostMapping("/sign-in")
    fun login(@Valid @RequestBody request: UserLoginRequest): ApiResponse<UserTokenResponse> {
        val token = userAuthUseCase.login(request.toCommand())
        return ApiResponse.success(UserTokenResponse.from(token))
    }
}