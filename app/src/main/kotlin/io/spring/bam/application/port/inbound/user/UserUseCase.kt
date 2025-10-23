package io.spring.bam.application.port.inbound.user

import io.spring.bam.application.dto.user.FindUserQuery
import io.spring.bam.application.dto.user.UserDetailResult

interface UserUseCase {
    fun find(query: FindUserQuery): UserDetailResult
}