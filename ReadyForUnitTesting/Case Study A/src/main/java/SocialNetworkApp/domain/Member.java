package main.java.SocialNetworkApp.domain;

import java.time.LocalDate;
import java.time.Period;

public class Member {

    private final String email;
    private final String firstName;
    private final String lastName;
    private final String home;
    private final LocalDate dateOfBirth;

    public Member(
            String email,
            String firstName,
            String lastName,
            String home,
            LocalDate dateOfBirth
    ) {
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.home = home;
        this.dateOfBirth = dateOfBirth;
    }

    public String email() {
        return email;
    }

    public String fullName() {
        return firstName + " " + lastName;
    }

    public String home() {
        return home;
    }

    public LocalDate dateOfBirth() {
        return dateOfBirth;
    }

    public int ageOn(LocalDate date) {
        return Period.between(dateOfBirth, date).getYears();
    }
}
