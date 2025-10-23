package io.spring.bam.adapter.inbound.web.controller

import io.spring.bam.adapter.inbound.web.dto.common.ApiResponse
import org.springframework.web.bind.annotation.*

@RequestMapping("/api/samples")
@RestController
class SampleController {

    @GetMapping("/{sampleId}")
    fun findSample(@PathVariable sampleId: Long): ApiResponse<FindSampleResponse> {
        val response = FindSampleResponse(sampleId, "sample", "${sampleId}@email.com")
        return ApiResponse.success(response)
    }

    @GetMapping
    fun findSampleList(@RequestParam email: String): ApiResponse<FindSampleListResponse> {
        val sampleList = listOf(FindSampleListResponse.SampleItem(1L, "Found Sample", email))
        return ApiResponse.success(FindSampleListResponse(sampleList))
    }

    @PostMapping
    fun createSample(@RequestBody request: CreateSampleRequest): ApiResponse<CreateSampleResponse> {
        val response = CreateSampleResponse(1L, request.name, request.email)
        return ApiResponse.success(response)
    }

    @DeleteMapping("/{sampleId}")
    fun deleteSample(@PathVariable sampleId: Long) {
        // 삭제 로직
    }
}

// --- DTOs ---
data class FindSampleResponse(val id: Long, val name: String, val email: String)
data class FindSampleListResponse(val sampleList: List<SampleItem>) {
    data class SampleItem(val id: Long, val name: String, val email: String)
}
data class CreateSampleRequest(val name: String, val email: String)
data class CreateSampleResponse(val id: Long, val name: String, val email: String)
