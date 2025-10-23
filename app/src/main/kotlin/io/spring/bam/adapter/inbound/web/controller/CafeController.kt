package io.spring.bam.adapter.inbound.web.controller

import io.spring.bam.adapter.inbound.web.dto.cafe.CreateCafeRequest
import io.spring.bam.adapter.inbound.web.dto.common.ApiResponse
import io.spring.bam.application.port.inbound.cafe.CreateCafeUseCase
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RequestMapping("/api/v1/cafes")
@RestController
class CafeController(private val cafeCreateUseCase: CreateCafeUseCase) {

    @PostMapping
    fun createCafe(@RequestBody createCafeRequest: CreateCafeRequest): ApiResponse<Long> {
        return cafeCreateUseCase.create(createCafeRequest.toCommand())
            .let { ApiResponse.success(it) }
    }

}