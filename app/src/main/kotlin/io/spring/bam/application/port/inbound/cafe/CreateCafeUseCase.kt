package io.spring.bam.application.port.inbound.cafe

import io.spring.bam.application.dto.cafe.CreateCafeCommand

interface CreateCafeUseCase {
    fun create(createCafeCommand: CreateCafeCommand): Long
}