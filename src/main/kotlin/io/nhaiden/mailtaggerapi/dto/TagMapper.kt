package io.nhaiden.mailtaggerapi.dto
import io.nhaiden.mailtaggerapi.model.Email
import io.nhaiden.mailtaggerapi.model.Tag

fun Tag.toDto(): TagDto = TagDto(
    id = id,
    name = name,
    createdAt = createdAt,
    updatedAt = updatedAt
)

fun Tag.toWithEmailsDto(): TagWithEmailsDto = TagWithEmailsDto(
    id = id,
    name = name,
    createdAt = createdAt,
    updatedAt = updatedAt,
    emails = emails.map { it.toSummaryDto() }.toSet()
)

fun Email.toSummaryDto(): EmailSummaryDto = EmailSummaryDto(
    id = id,
    subject = subject,
    fromAddress = fromAddress
)

fun CreateTagRequestDto.toEntity(): Tag = Tag().apply {
    name = this@toEntity.name
}