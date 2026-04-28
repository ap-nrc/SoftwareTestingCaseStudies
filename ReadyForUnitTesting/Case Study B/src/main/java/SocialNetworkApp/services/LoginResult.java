package main.java.SocialNetworkApp.services;

import main.java.SocialNetworkApp.domain.Member;

public final class LoginResult {

    public enum Type {
        ADMIN,
        MEMBER,
        NOT_FOUND
    }

    private final Type type;
    private final Member member;

    private LoginResult(Type type, Member member) {
        this.type = type;
        this.member = member;
    }

    public static LoginResult admin() {
        return new LoginResult(Type.ADMIN, null);
    }

    public static LoginResult member(Member member) {
        return new LoginResult(Type.MEMBER, member);
    }

    public static LoginResult notFound() {
        return new LoginResult(Type.NOT_FOUND, null);
    }

    public Type type() {
        return type;
    }

    public Member member() {
        return member;
    }
}