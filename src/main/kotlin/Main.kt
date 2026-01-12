package study

import study.koltin.dsl.model.Bluesky
import study.koltin.dsl.model.Client
import study.koltin.dsl.model.Company
import java.time.LocalDate
import java.time.Month

fun main() {
    val client = Client(
        "Jean",
        "DUPOND",
        Company(
            "Company",
            "Town"
        ),
        Bluesky(
            "@jeandupond.bsky.social"
        ),
        LocalDate.of(2002, Month.MARCH, 20)
    )

    System.out.printf("Created client is : %s%n", client)
}