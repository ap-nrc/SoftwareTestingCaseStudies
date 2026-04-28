package main.java.SocialNetworkApp.admin;

public final class AdminActionResult {

    public enum Type {
        LIST_RETURNED,
        MEMBER_REMOVED,
        MEMBER_NOT_FOUND,
        REMOVAL_CANCELLED
    }

    private final Type type;

    private AdminActionResult(Type type) {
        this.type = type;
    }

    public static AdminActionResult listReturned() {
        return new AdminActionResult(Type.LIST_RETURNED);
    }

    public static AdminActionResult memberRemoved() {
        return new AdminActionResult(Type.MEMBER_REMOVED);
    }

    public static AdminActionResult memberNotFound() {
        return new AdminActionResult(Type.MEMBER_NOT_FOUND);
    }

    public static AdminActionResult removalCancelled() {
        return new AdminActionResult(Type.REMOVAL_CANCELLED);
    }

    public Type type() {
        return type;
    }
}
