package SocialNetworkComplete;
import java.util.Scanner;

/**
 * Created by Janet on 208/04/22 D
 * Program to create a Social Network System
 * Complete System
 */

public class SocialNetwork
{
    // Populate Members and some friends
    protected static void addMembers(ArrayOfPersons myArray) {

        Person person1 = new Person("j.smith@hotmail.com", "Smith", "John", "Coleraine", "30-10-2001");
        Person person2 = new Person("a.jones@hotmail.com", "Jones", "Anna", "Coleraine", "25-04-2000");
        Person person3 = new Person("m.yaris@gmail.com", "Yaris", "Mary", "Coleraine", "06-05-2003");
        Person person4 = new Person("c.robinson@gmail.com", "Robinson", "Ciara", "Portstewart", "01-01-2002");
        Person person5 = new Person("j.agnew@hotmail.com", "Agnew", "James", "Coleraine", "15-09-2000");
        Person person6 = new Person("b.jones@gmail.com", "Jones", "Bronagh", "Portstewart", "21-12-2002");

        // Add members - maintaining order by email
        myArray.insert(person1);
        myArray.insert(person2);
        myArray.insert(person3);
        myArray.insert(person4);
        myArray.insert(person5);
        myArray.insert(person6);

        // Add some friends
        myArray.addFriends(4, person2);
        myArray.addFriends(4, person3);
        myArray.addFriends(0, person3);
        myArray.addFriends(0, person5);
        myArray.addFriends(0, person6);

    }//addMembers

    public static void main(String[] args) {

        Scanner keyboard = new Scanner(System.in);

        final String ADMINLOGIN = "ADMIN";
        String input;
        char choice;
        int index;
        String memberLogin, firstName, lastName, email, home, dateOfBirth;
        Person newPerson;

        ArrayOfPersons mySocialMembers = new ArrayOfPersons();

        System.out.println("CASE STUDY");
        System.out.println("**********");

        addMembers(mySocialMembers);

        do {
            System.out.println("\n**** SOCIAL NETWORK ****");
            System.out.println("1 - Login");
            System.out.println("2 - Register New Member");
            System.out.println("0 - Exit\n");

            System.out.print("Enter your choice: ");
            input = keyboard.nextLine();
            choice = input.charAt(0);
            if (input.length()>1) {
                System.out.println("Invalid choice");
            }
            else {
                switch (choice) {
                    case '1':
                        System.out.print("\nEnter your email: ");
                        memberLogin = keyboard.nextLine();
                        if (memberLogin.equals(ADMINLOGIN)) {
                            Administrator.adminMenu(mySocialMembers);
                        }//if
                        else {
                            index = mySocialMembers.findMemberByEmail((memberLogin));
                            if (index < 0) {
                                System.out.println("\nMember not found\n");
                            }//if
                            else {
                                User.userMenu(mySocialMembers, index, ADMINLOGIN);
                            }//else
                        }//else
                        break;
                    case '2':
                        System.out.println("\nEnter the following details:");
                        do {
                            System.out.print("Email address:              ");
                            email = keyboard.nextLine();
                            if (!email.contains("@")) {
                                System.out.println("\nEmail does not contain '@' symbol");
                            }
                        } while (!email.contains("@"));
                        if (mySocialMembers.findMemberByEmail(email) >= 0) {
                            System.out.println("\nEmail already exists");
                        }//if
                        else {
                            System.out.print("First name:                 ");
                            firstName = keyboard.nextLine();
                            System.out.print("Last name:                  ");
                            lastName = keyboard.nextLine();
                            System.out.print("Home location:              ");
                            home = keyboard.nextLine();
                            do {
                                do {
                                    System.out.print("Date of Birth (DD-MM-YYYY): ");
                                    dateOfBirth = keyboard.nextLine();
                                } while (!Methods.checkDateFormat(dateOfBirth));
                            } while (!Methods.checkProperBirthday(Methods.convertDate(dateOfBirth)));
                            newPerson = new Person(email, lastName, firstName, home, dateOfBirth);
                            mySocialMembers.insert(newPerson);
                        }//else
                        break;
                    case '0':
                        System.out.println("You have chosen to exit the Social Network");
                        break;
                    default:
                        System.out.println("Invalid choice\n");
                }//switch
            }//else
        } while (choice != '0');
    }//main
}//class


