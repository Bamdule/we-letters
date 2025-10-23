package io.spring.bam.application.dto.user

data class FindUserQuery(val id: Long)

data class FindUserLoginQuery(val email: String)

data class CheckDuplicateUserQuery(val email: String)
