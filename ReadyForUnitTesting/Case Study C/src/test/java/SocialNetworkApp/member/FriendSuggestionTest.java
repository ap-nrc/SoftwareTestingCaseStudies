package test.java.SocialNetworkApp.member;

import main.java.SocialNetworkApp.data.SeedData;
import main.java.SocialNetworkApp.domain.Member;
import main.java.SocialNetworkApp.domain.MemberRepository;
import main.java.SocialNetworkApp.member.FriendSuggestions;
import main.java.SocialNetworkApp.member.MemberActions;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class FriendSuggestionTest {

    private static MemberRepository repository;
    private static Member john;

    @BeforeAll
    static void setUp() {
        repository = SeedData.initialMembers();

        john = repository.findByEmail("j.smith@hotmail.com")
                .orElseThrow();
    }

    @Test
    @DisplayName(
            "C05 – Friends in the same town are suggested (excluding existing friends)"
    )
    void sameTownFriendsAreSuggested() {

        FriendSuggestions suggestions =
                MemberActions.suggestFriends(repository, john);

        Assertions.assertTrue(
                suggestions.sameHome().stream()
                        .anyMatch(m -> m.email().equals("j.agnew@hotmail.com"))
        );
    }

    @Test
    @DisplayName(
            "C06 – Friends of friends are suggested only when they are not already friends"
    )
    void friendsOfFriendsAreSuggested() {

        FriendSuggestions suggestions =
                MemberActions.suggestFriends(repository, john);

        Assertions.assertTrue(
                suggestions.friendsOfFriends().stream()
                        .anyMatch(m -> m.email().equals("b.jones@gmail.com"))
        );
    }
}