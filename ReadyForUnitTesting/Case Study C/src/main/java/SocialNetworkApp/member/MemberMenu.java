package main.java.SocialNetworkApp.member;

import main.java.SocialNetworkApp.domain.Member;
import main.java.SocialNetworkApp.domain.MemberRepository;
import main.java.SocialNetworkApp.validation.DateParser;

import java.time.LocalDate;
import java.util.Scanner;

public final class MemberMenu {

    private static final Scanner keyboard = new Scanner(System.in);

    public static void show(MemberRepository repository, Member member) {

        MemberMenuChoice choice;

        do {
            printMenu();
            choice = MemberMenuChoiceParser.parse(keyboard.nextLine());

            switch (choice) {
                case EDIT_DETAILS -> editDetails(repository, member);
                case SUGGEST_FRIENDS -> showSuggestions(repository, member);
                case SEARCH_MEMBER -> search(repository);
                case REMOVE_FRIEND -> removeFriend(member);
                case DELETE_ACCOUNT -> {
                    deleteAccount(repository, member);
                    return;
                }
                case RETURN_TO_MAIN_MENU -> { }
                case INVALID -> System.out.println("Invalid choice");
            }
        } while (choice != MemberMenuChoice.RETURN_TO_MAIN_MENU);
    }

    private static void printMenu() {
        System.out.println("\n**** MEMBER MENU ****");
        System.out.println("1 - Edit Personal Details");
        System.out.println("2 - Suggest Friends");
        System.out.println("3 - Search Member");
        System.out.println("4 - Remove Friend");
        System.out.println("5 - Delete Account");
        System.out.println("0 - Return to Main Menu");
    }

    private static void editDetails(
            MemberRepository repository,
            Member member
    ) {
        System.out.println();
        System.out.println("Do you want to change?");
        System.out.println("1 - First Name");
        System.out.println("2 - Last Name");
        System.out.println("3 - Email");
        System.out.println("4 - Home Location");
        System.out.println("5 - Date Of Birth");
        System.out.println("0 - Return to Member Menu");
        System.out.print("Enter your choice: ");

        String choice = keyboard.nextLine();

        switch (choice) {
            case "1" -> {
                System.out.print("Enter new first name: ");
                member.setFirstName(keyboard.nextLine());
                System.out.println("First name updated");
            }

            case "2" -> {
                System.out.print("Enter new last name: ");
                member.setLastName(keyboard.nextLine());
                System.out.println("Last name updated");
            }

            case "3" -> {
                System.out.print("Enter new email address: ");
                String email = keyboard.nextLine();

                System.out.println(
                        MemberActions.changeEmail(
                                repository,
                                member,
                                email
                        ).type()
                );
            }

            case "4" -> {
                System.out.print("Enter new home location: ");
                member.setHome(keyboard.nextLine());
                System.out.println("Home location updated");
            }

            case "5" -> {
                System.out.print("Enter new date of birth (DD-MM-YYYY): ");
                String input = keyboard.nextLine();

                if (!DateParser.isParsable(input)) {
                    System.out.println("Invalid date format");
                    return;
                }

                System.out.println(
                        MemberActions.changeDateOfBirth(
                                member,
                                DateParser.parse(input),
                                LocalDate.now()
                        ).type()
                );
            }

            case "0" -> { }

            default -> System.out.println("Invalid choice");
        }
    }

    private static void showSuggestions(
            MemberRepository repository,
            Member member
    ) {
        FriendSuggestions suggestions =
                MemberActions.suggestFriends(repository, member);

        if (suggestions.isEmpty()) {
            System.out.println("No suggestions available");
            return;
        }

        suggestions.sameHome()
                .forEach(m -> System.out.println(m.fullName()));

        suggestions.friendsOfFriends()
                .forEach(m -> System.out.println(m.fullName()));
    }

    private static void search(MemberRepository repository) {
        System.out.print("Enter last name to search for: ");
        String lastName = keyboard.nextLine();

        var result =
                MemberActions.searchBySurname(
                        repository,
                        lastName
                );

        if (result.isEmpty()) {
            System.out.println("No members found with that last name");
            return;
        }

        result.forEach(
                m -> System.out.println(
                        m.fullName() + " (" + m.email() + ")"
                )
        );
    }

    private static void removeFriend(Member member) {
        System.out.print("Enter the email of the friend to remove: ");
        String email = keyboard.nextLine();

        Member friend = member.friends().stream()
                .filter(f -> f.email().equals(email))
                .findFirst()
                .orElse(null);

        if (friend == null) {
            System.out.println("That person is not one of your friends");
            return;
        }

        System.out.print("Are you sure you want to remove this friend (Y/N)? ");
        char confirm = keyboard.nextLine().charAt(0);

        System.out.println(
                MemberActions.removeFriendIfConfirmed(
                        member,
                        friend,
                        confirm
                ).type()
        );
    }

    private static void deleteAccount(
            MemberRepository repository,
            Member member
    ) {
        char confirm = keyboard.nextLine().charAt(0);

        System.out.println(
                MemberActions.deleteAccountIfConfirmed(
                        repository,
                        member,
                        confirm
                ).type()
        );
    }
}