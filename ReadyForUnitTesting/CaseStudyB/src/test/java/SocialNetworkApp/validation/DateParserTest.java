package SocialNetworkApp.validation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DateParserTest {


    @Test
    @DisplayName("015 – Date is rejected when day does not exist in the given month")
    void test015_whenDayDoesNotExistInMonth_thenDateIsRejected() {
        assertFalse(DateParser.isParsable("31-04-2000"));
    }

    @Test
    @DisplayName("016 – Date is rejected when day and month are swapped")
    void test016_whenDayAndMonthAreSwapped_thenDateIsRejected() {
        assertFalse(DateParser.isParsable("04-30-2000"));
    }

    @Test
    @DisplayName("017 – Date is rejected when year is not four digits")
    void test017_whenYearIsNotFourDigits_thenDateIsRejected() {
        assertFalse(DateParser.isParsable("30-04-00"));
    }


    @Test
    @DisplayName("Leap Year – Valid leap year date is accepted (29-02-2000)")
    void testLeapYear_whenDateIsValid_thenDateIsAccepted() {
        assertTrue(DateParser.isParsable("29-02-2000"));
    }

    @Test
    @DisplayName("Leap Year – Invalid leap year date is rejected (29-02-2001)")
    void testLeapYear_whenDateIsInvalid_thenDateIsRejected() {
        assertFalse(DateParser.isParsable("29-02-2001"));
    }
}