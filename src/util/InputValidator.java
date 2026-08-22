package src.util;

import java.util.Scanner;

public class InputValidator {
    private InputValidator(){}

    public static int readInt(Scanner scanner, String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static double readDouble(Scanner scanner, String message) {
         while (true) {
            System.out.print(message);
            String input = scanner.nextLine();

            try {
                return Double.parseDouble(input.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
    
    public static String readString(Scanner scanner, String message) {
         while (true) {
            System.out.print(message);
            String input = scanner.nextLine();

            if (!input.isBlank()) {
                return input;
            }
            System.out.println("This field cannot be empty");
        }
    }

    public static String readEmail(Scanner scanner, String message) {
         while (true) {
            System.out.print(message);
            String input = scanner.nextLine();

            if (input.contains("@") && input.contains(".")) {
                return input;
            }
            System.out.println("Please enter a valid email.");
        }
    }
}
