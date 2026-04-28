package main.java.SocialNetworkApp.services;

import main.java.SocialNetworkApp.validation.EmailValidator;
import main.java.SocialNetworkApp.domain.Member;
import main.java.SocialNetworkApp.domain.MemberRepository;

import java.time.LocalDate;

public final class RegistrationService {

    public static RegistrationResult register(
            MemberRepository repository,
            String email,
            String first,
            String last,
            String home,
            LocalDate dob,
            LocalDate today
    ) {
        if (!EmailValidator.containsAtSymbol(email)) {
            return RegistrationResult.invalidEmail();
        }
        if (repository.contains(email)) {
            return RegistrationResult.emailExists();
        }
        if (!AgePolicy.isInPast(dob, today)) {
            return RegistrationResult.dateInFuture();
        }
        if (!AgePolicy.isBetween18And100(dob, today)) {
            return RegistrationResult.invalidAge();
        }
        repository.add(new Member(email, first, last, home, dob));
        return RegistrationResult.success();
    }
}