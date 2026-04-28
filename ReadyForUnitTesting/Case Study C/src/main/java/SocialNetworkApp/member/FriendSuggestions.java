package main.java.SocialNetworkApp.member;

import main.java.SocialNetworkApp.domain.Member;

import java.util.List;

public final class FriendSuggestions {

    private final List<Member> sameHome;
    private final List<Member> friendsOfFriends;

    public FriendSuggestions(
            List<Member> sameHome,
            List<Member> friendsOfFriends
    ) {
        this.sameHome = sameHome;
        this.friendsOfFriends = friendsOfFriends;
    }

    public List<Member> sameHome() {
        return sameHome;
    }

    public List<Member> friendsOfFriends() {
        return friendsOfFriends;
    }

    public boolean isEmpty() {
        return sameHome.isEmpty() && friendsOfFriends.isEmpty();
    }
}
