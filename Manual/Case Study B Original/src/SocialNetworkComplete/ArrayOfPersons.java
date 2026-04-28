package SocialNetworkComplete;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;

/**
 * Created by Janet on 08/04/22 B
 * Program to define an ArrayOfPersons class
 */

public class ArrayOfPersons
{

    private List<Person> members;

    public ArrayOfPersons() {
        members = new ArrayList<Person>();
    }//ArrayOfPersons

    // Return a reference to the current person
    protected Person getCurrent(int position) {
        return members.get(position);
    }//getCurrent

    protected int getNoOfPersons() {
        return members.size();
    }//getNoOfPersons

    protected String getEmail(int position) {
        return members.get(position).getEmail();
    }//getEmail

    protected String getLastName(int position) {
        return members.get(position).getLastName();
    }//getLastName

    protected String getFullName(int position) {
        return members.get(position).getFullName();
    }//getFullName

    // Insert Person object into the correct index in the array - sorted by email
    protected void insert(Person newPerson) {
        members.add(newPerson);
        sortByEmail();
        System.out.println(newPerson.getFullName() + " Added");
    }//insert

    protected void removePerson(int position) {
        members.remove(position);
    }//removePerson

    // Define a Comparator
    Comparator<Person> emailCompare = new Comparator<Person>() {
        @Override
        public int compare(Person person1, Person person2) {
            return person1.getEmail().compareTo(person2.getEmail());
        }//compare
    };

    // Sort members by email using Collections Sort
    protected void sortByEmail() {
        Collections.sort(members, emailCompare);
    }//sortByEmail

    // Binary search to find index of member using email address
    // Return index position of member or number < 0 if not found
    protected int findMemberByEmail(String email) {
        return Collections.binarySearch(members, new Person(email, null, null, null, "01-01-2000"), emailCompare);
    }//findMemberByEmail

    // ***************
    // FRIENDS METHODS
    // ***************

    // Add a friend to member at memberIndex
    protected void addFriends(int memberIndex, Person memberFriend) {
        members.get(memberIndex).addFriend(memberFriend);
        System.out.println(memberFriend.getFullName() + " added as a friend of " + members.get(memberIndex).getFullName());
        /* Code to add reverse friend */
        Person myFriend;
        int myFriendIndex;
        myFriend = getCurrent(memberIndex);
        myFriendIndex = findMemberByEmail(memberFriend.getEmail());
        members.get(myFriendIndex).addFriend(myFriend);
        System.out.println(myFriend.getFullName() + " added as a friend of " + members.get(myFriendIndex).getFullName());
    }//addFriends

    // *************
    // PRINT METHODS
    // *************

    protected void displayName(int index) {
        System.out.println(members.get(index).getFullName());
    }//displayName

    protected void displayMember(int index) {
        members.get(index).displayPerson();
    }//displayMember

    protected void displayEveryone() {
        for (int index = 0; index < members.size(); index++) {
            displayMember(index);
        }//for
    }//displayEveryone
}//class


