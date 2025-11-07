package io.nhaiden.mailtaggerapi

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class MailtaggerApiApplication

fun main(args: Array<String>) {
    runApplication<MailtaggerApiApplication>(*args)
}
