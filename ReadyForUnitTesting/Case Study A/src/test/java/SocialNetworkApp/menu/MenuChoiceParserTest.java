package test.java.SocialNetworkApp.menu;

import static org.junit.jupiter.api.Assertions.*;

import main.java.SocialNetworkApp.menu.MenuChoice;
import main.java.SocialNetworkApp.menu.MenuChoiceParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


class MenuChoiceParserTest {

    @Test
    @DisplayName("001 – When user selects 0, the application exits")
    void test001_whenUserSelectsZero_thenExitIsChosen() {
        assertEquals(MenuChoice.EXIT, MenuChoiceParser.parse("0"));
    }

    @Test
    @DisplayName("002 – When user selects 1, login option is chosen")
    void test002_whenUserSelectsOne_thenLoginIsChosen() {
        assertEquals(MenuChoice.LOGIN, MenuChoiceParser.parse("1"));
    }

    @Test
    @DisplayName("003 – When user selects 2, register option is chosen")
    void test003_whenUserSelectsTwo_thenRegisterIsChosen() {
        assertEquals(MenuChoice.REGISTER, MenuChoiceParser.parse("2"));
    }

    @Test
    @DisplayName("004 – When input is a negative number, choice is invalid")
    void test004_whenInputIsNegativeNumber_thenChoiceIsInvalid() {
        assertEquals(MenuChoice.INVALID, MenuChoiceParser.parse("-5"));
    }

    @Test
    @DisplayName("005 – When input is greater than menu range, choice is invalid")
    void test005_whenInputIsAboveMenuRange_thenChoiceIsInvalid() {
        assertEquals(MenuChoice.INVALID, MenuChoiceParser.parse("3"));
    }

    @Test
    @DisplayName("006 – When input contains multiple digits, choice is invalid")
    void test006_whenInputContainsMultipleDigits_thenChoiceIsInvalid() {
        assertEquals(MenuChoice.INVALID, MenuChoiceParser.parse("23"));
    }

    @Test
    @DisplayName("007 – When input is a character, choice is invalid")
    void test007_whenInputIsSingleCharacter_thenChoiceIsInvalid() {
        assertEquals(MenuChoice.INVALID, MenuChoiceParser.parse("G"));
    }

    @Test
    @DisplayName("008 – When input is a text string, choice is invalid")
    void test008_whenInputIsTextString_thenChoiceIsInvalid() {
        assertEquals(MenuChoice.INVALID, MenuChoiceParser.parse("Janet"));
    }

    @Test
    @DisplayName("009 – When input is empty, choice is invalid")
    void test009_whenInputIsEmpty_thenChoiceIsInvalid() {
        assertEquals(MenuChoice.INVALID, MenuChoiceParser.parse(""));
    }
}
