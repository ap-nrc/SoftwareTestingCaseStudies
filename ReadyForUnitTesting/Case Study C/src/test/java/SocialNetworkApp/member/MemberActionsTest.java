package test.java.SocialNetworkApp.member;

import main.java.SocialNetworkApp.domain.Member;
import main.java.SocialNetworkApp.domain.MemberRepository;
import main.java.SocialNetworkApp.member.MemberActionResult;
import main.java.SocialNetworkApp.member.MemberActions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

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


    public static void linkFriends(Member a, Member b) {
        aInternalFriends(a).add(b);
        aInternalFriends(b).add(a);
    }

    @SuppressWarnings("unchecked")
    private static Set<Member> aInternalFriends(Member member) {
        try {
            Field f = Member.class.getDeclaredField("friends");
            f.setAccessible(true);
            return (Set<Member>) f.get(member);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}