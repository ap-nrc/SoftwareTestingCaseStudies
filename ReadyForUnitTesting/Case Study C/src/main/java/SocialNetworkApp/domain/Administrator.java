package main.java.SocialNetworkApp.domain;

import main.java.SocialNetworkApp.admin.AdminActionResult;
import main.java.SocialNetworkApp.admin.AdminMenuChoice;
import main.java.SocialNetworkApp.admin.AdminMenuChoiceParser;
import main.java.SocialNetworkApp.admin.AdminService;

import java.util.List;
import java.util.Scanner;

public class Administrator {

    private static final Scanner keyboard = new Scanner(System.in);

    public static void adminMenu(MemberRepository repository) {

        AdminMenuChoice choice;

        do {
            printAdminMenu();
            choice = AdminMenuChoiceParser.parse(keyboard.nextLine());

            switch (choice) {

                case LIST_MEMBERS -> listMembers(repository);

                case REMOVE_MEMBER -> removeMember(repository);

                case RETURN_TO_MAIN_MENU -> { }

                case INVALID ->
                        System.out.println("Invalid choice");
            }

        } while (choice != AdminMenuChoice.RETURN_TO_MAIN_MENU);
    }

    private static void printAdminMenu() {
        System.out.println("\n**** ADMINISTRATOR MENU ****");
        System.out.println("2 - Remove a Member");
        System.out.println("1 - List All Members");
        System.out.println("0 - Return to Main Menu");
        System.out.print("Enter your choice: ");
    }

    private static void listMembers(MemberRepository repository) {
        List<Member> members = AdminService.listAllMembers(repository);
        members.forEach(member ->
                System.out.println(member.fullName() + " (" + member.email() + ")")
        );
    }

    private static void removeMember(MemberRepository repository) {
        System.out.print("Enter the email of the member to be removed: ");
        String email = keyboard.nextLine();

        System.out.print("Do you want to remove this member (Y/N)? ");
        char confirmation = keyboard.nextLine().toUpperCase().charAt(0);

        AdminActionResult result =
                AdminService.removeMember(repository, email, confirmation);

        switch (result.type()) {
            case MEMBER_REMOVED ->
                    System.out.println("Member removed");
            case MEMBER_NOT_FOUND ->
                    System.out.println("Warning: member not found");
            case REMOVAL_CANCELLED ->
                    System.out.println("Removal cancelled");
        }
    }
}
