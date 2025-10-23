package io.spring.bam.adapter.outbound.persistence.cafe

import org.springframework.data.jpa.repository.JpaRepository

interface CafeJpaRepository : JpaRepository<CafeEntity, Long> {
}