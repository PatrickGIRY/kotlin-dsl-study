package study

import study.koltin.dsl.model.Bluesky
import study.koltin.dsl.model.Client
import study.koltin.dsl.model.Company
import java.time.LocalDate
import java.time.Month

val Client.print: String
    get() = "${bluesky().handle()} ${company().name()} ${dateOfBirth()?.toString() ?: ""}"

fun createClient(consumer: ClientBuilder.() -> Unit): Client {
    val builder = ClientBuilder()
    consumer(builder)
    return builder.build()
}

class ClientBuilder {
    var firstName: String? = null
    var lastName: String? = null
    private var bluesky: Bluesky? = null
    private var company: Company? = null
    var dateOfBirth: LocalDate? = null

    fun bluesky(block: BlueskyBuilder.() -> Unit) {
        bluesky = BlueskyBuilder().apply(block).build()
    }

    fun company(block: CompanyBuilder.() -> Unit) {
        company = CompanyBuilder().apply(block).builc()
    }

    fun build(): Client {
        return Client(firstName, lastName, company, bluesky, dateOfBirth)
    }
}

class BlueskyBuilder {

    var handler: String? = null

    fun build(): Bluesky {
        return Bluesky(handler)
    }
}


class CompanyBuilder {
    var name: String? = null

    var city: String? = null

    fun builc(): Company {
        return Company(name, city)
    }

}

infix fun Int.March(n: Int): LocalDate = LocalDate.of(this, Month.MARCH, n)

