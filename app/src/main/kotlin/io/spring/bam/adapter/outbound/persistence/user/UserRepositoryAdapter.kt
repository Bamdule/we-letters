package io.spring.bam.adapter.outbound.persistence.user

import io.spring.bam.application.domain.user.User
import io.spring.bam.application.dto.user.CheckDuplicateUserQuery
import io.spring.bam.application.dto.user.FindUserLoginQuery
import io.spring.bam.application.dto.user.FindUserQuery
import io.spring.bam.application.port.outbound.user.UserCommandPort
import io.spring.bam.application.port.outbound.user.UserQueryPort
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Repository

@Repository
class UserRepositoryAdapter(
    private val userRepository: UserJpaRepository,
    private val userQueryDslRepository: UserQueryDslRepository,
    private val userMapper: UserMapper
) : UserQueryPort, UserCommandPort {

    override fun find(query: FindUserQuery): User? {
        return userRepository.findByIdOrNull(query.id)?.let { userMapper.toDomain(it) }
    }

    override fun findLogin(query: FindUserLoginQuery): User? =
        userRepository.findByEmail(query.email)?.let { userMapper.toDomain(it) }


    override fun findAll(): List<User> = userQueryDslRepository.findAll().stream().map(userMapper::toDomain).toList()

    override fun existsBy(query: CheckDuplicateUserQuery): Boolean =
        userRepository.existsByEmail(query.email)


    override fun create(user: User): User {
        val entity = userMapper.toEntity(user)
        return userRepository.save(entity)
            .let { userMapper.toDomain(it) }
    }
}