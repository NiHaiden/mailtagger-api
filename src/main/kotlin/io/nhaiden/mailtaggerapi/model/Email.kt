package io.nhaiden.mailtaggerapi.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.JoinTable
import jakarta.persistence.Lob
import jakarta.persistence.ManyToMany
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import org.hibernate.annotations.CreationTimestamp
import org.hibernate.validator.constraints.Length
import java.time.Instant

@Entity
class Email {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    lateinit var id: String

    @NotBlank
    @Length(max = 50000)
    lateinit var subject: String

    @NotBlank
    @Length(max = 50000)
    lateinit var fromAddress: String

    @NotBlank
    @Lob
    lateinit var content: String

    @CreationTimestamp
    @Column(updatable = false)
    lateinit var createdAt: Instant

    @CreationTimestamp
    lateinit var updatedAt: Instant

    @ManyToMany
    @JoinTable(
        name = "email_tags",
        joinColumns = [JoinColumn(name = "email_id")],
        inverseJoinColumns = [JoinColumn(name = "tag_id")]
    )
    var tags: MutableSet<Tag> = mutableSetOf()

}