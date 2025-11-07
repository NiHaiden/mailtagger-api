package io.nhaiden.mailtaggerapi.dto

import java.time.Instant

data class EmailDto(
    val id: String,
    val subject: String,
    val fromAddress: String,
    val content: String,
    val createdAt: Instant,
    val updatedAt: Instant,
    val tags: Set<TagDto>
)
