package io.spring.bam.adapter.inbound.web.controller

import io.spring.bam.adapter.inbound.config.security.CustomUserDetails
import io.spring.bam.adapter.inbound.web.dto.common.ApiResponse
import io.spring.bam.adapter.inbound.web.dto.user.FindUserResponse
import io.spring.bam.application.dto.user.FindUserQuery
import io.spring.bam.application.port.inbound.user.UserUseCase
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RequestMapping("/api/v1/users")
@RestController
class UserController(private val userUseCase: UserUseCase) {

    @GetMapping("/me")
    fun findUser(@AuthenticationPrincipal userDetails: CustomUserDetails): ApiResponse<FindUserResponse> {
        val result = userUseCase.find(FindUserQuery(userDetails.userId))
        return ApiResponse.success(FindUserResponse.toResponse(result))
    }
}