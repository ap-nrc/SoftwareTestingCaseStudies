package main.java.SocialNetworkApp.member;

import main.java.SocialNetworkApp.domain.Member;
import main.java.SocialNetworkApp.domain.MemberRepository;
import main.java.SocialNetworkApp.services.AgePolicy;
import main.java.SocialNetworkApp.validation.EmailValidator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public final class MemberActions {

    private MemberActions() { }


    public static MemberActionResult changeEmail(
            MemberRepository repository,
            Member member,
            String newEmail
    ) {
        return getMemberActionResult(repository, member, newEmail);
    }

    static MemberActionResult getMemberActionResult(MemberRepository repository, Member member, String newEmail) {
        if (!EmailValidator.containsAtSymbol(newEmail)) {
            return MemberActionResult.of(
                    MemberActionResult.Type.INVALID_EMAIL
            );
        }

        if (repository.contains(newEmail)) {
            return MemberActionResult.of(
                    MemberActionResult.Type.EMAIL_ALREADY_EXISTS
            );
        }

        member.setEmail(newEmail);
        repository.reindex();

        return MemberActionResult.of(
                MemberActionResult.Type.SUCCESS
        );
    }

    public static MemberActionResult changeDateOfBirth(
            Member member,
            LocalDate newDob,
            LocalDate today
    ) {
        if (!AgePolicy.isBetween18And100(newDob, today)) {
            return MemberActionResult.of(
                    MemberActionResult.Type.INVALID_AGE
            );
        }

        member.setDateOfBirth(newDob);

        return MemberActionResult.of(
                MemberActionResult.Type.SUCCESS
        );
    }

    public static FriendSuggestions suggestFriends(
            MemberRepository repository,
            Member member
    ) {
        List<Member> sameHome = new ArrayList<>();
        List<Member> friendsOfFriends = new ArrayList<>();

        for (Member candidate : repository.all()) {
            if (!candidate.equals(member)
                    && candidate.home().equals(member.home())
                    && !member.isFriend(candidate)) {
                sameHome.add(candidate);
            }
        }

        for (Member friend : member.friends()) {
            for (Member fof : friend.friends()) {
                if (!fof.equals(member)
                        && !member.isFriend(fof)
                        && !friendsOfFriends.contains(fof)) {
                    friendsOfFriends.add(fof);
                }
            }
        }

        return new FriendSuggestions(sameHome, friendsOfFriends);
    }

    public static List<Member> searchBySurname(
            MemberRepository repository,
            String lastName
    ) {
        List<Member> result = new ArrayList<>();

        for (Member member : repository.all()) {
            if (member.lastName().equals(lastName)) {
                result.add(member);
            }
        }

        return result;
    }

    public static MemberActionResult removeFriendIfConfirmed(
            Member member,
            Member friend,
            char confirmation
    ) {
        if (!member.isFriend(friend)) {
            return MemberActionResult.of(
                    MemberActionResult.Type.FRIEND_NOT_FOUND
            );
        }

        if (confirmed(confirmation)) {
            return MemberActionResult.of(
                    MemberActionResult.Type.ACTION_CANCELLED
            );
        }

        member.removeFriend(friend);
        friend.removeFriend(member);

        return MemberActionResult.of(
                MemberActionResult.Type.SUCCESS
        );
    }

    private static boolean confirmed(char confirmation) {
        return confirmation != 'Y' && confirmation != 'y';
    }

    public static MemberActionResult deleteAccountIfConfirmed(
            MemberRepository repository,
            Member member,
            char confirmation
    ) {
        if (confirmed(confirmation)) {
            return MemberActionResult.of(
                    MemberActionResult.Type.ACTION_CANCELLED
            );
        }

        for (Member other : repository.all()) {
            other.removeFriend(member);
        }

        repository.remove(member);

        return MemberActionResult.of(
                MemberActionResult.Type.ACCOUNT_DELETED
        );
    }
}
