package io.nhaiden.mailtaggerapi.repository

import io.nhaiden.mailtaggerapi.model.Email
import org.springframework.data.jpa.repository.JpaRepository

interface EmailRepository : JpaRepository<Email, String> {
}