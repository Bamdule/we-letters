package io.spring.bam.application.port.inbound.auth

import io.spring.bam.application.dto.auth.UserLoginCommand
import io.spring.bam.application.dto.auth.UserSignUpCommand
import io.spring.bam.application.dto.auth.UserSignUpResult
import io.spring.bam.application.dto.auth.TokenResult

interface UserAuthUseCase {
    fun signup(userSignUpCommand: UserSignUpCommand): UserSignUpResult
    fun login(userLoginCommand: UserLoginCommand) : TokenResult
}