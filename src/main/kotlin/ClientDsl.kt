package study

import study.koltin.dsl.model.Client
import java.util.function.Consumer

val Client.print: String
    get() = "${bluesky().handle()} ${company().name()}"

fun createClient(consumer: Consumer<ClientBuilder>): Client {
    TODO("Not yet implemented")
}

class ClientBuilder {

}
