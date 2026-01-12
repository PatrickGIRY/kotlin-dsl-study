package study

import study.koltin.dsl.model.Bluesky
import study.koltin.dsl.model.Company

fun main() {
    val client = createClient { builder ->
        builder.firstName = "Jean"
        builder.lastName = "DUPOND"
        builder.company = Company(
            "Company",
            "Town"
        )
        builder.bluesky = Bluesky(
            "@jeandupond.bsky.social"
        )
    }

    println("Created client is : ${client.print}")
}