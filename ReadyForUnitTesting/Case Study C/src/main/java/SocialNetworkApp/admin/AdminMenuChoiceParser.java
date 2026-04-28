package main.java.SocialNetworkApp.admin;

public final class AdminMenuChoiceParser {

    public static AdminMenuChoice parse(String input) {
        if (input == null || input.isBlank() || input.length() != 1) {
            return AdminMenuChoice.INVALID;
        }
        return switch (input.charAt(0)) {
            case '1' -> AdminMenuChoice.LIST_MEMBERS;
            case '2' -> AdminMenuChoice.REMOVE_MEMBER;
            case '0' -> AdminMenuChoice.RETURN_TO_MAIN_MENU;
            default -> AdminMenuChoice.INVALID;
        };
    }
}