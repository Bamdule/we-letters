package io.spring.bam.application.service.user

import io.spring.bam.application.common.exception.UserNotFoundException
import io.spring.bam.application.dto.user.FindUserQuery
import io.spring.bam.application.dto.user.UserDetailResult
import io.spring.bam.application.port.inbound.user.UserUseCase
import io.spring.bam.application.port.outbound.user.UserQueryPort
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class UserService(val userQueryPort: UserQueryPort) : UserUseCase {

    @Transactional(readOnly = true)
    override fun find(query: FindUserQuery): UserDetailResult =
        userQueryPort.find(query)
            ?.let {
                UserDetailResult(it.id!!, it.name, it.email, it.updatedAt, it.createdAt)
            } ?: throw UserNotFoundException(query.id.toString())
}