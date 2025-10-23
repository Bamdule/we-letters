package io.spring.bam.adapter.outbound.persistence.user

import io.spring.bam.application.domain.user.User
import org.springframework.stereotype.Component

@Component
class UserMapper() {
    fun toDomain(entity: UserEntity): User {
        return User(
            id = entity.id,
            email = entity.email,
            name = entity.name,
            password = entity.password,
            updatedAt = entity.updatedAt,
            createdAt = entity.createdAt
        )
    }

    fun toEntity(domain: User): UserEntity {
        return UserEntity(
            id = domain.id,
            email = domain.email,
            name = domain.name,
            password = domain.password
        )
    }
}