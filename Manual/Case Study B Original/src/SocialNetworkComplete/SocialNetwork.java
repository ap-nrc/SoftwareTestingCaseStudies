package SocialNetworkComplete;
import java.util.Scanner;

/**
 * Created by Janet on 08/04/22 B
 * Program to create a Social Network System
 * Administrator Menu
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
        char choice;
        int index;
        String memberLogin, firstName, lastName, email, home, dateOfBirth;
        Person newPerson;

        ArrayOfPersons mySocialMembers = new ArrayOfPersons();

        System.out.println("CASE STUDY");
        System.out.println("**********");

        addMembers(mySocialMembers);

        Administrator.adminMenu(mySocialMembers);

    }//main
}//class


