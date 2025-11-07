package io.nhaiden.mailtaggerapi.rest

import io.nhaiden.mailtaggerapi.dto.CreateEmailRequestDto
import io.nhaiden.mailtaggerapi.dto.EmailDto
import io.nhaiden.mailtaggerapi.dto.UpdateEmailRequest
import io.nhaiden.mailtaggerapi.dto.toDto
import io.nhaiden.mailtaggerapi.dto.toEntity
import io.nhaiden.mailtaggerapi.repository.EmailRepository
import io.nhaiden.mailtaggerapi.repository.TagRepository
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/emails")
class EmailController(
    private val emailRepository: EmailRepository,
    private val tagRepository: TagRepository
) {

    @GetMapping
    fun getAllEmails(): List<EmailDto> {
        return emailRepository.findAll().map { it.toDto() }
    }

    @GetMapping("/{id}")
    fun getEmailById(@PathVariable id: String): EmailDto {
        return emailRepository.findById(id)
            .orElseThrow()
            .toDto()
    }

    @PostMapping
    fun createEmail(@Valid @RequestBody request: CreateEmailRequestDto): EmailDto {
        val email = request.toEntity()

        if (request.tagIds.isNotEmpty()) {
            email.tags = tagRepository.findAllById(request.tagIds).toMutableSet()
        }

        return emailRepository.save(email).toDto()
    }

    @PutMapping("/{id}")
    fun updateEmail(
        @PathVariable id: String,
        @Valid @RequestBody request: UpdateEmailRequest
    ): EmailDto {
        val email = emailRepository.findById(id).orElseThrow()

        request.subject?.let { email.subject = it }
        request.fromAddress?.let { email.fromAddress = it }
        request.content?.let { email.content = it }
        request.tagIds?.let {
            email.tags = tagRepository.findAllById(it).toMutableSet()
        }

        return emailRepository.save(email).toDto()
    }
}