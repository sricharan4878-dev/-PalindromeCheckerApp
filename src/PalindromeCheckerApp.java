import java.util.Scanner;

public class PalindromeCheckerApp {

    // UC9 Concept Included: Reusable Method
    public static boolean isPalindrome(String input) {

        if (input == null || input.isEmpty()) {
            return false;
        }

        // UC4 - Case Insensitive
        input = input.toLowerCase();

        // UC5 & UC6 - Remove spaces and special characters
        input = input.replaceAll("[^a-z0-9]", "");

        String reversed = new StringBuilder(input).reverse().toString();

        return input.equals(reversed);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // UC1 - Welcome Message
        System.out.println("=================================");
        System.out.println("     PALINDROME CHECKER APP");
        System.out.println("=================================");

        // UC2 - Hardcoded Palindrome
        String hardcoded = "madam";
        System.out.println("\nHardcoded Test Word: " + hardcoded);
        if (isPalindrome(hardcoded)) {
            System.out.println("Result: Palindrome");
        } else {
            System.out.println("Result: Not a Palindrome");
        }

        // UC7 - Menu Driven Program
        int choice;

        do {
            System.out.println("\nMenu:");
            System.out.println("1. Check Palindrome");
            System.out.println("2. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    // UC3 - User Input
                    System.out.print("Enter a word or sentence: ");
                    String input = scanner.nextLine();

                    if (input.trim().isEmpty()) {
                        System.out.println("Invalid input! Please enter valid text.");
                        break;
                    }

                    if (isPalindrome(input)) {
                        System.out.println("Result: Palindrome");
                    } else {
                        System.out.println("Result: Not a Palindrome");
                    }
                    break;

                case 2:
                    System.out.println("Exiting Application...");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1 or 2.");
            }

        } while (choice != 2);

        scanner.close();
    }
}
