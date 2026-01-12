package study.koltin.dsl.model;

import java.time.LocalDate;

public record Client(
        String firstName,
        String lastName,
        Company company,
        Bluesky bluesky,
        LocalDate dateOfBirth
) {
}
