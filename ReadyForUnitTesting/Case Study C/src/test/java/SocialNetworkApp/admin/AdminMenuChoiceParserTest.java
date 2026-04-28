package test.java.SocialNetworkApp.admin;

import static org.junit.jupiter.api.Assertions.*;

import main.java.SocialNetworkApp.admin.AdminMenuChoice;
import main.java.SocialNetworkApp.admin.AdminMenuChoiceParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class AdminMenuChoiceParserTest {

    @Test
    @DisplayName("B-M01 – When admin selects 0, return to main menu")
    void whenAdminSelectsZero_thenReturnToMainMenu() {
        assertEquals(
                AdminMenuChoice.RETURN_TO_MAIN_MENU,
                AdminMenuChoiceParser.parse("0")
        );
    }

    @Test
    @DisplayName("B-M02 – When admin selects 1, list all members")
    void whenAdminSelectsOne_thenListAllMembersIsChosen() {
        assertEquals(
                AdminMenuChoice.LIST_MEMBERS,
                AdminMenuChoiceParser.parse("1")
        );
    }

    @Test
    @DisplayName("B-M03 – When admin selects 2, remove member option is chosen")
    void whenAdminSelectsTwo_thenRemoveMemberIsChosen() {
        assertEquals(
                AdminMenuChoice.REMOVE_MEMBER,
                AdminMenuChoiceParser.parse("2")
        );
    }

    @Test
    @DisplayName("B-M04 – When input contains multiple characters, choice is invalid")
    void whenInputContainsMultipleCharacters_thenChoiceIsInvalid() {
        assertEquals(
                AdminMenuChoice.INVALID,
                AdminMenuChoiceParser.parse("12")
        );
    }

    @Test
    @DisplayName("B-M05 – When input is outside valid range, choice is invalid")
    void whenInputIsOutsideMenuRange_thenChoiceIsInvalid() {
        assertEquals(
                AdminMenuChoice.INVALID,
                AdminMenuChoiceParser.parse("9")
        );
    }

    @Test
    @DisplayName("B-M06 – When input is non-numeric, choice is invalid")
    void whenInputIsNotANumber_thenChoiceIsInvalid() {
        assertEquals(
                AdminMenuChoice.INVALID,
                AdminMenuChoiceParser.parse("X")
        );
    }

    @Test
    @DisplayName("B-M07 – When input is empty, choice is invalid")
    void whenInputIsEmpty_thenChoiceIsInvalid() {
        assertEquals(
                AdminMenuChoice.INVALID,
                AdminMenuChoiceParser.parse("")
        );
    }
}
