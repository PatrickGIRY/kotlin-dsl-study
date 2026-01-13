package study

fun main() {
    val client = createClient {
        firstName = "Jean"
        lastName = "DUPOND"
        company {
            name = "Company"
            city = "Town"
        }
        bluesky {
            handler = "@jeandupond.bsky.social"
        }
    }

    println("Created client is : ${client.print}")
}