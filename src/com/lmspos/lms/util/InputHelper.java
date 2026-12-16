package com.lmspos.lms.util;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class InputHelper {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!SCANNER.hasNextLine()) System.exit(0);
            String value = SCANNER.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This cannot be empty.");
        }
    }

    /** Like readText, but an empty answer is allowed (used for "press Enter to keep"). */
    public static String readOptional(String prompt) {
        System.out.print(prompt);
        if (!SCANNER.hasNextLine()) System.exit(0);
        return SCANNER.nextLine().trim();
    }

    public static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    public static int readInt(String prompt, int min, int max) {
        int value = readInt(prompt);
        while (value < min || value > max) {
            System.out.println("Enter a number from " + min + " to " + max + ".");
            value = readInt(prompt);
        }
        return value;
    }

    public static double readDouble(String prompt, double min, double max) {
        while (true) {
            try {
                double value = Double.parseDouble(readText(prompt));
                if (value >= min && value <= max) return value;
                System.out.println("Enter an amount from " + min + " to " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    public static boolean readYesNo(String prompt) {
        while (true) {
            String value = readText(prompt + " (y/n): ").toLowerCase();
            if (value.equals("y") || value.equals("yes")) return true;
            if (value.equals("n") || value.equals("no")) return false;
            System.out.println("Please type y or n.");
        }
    }

    public static LocalDate readDate(String prompt) {
        while (true) {
            try {
                return LocalDate.parse(readText(prompt + " (yyyy-mm-dd): "));
            } catch (DateTimeParseException e) {
                System.out.println("Use the format yyyy-mm-dd, for example 2026-12-31.");
            }
        }
    }
}
