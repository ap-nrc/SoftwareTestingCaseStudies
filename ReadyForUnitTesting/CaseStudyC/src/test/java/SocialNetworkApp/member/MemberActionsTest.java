package SocialNetworkApp.member;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import SocialNetworkApp.domain.Member;
import SocialNetworkApp.domain.MemberRepository;
import static SocialNetworkApp.member.MemberActions.linkFriends;

public class MemberActionsTest {

    private final LocalDate today =
            LocalDate.of(2024, 4, 30);

    @Test
    @DisplayName(
            "C01 – Email change is rejected when email does not contain @"
    )
    void emailChangeRejectedWhenEmailIsInvalid() {

        MemberRepository repo = new MemberRepository();
        Member m = new Member("a@mail.com","A","A","X", today);
        repo.add(m);

        var result =
                MemberActions.changeEmail(
                        repo,
                        m,
                        "invalid"
                );

        assertEquals(
                MemberActionResult.Type.INVALID_EMAIL,
                result.type()
        );
    }

    @Test
    @DisplayName(
            "C02 – Date of birth change is rejected when age is outside 18–100"
    )
    void dobChangeRejectedWhenAgeInvalid() {

        Member m =
                new Member("a@mail.com","A","A","X",
                        LocalDate.of(2010,1,1));

        var result =
                MemberActions.changeDateOfBirth(
                        m,
                        LocalDate.of(2010,1,1),
                        today
                );

        assertEquals(
                MemberActionResult.Type.INVALID_AGE,
                result.type()
        );
    }

    @Test
    @DisplayName(
            "C03 – Friend is removed only when confirmation is Y or y"
    )
    void friendRemovedOnlyWithConfirmation() {

        Member a =
                new Member("a@mail.com","A","A","X", today);
        Member b =
                new Member("b@mail.com","B","B","X", today);

        linkFriends(a, b);

        var result =
                MemberActions.removeFriendIfConfirmed(a, b, 'Y');

        assertEquals(
                MemberActionResult.Type.SUCCESS,
                result.type()
        );
        assertFalse(a.isFriend(b));
    }

    @Test
    @DisplayName(
            "C04 – Account deletion removes member from repository"
    )
    void accountDeletionRemovesMember() {

        MemberRepository repo = new MemberRepository();
        Member m =
                new Member("a@mail.com","A","A","X", today);
        repo.add(m);

        var result =
                MemberActions.deleteAccountIfConfirmed(
                        repo, m, 'Y'
                );

        assertEquals(
                MemberActionResult.Type.ACCOUNT_DELETED,
                result.type()
        );
        assertEquals(0, repo.count());
    }
}