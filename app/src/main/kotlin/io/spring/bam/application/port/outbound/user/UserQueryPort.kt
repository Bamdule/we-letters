package io.spring.bam.application.port.outbound.user

import io.spring.bam.application.domain.user.User
import io.spring.bam.application.dto.user.CheckDuplicateUserQuery
import io.spring.bam.application.dto.user.FindUserLoginQuery
import io.spring.bam.application.dto.user.FindUserQuery

interface UserQueryPort {
    fun find(query: FindUserQuery): User?
    fun findLogin(query: FindUserLoginQuery): User?
    fun findAll(): List<User>
    fun existsBy(query: CheckDuplicateUserQuery): Boolean
}