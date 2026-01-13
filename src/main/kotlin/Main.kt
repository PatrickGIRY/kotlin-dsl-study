package study

import study.koltin.dsl.model.Company

fun main() {
    val client = createClient {
        firstName = "Jean"
        lastName = "DUPOND"
        company = Company(
            "Company",
            "Town"
        )
        bluesky {
            handler = "@jeandupond.bsky.social"
        }
    }

    println("Created client is : ${client.print}")
}