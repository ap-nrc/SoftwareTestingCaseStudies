package main.java.SocialNetworkApp.services;

import java.time.LocalDate;
import java.time.Period;

public final class AgePolicy {

    public static boolean isInPast(LocalDate dob, LocalDate today) {
        return dob.isBefore(today);
    }

    public static boolean isBetween18And100(LocalDate dob, LocalDate today) {
        int age = Period.between(dob, today).getYears();
        return age >= 18 && age <= 100;
    }
}