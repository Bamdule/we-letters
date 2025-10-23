package io.spring.bam.adapter.outbound.persistence.cafe

import io.spring.bam.application.domain.cafe.Cafe
import io.spring.bam.application.port.outbound.cafe.CafeCommandPort
import org.springframework.stereotype.Repository

@Repository
class CafeRepositoryAdapter(
    private val cafeJpaRepository: CafeJpaRepository,
    private val cafeMapper: CafeMapper
) : CafeCommandPort {
    override fun create(cafe: Cafe): Cafe {
        return cafeJpaRepository.save(cafeMapper.toEntity(cafe))
            .let { newEntity ->
                cafeMapper.toDomain(newEntity)
            }
    }
}