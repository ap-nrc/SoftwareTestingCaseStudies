package test.java.SocialNetworkApp.services;

import static org.junit.jupiter.api.Assertions.*;

import main.java.SocialNetworkApp.domain.Member;
import main.java.SocialNetworkApp.domain.MemberRepository;
import main.java.SocialNetworkApp.services.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;


class RegistrationServiceTest {

    private final LocalDate today = LocalDate.of(2024, 4, 30);

    @Test
    @DisplayName("013 – Registration is rejected when email already exists")
    void test013_whenEmailAlreadyExists_thenRegistrationIsRejected() {
        MemberRepository repo = new MemberRepository();
        repo.add(new Member(
                "j.smith@hotmail.com",
                "John",
                "Smith",
                "Coleraine",
                LocalDate.of(2001, 10, 30)
        ));

        RegistrationResult result = RegistrationService.register(
                repo,
                "j.smith@hotmail.com",
                "X",
                "Y",
                "Z",
                LocalDate.of(2000, 1, 1),
                today
        );

        assertEquals(RegistrationResult.Type.EMAIL_EXISTS, result.type());
    }

    @Test
    @DisplayName("014 – Registration is rejected when email does not contain '@'")
    void test014_whenEmailDoesNotContainAtSymbol_thenRegistrationIsRejected() {
        MemberRepository repo = new MemberRepository();

        RegistrationResult result = RegistrationService.register(
                repo,
                "janet.allison",
                "Janet",
                "Allison",
                "Portstewart",
                LocalDate.of(2000, 4, 30),
                today
        );

        assertEquals(RegistrationResult.Type.INVALID_EMAIL, result.type());
    }

    @Test
    @DisplayName("018 – Registration is rejected when person is older than 100")
    void test018_whenUserIsOlderThan100_thenRegistrationIsRejected() {
        assertFalse(AgePolicy.isBetween18And100(
                LocalDate.of(1900, 4, 30), today
        ));
    }

    @Test
    @DisplayName("019 – Registration is rejected when person is younger than 18")
    void test019_whenUserIsYoungerThan18_thenRegistrationIsRejected() {
        assertFalse(AgePolicy.isBetween18And100(
                LocalDate.of(2010, 4, 30), today
        ));
    }

    @Test
    @DisplayName("020 – Registration is rejected when date of birth is in the future")
    void test020_whenDateOfBirthIsInFuture_thenRegistrationIsRejected() {
        assertFalse(AgePolicy.isInPast(
                LocalDate.of(2100, 4, 30), today
        ));
    }

    @Test
    @DisplayName("021 – Registration succeeds when all details are valid")
    void test021_whenAllDetailsAreValid_thenMemberIsRegisteredSuccessfully() {
        MemberRepository repo = new MemberRepository();

        RegistrationResult result = RegistrationService.register(
                repo,
                "janet.allison@nrc.ac.uk",
                "Janet",
                "Allison",
                "Portstewart",
                LocalDate.of(2000, 4, 30),
                today
        );

        assertEquals(RegistrationResult.Type.SUCCESS, result.type());
        assertEquals(1, repo.count());
    }

    @Test
    @DisplayName("022 – Newly registered member can log in successfully")
    void test022_whenNewlyRegisteredMemberLogsIn_thenMemberDetailsAreReturned() {
        MemberRepository repo = new MemberRepository();

        RegistrationService.register(
                repo,
                "janet.allison@nrc.ac.uk",
                "Janet",
                "Allison",
                "Portstewart",
                LocalDate.of(2000, 4, 30),
                today
        );

        LoginResult result =
                LoginService.login("janet.allison@nrc.ac.uk", repo);

        assertEquals(LoginResult.Type.MEMBER, result.type());
        assertEquals("Janet Allison", result.member().fullName());
    }
}
