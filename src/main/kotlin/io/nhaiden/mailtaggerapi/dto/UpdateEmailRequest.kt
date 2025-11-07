package io.nhaiden.mailtaggerapi.dto

import jakarta.validation.constraints.NotBlank

data class UpdateEmailRequest(
    @field:NotBlank
    val subject: String?,

    val fromAddress: String?,

    val content: String?,

    val tagIds: Set<String>?
)