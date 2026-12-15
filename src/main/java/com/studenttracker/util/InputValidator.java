package com.studenttracker.util;

import java.util.Scanner;

/**
 * Robust terminal input helper with exception handling to prevent application crashes
 * caused by improper user input (e.g., entering letters when an integer is expected).
 */
public class InputValidator {

    private static final Scanner scanner = new Scanner(System.in);

    public static String readString(String prompt) {
        System.out.print(prompt + ": ");
        String line = scanner.nextLine().trim();
        while (line.isEmpty()) {
            System.out.print("Input cannot be empty. " + prompt + ": ");
            line = scanner.nextLine().trim();
        }
        return line;
    }

    public static String readOptionalString(String prompt, String defaultValue) {
        System.out.print(prompt + " [" + defaultValue + "]: ");
        String line = scanner.nextLine().trim();
        return line.isEmpty() ? defaultValue : line;
    }

    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("[Error] Invalid integer input. Please enter numbers only.");
            }
        }
    }

    public static int readIntRange(String prompt, int min, int max) {
        while (true) {
            int val = readInt(prompt);
            if (val >= min && val <= max) {
                return val;
            }
            System.out.printf("[Error] Value must be between %d and %d.%n", min, max);
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt + ": ");
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("[Error] Invalid decimal input. Please enter a valid number (e.g. 85.5).");
            }
        }
    }

    public static double readDoubleRange(String prompt, double min, double max) {
        while (true) {
            double val = readDouble(prompt);
            if (val >= min && val <= max) {
                return val;
            }
            System.out.printf("[Error] Value must be between %.2f and %.2f.%n", min, max);
        }
    }

    public static boolean readConfirmation(String prompt) {
        System.out.print(prompt + " (y/n): ");
        String response = scanner.nextLine().trim().toLowerCase();
        return response.equals("y") || response.equals("yes");
    }

    public static void pressEnterToContinue() {
        System.out.println("\nPress [ENTER] to continue...");
        scanner.nextLine();
    }
}
