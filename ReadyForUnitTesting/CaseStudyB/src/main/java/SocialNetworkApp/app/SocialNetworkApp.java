package SocialNetworkApp.app;

import java.time.LocalDate;
import java.util.Scanner;

import SocialNetworkApp.data.SeedData;
import SocialNetworkApp.domain.Administrator;
import SocialNetworkApp.domain.Member;
import SocialNetworkApp.domain.MemberRepository;
import SocialNetworkApp.menu.MenuChoice;
import SocialNetworkApp.menu.MenuChoiceParser;
import SocialNetworkApp.services.BirthdayService;
import SocialNetworkApp.services.LoginResult;
import SocialNetworkApp.services.LoginService;
import SocialNetworkApp.services.RegistrationResult;
import SocialNetworkApp.services.RegistrationService;
import SocialNetworkApp.validation.DateParser;

public class SocialNetworkApp {

    private static final LocalDate TODAY = LocalDate.now();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MemberRepository repository = SeedData.initialMembers();

        MenuChoice choice;
        do {
            printMenu();
            choice = MenuChoiceParser.parse(scanner.nextLine());

            switch (choice) {
                case LOGIN -> handleLogin(scanner, repository);
                case REGISTER -> handleRegistration(scanner, repository);
                case EXIT -> System.out.println("You have chosen to exit the Social Network");
                case INVALID -> System.out.println("Invalid choice");
            }
        } while (choice != MenuChoice.EXIT);
    }

    private static void printMenu() {
        System.out.println("\n**** SOCIAL NETWORK ****");
        System.out.println("1 - Login");
        System.out.println("2 - Register New Member");
        System.out.println("0 - Exit");
        System.out.print("Enter your choice: ");
    }

    private static void handleLogin(
            Scanner scanner,
            MemberRepository repository
    ) {
        System.out.print("Enter your email: ");
        String input = scanner.nextLine();

        LoginResult result = LoginService.login(input, repository);

        switch (result.type()) {
            case ADMIN ->
                    Administrator.adminMenu(repository);

            case NOT_FOUND ->
                    System.out.println("Member not found");

            case MEMBER -> {
                Member member = result.member();
                System.out.println("Full Name: " + member.fullName());
                System.out.println("Email: " + member.email());
                System.out.println("Home: " + member.home());

                long days = BirthdayService.daysUntilNextBirthday(
                        member.dateOfBirth(),
                        TODAY
                );
                System.out.println(days + " days until your birthday");
            }
        }
    }

    private static void handleRegistration(
            Scanner scanner,
            MemberRepository repository
    ) {
        System.out.print("Email address: ");
        String email = scanner.nextLine();

        System.out.print("First name: ");
        String first = scanner.nextLine();

        System.out.print("Last name: ");
        String last = scanner.nextLine();

        System.out.print("Home location: ");
        String home = scanner.nextLine();

        System.out.print("Date of Birth (DD-MM-YYYY): ");
        String dobInput = scanner.nextLine();

        if (!DateParser.isParsable(dobInput)) {
            System.out.println("Invalid Date");
            return;
        }

        RegistrationResult result =
                RegistrationService.register(
                        repository,
                        email,
                        first,
                        last,
                        home,
                        DateParser.parse(dobInput),
                        TODAY
                );

        System.out.println(result.type());
    }
}