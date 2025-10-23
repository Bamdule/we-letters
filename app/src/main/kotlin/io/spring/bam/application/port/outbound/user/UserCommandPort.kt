package io.spring.bam.application.port.outbound.user

import io.spring.bam.application.domain.user.User

interface UserCommandPort {
    fun create(user: User): User
}