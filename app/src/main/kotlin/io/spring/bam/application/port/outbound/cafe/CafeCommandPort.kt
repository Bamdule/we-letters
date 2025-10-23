package io.spring.bam.application.port.outbound.cafe

import io.spring.bam.application.domain.cafe.Cafe

interface CafeCommandPort {
    fun create(cafe: Cafe): Cafe
}