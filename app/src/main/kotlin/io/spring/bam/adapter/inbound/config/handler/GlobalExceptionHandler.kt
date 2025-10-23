package io.spring.bam.adapter.inbound.config.handler

import io.github.oshai.kotlinlogging.KotlinLogging
import io.spring.bam.adapter.inbound.web.dto.common.ErrorResponse
import io.spring.bam.adapter.inbound.web.dto.common.FieldErrorDetail
import io.spring.bam.application.common.exception.BusinessException
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.util.*

@RestControllerAdvice
class GlobalExceptionHandler {

    private val logger = KotlinLogging.logger {}

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleMethodArgumentNotValidException(e: HttpMessageNotReadableException): ResponseEntity<ErrorResponse> {

        val response = ErrorResponse(
            code = "INVALID_INPUT_VALUE",
            message = "입력값이 유효하지 않습니다."
        )
        return ResponseEntity.badRequest().body(response)
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleMethodArgumentNotValidException(e: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val fieldErrors = e.bindingResult.fieldErrors.map {
            FieldErrorDetail(
                field = it.field,
                value = it.rejectedValue,
                reason = it.defaultMessage ?: "No message"
            )
        }
        val response = ErrorResponse(
            code = "INVALID_INPUT_VALUE",
            message = "입력값이 유효하지 않습니다.",
            errors = fieldErrors
        )
        return ResponseEntity.badRequest().body(response)
    }

    @ExceptionHandler(BusinessException::class)
    fun handleBusinessException(e: BusinessException): ResponseEntity<ErrorResponse> {
        logger.warn { "[BusinessException] code: ${e.errorCode}, message: ${e.message}" }
        val response = ErrorResponse(code = e.errorCode, message = e.message)
        return ResponseEntity.status(e.httpStatus).body(response)
    }

    @ExceptionHandler(Exception::class)
    fun handleException(e: Exception): ResponseEntity<ErrorResponse> {
        val errorId = UUID.randomUUID().toString()
        logger.error(e) { "Unhandled Exception (errorId: $errorId) - ${e.message}" }

        val response = ErrorResponse(
            code = "INTERNAL_SERVER_ERROR",
            message = "서버에 문제가 발생했습니다. (에러 ID: $errorId)"
        )
        return ResponseEntity.internalServerError().body(response)
    }
}
