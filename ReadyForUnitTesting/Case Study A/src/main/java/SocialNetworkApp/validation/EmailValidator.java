package main.java.SocialNetworkApp.validation;


public final class EmailValidator {

    public static boolean containsAtSymbol(String email) {
        return email != null && email.contains("@");
    }
}
