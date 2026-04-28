package main.java.SocialNetworkApp.menu;

public final class MenuChoiceParser {

    public static MenuChoice parse(String input) {
        if (input == null || input.isBlank()) {
            return MenuChoice.INVALID;
        }
        if (input.length() != 1) {
            return MenuChoice.INVALID;
        }
        return switch (input.charAt(0)) {
            case '0' -> MenuChoice.EXIT;
            case '1' -> MenuChoice.LOGIN;
            case '2' -> MenuChoice.REGISTER;
            default -> MenuChoice.INVALID;
        };
    }
}