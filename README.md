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