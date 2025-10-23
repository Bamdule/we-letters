package io.spring.bam.application.dto.auth

data class UserSignUpCommand(val name: String, val email: String, val password: String)
data class UserLoginCommand(val email: String, val password: String)
