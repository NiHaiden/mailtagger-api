package io.nhaiden.mailtaggerapi.repository

import io.nhaiden.mailtaggerapi.model.Tag
import org.springframework.data.jpa.repository.JpaRepository

interface TagRepository : JpaRepository<Tag, String> {
}