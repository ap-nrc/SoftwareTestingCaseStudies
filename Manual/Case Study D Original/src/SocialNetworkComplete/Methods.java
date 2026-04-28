package SocialNetworkComplete;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * Created by Janet on 08/04/22 D
 * Program to define methods used by other classes
 */

public class Methods {

    // Method to convert String date to LocalDate
    protected static LocalDate convertDate(String stringDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d-M-yyyy");
        return LocalDate.parse(stringDate, formatter);
    }//convertDate

    // Method to calculate days to the next birthday
    protected static int calculateBirthday(LocalDate pBirthday) {
        // Returns a copy of pBirthday but changes its year to today's year
        LocalDate nextBirthday = pBirthday.withYear(LocalDate.now().getYear());
        // If birthday has already happened this year it has to change it by +1
        if (nextBirthday.isBefore(LocalDate.now()) || nextBirthday.isEqual(LocalDate.now())) {
            nextBirthday = nextBirthday.plusYears(1);
        }//if
        // Calculate and return the day difference
        return (int)(ChronoUnit.DAYS.between(LocalDate.now(), nextBirthday));
    }//calculateBirthday

    // Method to check for the proper date format
    protected static boolean checkDateFormat(String theDate) {

        boolean proper = false, properFormat = false, properNumbers = false;
        int day, month, year;

        // Check proper formatting, day-month-year
        if (theDate.contains("-")) {
            String[] parts = theDate.split("-");

            if ((parts.length == 3) && (parts[2].length() == 4)) {
                properFormat = true;
                day = Integer.parseInt(parts[0]);
                month = Integer.parseInt(parts[1]);
                year = Integer.parseInt(parts[2]);

                if (year >= 0) {
                    // Check proper number of days in a month
                    if ((month >= 1) && (month <= 12)) {
                        switch (month) {
                            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                                if ((day >= 1) && (day <= 31)) {
                                    properNumbers = true;
                                }// if
                                break;
                            case 2:
                                if ((year % 4 == 0) && (year % 100 != 0) || (year % 400 == 0)) {
                                    if ((day >= 1) && (day <= 29)) {
                                        properNumbers = true;
                                    }//if
                                }//if leap
                                else {
                                    if ((day >= 1) && (day <= 28)) {
                                        properNumbers = true;
                                    }//if
                                }//else not leap
                                break;
                            case 4: case 6: case 9: case 11:
                                if ((day >= 1) && (day <= 30)) {
                                    properNumbers = true;
                                }//if
                                break;
                        }//switch
                    }//if valid month
                }//if valid year
            }//if
        }//if

        if (properFormat) {
            if (properNumbers) {
                proper = true;
            }//if
            else {
                System.out.println("\tInvalid Date!");
            }//else
        }//if
        else {
            System.out.println("\t Invalid date format!");
        }//else

        return proper;
    }//checkDateFormat

    // Method to check if the user is inputting proper year of birth
    protected static boolean checkProperBirthday(LocalDate theBirthday) {
        final int MINAGE = 18;
        final int MAXAGE = 100;
        boolean properBirthday = false;
        if (theBirthday.isBefore(LocalDate.now())) {
            if (Period.between(theBirthday, LocalDate.now()).getYears() < MAXAGE) {
                if (Period.between(theBirthday, LocalDate.now()).getYears() > MINAGE) {
                    properBirthday = true;
                }
                else {
                    System.out.println("\tPerson is too young!");
                }
            }
            else {
                System.out.println("\tPerson is too old!");
            }
        }
        else {
            System.out.println("\tInvalid year!");
        }//else
        return properBirthday;
    }//checkProperBirthday
}
