package io.nhaiden.mailtaggerapi.dto

import io.nhaiden.mailtaggerapi.model.Email
import io.nhaiden.mailtaggerapi.model.Tag

fun Email.toDto(): EmailDto = EmailDto(
    id = id,
    subject = subject,
    fromAddress = fromAddress,
    content = content,
    createdAt = createdAt,
    updatedAt = updatedAt,
    tags = tags.map { it.toTagDto() }.toSet()
)

fun Tag.toTagDto(): TagDto = TagDto(
    id = id,
    name = name,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun CreateEmailRequestDto.toEntity(): Email = Email().apply {
    subject = this@toEntity.subject
    fromAddress = this@toEntity.fromAddress
    content = this@toEntity.content
}