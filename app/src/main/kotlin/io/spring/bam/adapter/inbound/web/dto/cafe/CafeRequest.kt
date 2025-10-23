package io.spring.bam.adapter.inbound.web.dto.cafe

import io.spring.bam.application.dto.cafe.CreateCafeCommand
import jakarta.validation.constraints.NotBlank


data class CreateCafeRequest(
    @field:NotBlank(message = "Name is required")
    val name: String?,
    val contact: String?
) {
    fun toCommand() = CreateCafeCommand(
        name = name!!,
        contact = contact,
        mainImageUrl = null,
        streetAddress = null,
        detail = null,
        postalCode = null
    )
}