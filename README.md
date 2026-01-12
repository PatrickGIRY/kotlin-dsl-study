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