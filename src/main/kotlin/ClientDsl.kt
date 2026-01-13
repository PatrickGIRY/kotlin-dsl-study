package study

import study.koltin.dsl.model.Bluesky
import study.koltin.dsl.model.Client
import study.koltin.dsl.model.Company
import java.time.LocalDate

val Client.print: String
    get() = "${bluesky().handle()} ${company().name()}"

fun createClient(consumer: ClientBuilder.() -> Unit): Client {
    val builder = ClientBuilder()
    consumer(builder)
    return builder.build()
}

class ClientBuilder {
    var firstName: String? = null
    var lastName: String? = null
    var bluesky: Bluesky? = null
    var company: Company? = null
    var dateOfBirth: LocalDate? = null

    fun build(): Client {
        return Client(firstName, lastName, company, bluesky, dateOfBirth)
    }
}

