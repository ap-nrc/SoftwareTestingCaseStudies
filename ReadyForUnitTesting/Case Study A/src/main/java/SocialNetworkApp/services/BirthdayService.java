package main.java.SocialNetworkApp.services;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public final class BirthdayService {

    public static long daysUntilNextBirthday(
            LocalDate dob,
            LocalDate today
    ) {
        LocalDate next = dob.withYear(today.getYear());
        if (!next.isAfter(today)) {
            next = next.plusYears(1);
        }
        return ChronoUnit.DAYS.between(today, next);
    }
}