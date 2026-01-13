# Kotlin DSL study

2026-01-12

## Sample to beginning in Java

```java
public record Client(
        String firstName,
        String lastName,
        Company company,
        Bluesky bluesky,
        LocalDate dateOfBirth
) {
}

public record Company(
        String name,
        String city
) {
}

public record Bluesky(String handle) {
}

public class Sample {

    public static void main(String[] args) {
        final var client = new Client(
                "Jean",
                "DUPOND",
                new Company(
                        "Company",
                        "Town"
                ),
                new Bluesky(
                        "@jeandupond.bsky.social"
                ),
                LocalDate.of(2002, Month.MARCH, 20)
        );

        System.out.printf("Created client is : %s%n", client);
    }
}
```

## Conversion to kotlin

```kotlin
fun main() {

}
```

- Copy the code inside the Java `main` method
- Paste it in the previous kotlin `main` function
- Accept the conversion to kotlin

![Kotlin conversion acceptation](kotlin_conversion_acceptation.png)

```kotlin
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
```

## Use string template in `println`

```kotlin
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

    println("Created client is : $client")
}
```

## Add `print` method extension on `Client`

```kotlin
fun Client.print(): String {
    return this.bluesky().handle() + " " + this.company().name()
}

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

    println("Created client is : ${client.print()}")
}
```

## Transform `print` method extension to a property extension

```kotlin
val Client.print: String
    get() =  this.bluesky().handle() + " " + this.company().name()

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

    println("Created client is : ${client.print}")
}
```

## Convert string concatenation to string template

```kotlin
val Client.print: String
    get() = "${this.bluesky().handle()} ${this.company().name()}"
```

## Remove unnecessary `this`

```kotlin
val Client.print: String
    get() = "${bluesky().handle()} ${company().name()}"
```

## Create function `createClient` that take a lambda as parameter of type consumer of `ClientBuilder`

[Functional (SAM) interfaces](https://kotlinlang.org/docs/fun-interfaces.html)

```kotlin
fun createClient(consumer: Consumer<ClientBuilder>): Client {
    TODO("Not yet implemented")
}

class ClientBuilder {

}

fun main() {
    val client = createClient {

    }

    println("Created client is : ${client.print}")
}
```

## Implements function `createClient` and `ClientBuilder`

```kotlin
fun createClient(consumer: Consumer<ClientBuilder>): Client {
    val builder = ClientBuilder()
    consumer.accept(builder)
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
```

## Use `createClient`

```kotlin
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
```

## Use function type instead of `Consumer<T>` functional interface

```kotlin
fun createClient(consumer: (ClientBuilder) -> Unit): Client {
    val builder = ClientBuilder()
    consumer(builder)
    return builder.build()
}
```

## Change lambda signature to lambda signature with receiver

[Function literals with receiver](https://kotlinlang.org/docs/lambdas.html#function-literals-with-receiver)

```kotlin
fun createClient(consumer: ClientBuilder.() -> Unit): Client {
    val builder = ClientBuilder()
    consumer(builder)
    return builder.build()
}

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
```

## Add `bluesky` block to build and set `Bluesky` using `apply()` method

```kotlin
class ClientBuilder {
    var firstName: String? = null
    var lastName: String? = null
    private var bluesky: Bluesky? = null
    var company: Company? = null
    var dateOfBirth: LocalDate? = null

    fun bluesky(block: BlueskyBuilder.() -> Unit) {
        bluesky = BlueskyBuilder().apply(block).build()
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
```

## Add `compagny` block to build and set `Compagny` using `apply()` method

```kotlin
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

class CompanyBuilder {
    var name: String? = null

    var city: String? = null

    fun builc(): Company {
        return Company(name, city)
    }

}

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
```

## Manage date of birth with infix

```kotlin
infix fun Int.March(n: Int): LocalDate = LocalDate.of(this, Month.MARCH, n)

val Client.print: String
    get() = "${bluesky().handle()} ${company().name()} ${dateOfBirth()?.toString() ?: ""}"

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
        dateOfBirth = 2003 March 20
    }

    println("Created client is : ${client.print}")
}
```