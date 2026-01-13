package study

import study.koltin.dsl.model.Bluesky
import study.koltin.dsl.model.Company

fun main() {
    val client = createClient {
        firstName = "Jean"
        lastName = "DUPOND"
        company = Company(
            "Company",
            "Town"
        )
        bluesky = Bluesky(
            "@jeandupond.bsky.social"
        )
    }

    println("Created client is : ${client.print}")
}