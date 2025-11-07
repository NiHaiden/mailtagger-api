package io.nhaiden.mailtaggerapi.dto

import jakarta.validation.constraints.NotBlank

data class CreateEmailRequestDto(
    @field:NotBlank
    val subject: String,

    @field:NotBlank
    val fromAddress: String,

    @field:NotBlank
    val content: String,

    val tagIds: Set<String> = emptySet()
)