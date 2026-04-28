package main.java.SocialNetworkApp.member;

public final class MemberMenuChoiceParser {

    public static MemberMenuChoice parse(String input) {
        if (input == null || input.isBlank() || input.length() != 1) {
            return MemberMenuChoice.INVALID;
        }
        return switch (input.charAt(0)) {
            case '1' -> MemberMenuChoice.EDIT_DETAILS;
            case '2' -> MemberMenuChoice.SUGGEST_FRIENDS;
            case '3' -> MemberMenuChoice.SEARCH_MEMBER;
            case '4' -> MemberMenuChoice.REMOVE_FRIEND;
            case '5' -> MemberMenuChoice.DELETE_ACCOUNT;
            case '0' -> MemberMenuChoice.RETURN_TO_MAIN_MENU;
            default  -> MemberMenuChoice.INVALID;
        };
    }
}