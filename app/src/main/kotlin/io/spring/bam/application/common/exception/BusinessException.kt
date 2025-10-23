package io.spring.bam.application.common.exception

import org.springframework.http.HttpStatus

abstract class BusinessException(
    val httpStatus: HttpStatus,
    val errorCode: String,
    override val message: String
) : RuntimeException(message)