package main.java.SocialNetworkApp.domain;

import java.time.LocalDate;
import java.time.Period;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Member {

    private String email;
    private String firstName;
    private String lastName;
    private String home;
    private LocalDate dateOfBirth;

    private final Set<Member> friends = new HashSet<>();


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

    public String lastName() {
        return lastName;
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

    public Set<Member> friends() {
        return Collections.unmodifiableSet(friends);
    }

    public boolean isFriend(Member other) {
        return friends.contains(other);
    }

    public void removeFriend(Member other) {
        friends.remove(other);
    }


    public void setFirstName(String first) { this.firstName = first; }
    public void setLastName(String last) { this.lastName = last; }
    public void setHome(String home) { this.home = home;}

    public void setEmail(String newEmail) {
        this.email = newEmail;
    }

    public void setDateOfBirth(LocalDate newDateOfBirth) {
        this.dateOfBirth = newDateOfBirth;
    }

}
