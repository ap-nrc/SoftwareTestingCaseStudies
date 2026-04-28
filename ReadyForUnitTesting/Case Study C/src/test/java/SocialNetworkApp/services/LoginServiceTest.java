package test.java.SocialNetworkApp.services;

import static org.junit.jupiter.api.Assertions.*;

import main.java.SocialNetworkApp.domain.Member;
import main.java.SocialNetworkApp.domain.MemberRepository;
import main.java.SocialNetworkApp.services.BirthdayService;
import main.java.SocialNetworkApp.services.LoginResult;
import main.java.SocialNetworkApp.services.LoginService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;


class LoginServiceTest {

    @Test
    @DisplayName("010 – When an invalid email is entered, member is not found")
    void test010_whenEmailDoesNotExist_thenMemberIsNotFound() {
        MemberRepository repo = new MemberRepository();
        LoginResult result = LoginService.login("noone@mail.com", repo);
        assertEquals(LoginResult.Type.NOT_FOUND, result.type());
    }

    @Test
    @DisplayName("011 – Valid login where birthday has not occurred yet this year")
    void test011_whenBirthdayHasNotYetOccurredThisYear_thenDaysUntilBirthdayIsPositive() {
        MemberRepository repo = new MemberRepository();
        repo.add(new Member(
                "b.jones@gmail.com",
                "Bronagh",
                "Jones",
                "Portstewart",
                LocalDate.of(2002, 12, 21)
        ));

        LoginResult result = LoginService.login("b.jones@gmail.com", repo);
        long days = BirthdayService.daysUntilNextBirthday(
                result.member().dateOfBirth(),
                LocalDate.of(2024, 4, 30)
        );

        assertTrue(days > 0);
    }

    @Test
    @DisplayName("012 – Valid login where birthday has already passed this year")
    void test012_whenBirthdayHasAlreadyPassedThisYear_thenDaysUntilNextBirthdayIsPositive() {
        long days = BirthdayService.daysUntilNextBirthday(
                LocalDate.of(2002, 1, 1),
                LocalDate.of(2024, 4, 30)
        );
        assertTrue(days > 0);
    }

    @Test
    @DisplayName("023 – When ADMIN is used to log in, administrator access is granted")
    void test023_whenAdminLogsIn_thenAdministratorAccessIsGranted() {
        MemberRepository repo = new MemberRepository();
        LoginResult result = LoginService.login("ADMIN", repo);
        assertEquals(LoginResult.Type.ADMIN, result.type());
    }
}
