package io.nhaiden.mailtaggerapi.rest
import io.nhaiden.mailtaggerapi.dto.*
import io.nhaiden.mailtaggerapi.repository.TagRepository
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*
import org.springframework.web.server.ResponseStatusException

@RestController
@RequestMapping("/api/v1/tags")
class TagController(
    private val tagRepository: TagRepository
) {

    @GetMapping
    fun getAllTags(): List<TagDto> {
        return tagRepository.findAll().map { it.toDto() }
    }

    @GetMapping("/{id}")
    fun getTagById(@PathVariable id: String): TagDto {
        return tagRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Tag not found") }
            .toDto()
    }

    @GetMapping("/{id}/with-emails")
    fun getTagWithEmails(@PathVariable id: String): TagWithEmailsDto {
        return tagRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Tag not found") }
            .toWithEmailsDto()
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createTag(@Valid @RequestBody request: CreateTagRequestDto): TagDto {
        val tag = request.toEntity()
        println("Creating tag")
        return tagRepository.save(tag).toDto()
    }

    @PutMapping("/{id}")
    fun updateTag(
        @PathVariable id: String,
        @Valid @RequestBody request: UpdateTagRequestDto
    ): TagDto {
        val tag = tagRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND, "Tag not found") }

        tag.name = request.name

        return tagRepository.save(tag).toDto()
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deleteTag(@PathVariable id: String) {
        if (!tagRepository.existsById(id)) {
            throw ResponseStatusException(HttpStatus.NOT_FOUND, "Tag not found")
        }
        tagRepository.deleteById(id)
    }
}