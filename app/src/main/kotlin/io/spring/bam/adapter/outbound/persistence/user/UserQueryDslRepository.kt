package io.spring.bam.adapter.outbound.persistence.user

import io.spring.bam.adapter.outbound.persistence.user.QUserEntity.Companion.userEntity
import com.querydsl.jpa.impl.JPAQueryFactory
import org.springframework.stereotype.Repository

@Repository
class UserQueryDslRepository(private val queryFactory: JPAQueryFactory) {

    fun findAll(): List<UserEntity> =
        queryFactory.select(userEntity)
            .from(userEntity)
            .limit(30)
            .fetch()
}