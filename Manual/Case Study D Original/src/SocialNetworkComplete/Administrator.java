package SocialNetworkComplete;
import java.util.Scanner;

/**
 * Created by Janet on 08/04/22 D
 * Display the menu options for the Administrator
 */

public class Administrator
{
    static Scanner keyboard = new Scanner(System.in);

    static protected void adminMenu(ArrayOfPersons socialMembers) {
        char a, b;
        int c;
        String d, e;

        do {
            System.out.println("\n**** ADMINISTRATOR MENU ****");
            System.out.println("1 - List All Users");
            System.out.println("2 - Remove a User");
            System.out.println("0 - Return to Main Menu\n");

            System.out.print("Enter your choice: ");
            d = keyboard.nextLine();
            a = d.charAt(0);
            if (d.length()>1) {
                System.out.println("Invalid choice");
            }
            else {
                switch (a) {

                    case '1':
                        socialMembers.displayEveryone();
                        break;

                    case '2':
                        System.out.print("\nEnter the email of the member to be deleted (case sensitive): ");
                        e = keyboard.nextLine();
                        c = socialMembers.findMemberByEmail(e);
                        // No email found
                        if (c < 0) {
                            System.out.println("No-one with this email is registered");
                        }//if
                        else {
                            socialMembers.displayName(c);
                            System.out.print("\tDo you want to remove this member (Y/N)? ");
                            b = keyboard.nextLine().toUpperCase().charAt(0);
                            if (b == 'Y') {
                                // Remove member from friends lists
                                for (int index = 0; index < socialMembers.getNoOfPersons(); index++) {
                                    if (socialMembers.getCurrent(index).getFriends().contains(socialMembers.getCurrent(c))) {
                                        socialMembers.getCurrent(index).getFriends().remove(socialMembers.getCurrent(c));
                                    }//if
                                }//for
                                // Remove member
                                System.out.println("\t" + socialMembers.getCurrent(c).getFullName() + " removed\n");
                                socialMembers.removePerson(c);
                            }//if
                        }//else
                        break;

                    case '0':
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }//switch
            }//else
        } while (a != '0');
    }//adminMenu
}//class
