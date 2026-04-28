package main.java.SocialNetworkApp.member;

public final class MemberActionResult {

    public enum Type {
        SUCCESS,
        INVALID_EMAIL,
        EMAIL_ALREADY_EXISTS,
        INVALID_AGE,
        MEMBER_NOT_FOUND,
        FRIEND_NOT_FOUND,
        ACTION_CANCELLED,
        ACCOUNT_DELETED
    }

    private final Type type;

    private MemberActionResult(Type type) {
        this.type = type;
    }

    public static MemberActionResult of(Type type) {
        return new MemberActionResult(type);
    }

    public Type type() {
        return type;
    }
}
