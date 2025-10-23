package io.spring.bam.adapter.inbound.web.dto.common

import com.fasterxml.jackson.annotation.JsonInclude

@JsonInclude(JsonInclude.Include.NON_NULL)
data class ApiResponse<T>(
    val result: Result,
    val data: T? = null,
    val error: ErrorResponse? = null
) {
    companion object {
        fun <T> success(data: T): ApiResponse<T> = ApiResponse(Result.SUCCESS, data = data)
        fun success(): ApiResponse<Map<String, String>> = ApiResponse(Result.SUCCESS, data = mapOf("msg" to "완료되었습니다"))
        fun error(error: ErrorResponse) = ApiResponse<Void>(Result.ERROR, error = error)
    }

    enum class Result {
        SUCCESS,
        ERROR
    }
}