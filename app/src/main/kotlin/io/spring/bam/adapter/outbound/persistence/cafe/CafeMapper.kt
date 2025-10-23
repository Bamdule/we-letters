package io.spring.bam.adapter.outbound.persistence.cafe

import io.spring.bam.application.domain.cafe.Cafe
import org.springframework.stereotype.Component

@Component
class CafeMapper {

    fun toDomain(entity: CafeEntity): Cafe {
        return Cafe(
        )
    }

    fun toEntity(domain: Cafe): CafeEntity {
        return CafeEntity(
            id = null,
            name = "",
            contact = "",
            mainImageUrl = ""
        )
    }
}