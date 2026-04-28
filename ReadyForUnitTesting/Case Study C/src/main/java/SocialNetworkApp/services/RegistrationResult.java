package main.java.SocialNetworkApp.services;

public final class RegistrationResult {

    public enum Type {
        SUCCESS,
        INVALID_EMAIL,
        EMAIL_EXISTS,
        INVALID_DATE,
        INVALID_AGE,
        DATE_IN_FUTURE
    }

    private final Type type;

    private RegistrationResult(Type type) {
        this.type = type;
    }

    public static RegistrationResult success() {
        return new RegistrationResult(Type.SUCCESS);
    }

    public static RegistrationResult invalidEmail() {
        return new RegistrationResult(Type.INVALID_EMAIL);
    }

    public static RegistrationResult emailExists() {
        return new RegistrationResult(Type.EMAIL_EXISTS);
    }

    public static RegistrationResult invalidDate() {
        return new RegistrationResult(Type.INVALID_DATE);
    }

    public static RegistrationResult invalidAge() {
        return new RegistrationResult(Type.INVALID_AGE);
    }

    public static RegistrationResult dateInFuture() {
        return new RegistrationResult(Type.DATE_IN_FUTURE);
    }

    public Type type() {
        return type;
    }
}