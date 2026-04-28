package SocialNetworkComplete;
import java.util.Scanner;

/**
 * Created by Janet on 208/04/22 C
 * Program to create a Social Network System
 * Logging in as an already existing Member
 */

public class SocialNetwork
{
    // Populate Members and some friends
    protected static void addMembers(ArrayOfPersons myArray) {

        Person person1 = new Person("j.smith@hotmail.com", "Smith", "John", "Coleraine", "2001-10-30");
        Person person2 = new Person("a.jones@hotmail.com", "Jones", "Anna", "Coleraine", "2000-04-25");
        Person person3 = new Person("m.yaris@gmail.com", "Yaris", "Mary", "Coleraine", "2003-05-06");
        Person person4 = new Person("c.robinson@gmail.com", "Robinson", "Ciara", "Portstewart", "2002-01-01");
        Person person5 = new Person("j.agnew@hotmail.com", "Agnew", "James", "Coleraine", "2000-09-15");
        Person person6 = new Person("b.jones@gmail.com", "Jones", "Bronagh", "Portstewart", "2002-12-21");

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
        char choice;
        int index;
        String memberLogin, firstName, lastName, email, home, dateOfBirth;
        Person newPerson;

        ArrayOfPersons mySocialMembers = new ArrayOfPersons();

        System.out.println("CASE STUDY");
        System.out.println("**********");

        addMembers(mySocialMembers);

        System.out.println("\n**** SOCIAL NETWORK ****");
        System.out.println("1 - Login (Existing Member)");
        System.out.print("\nEnter your email: ");
        memberLogin = keyboard.nextLine();
        index = mySocialMembers.findMemberByEmail((memberLogin));
        User.userMenu(mySocialMembers, index, ADMINLOGIN);

    }//main
}//class


