package io.nhaiden.mailtaggerapi.dto

import java.time.Instant

data class TagDto(
    val id: String,
    val name: String,
    val createdAt: Instant,
    val updatedAt: Instant
)

data class TagWithEmailsDto(
    val id: String,
    val name: String,
    val createdAt: Instant,
    val updatedAt: Instant,
    val emails: Set<EmailSummaryDto>
)

data class EmailSummaryDto(
    val id: String,
    val subject: String,
    val fromAddress: String
)