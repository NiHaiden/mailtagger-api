package io.nhaiden.mailtaggerapi.dto

import jakarta.validation.constraints.NotBlank

data class CreateTagRequestDto(
    @field:NotBlank
    val name: String
)

data class UpdateTagRequestDto(
    @field:NotBlank
    val name: String
)