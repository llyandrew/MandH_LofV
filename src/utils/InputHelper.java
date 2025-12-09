package utils;

/*
input helper utility to read user inputs
*/

import java.util.Scanner;
import java.util.Set;

public class InputHelper {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Scanner sc = new Scanner(System.in);

    //press Q to quit anytime
    private static void checkQuit(String input) {
        if (input.equalsIgnoreCase("q")) {
            System.out.println("Exiting game...");
            System.exit(0);
        }
    }

    //read any integer (non-numeric input will be requested again)
    public static int getInt() {
        while (true) {
            String input = scanner.nextLine().trim();

            checkQuit(input); // ⭐ 加這行

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }

    public static int getIntInRange(String msg, int min, int max) {
        while (true) {
            System.out.print(msg);
            String in = sc.nextLine().trim();

            checkQuit(in); // ⭐ 加這行

            try {
                int v = Integer.parseInt(in);
                if (v < min || v > max) {
                    System.out.println("Out of range (" + min + " ~ " + max + ")");
                    continue;
                }
                return v;
            } catch (Exception e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    //read an integer between min and max (inclusive)
    public static int getIntInRange(int min, int max) {
        while (true) {
            int value = getInt(); //getInt Q
            if (value >= min && value <= max) {
                return value;
            }
            System.out.print("Please enter a number between " + min + " and " + max + ": ");
        }
    }

    //allow input of 0 (cancel), or an integer between 1 and max
    public static int getIntAllowZero(int max) {
        while (true) {
            String input = scanner.nextLine().trim();

            checkQuit(input);

            int value;
            try {
                value = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter 0 or 1–" + max + ": ");
                continue;
            }

            if (value == 0) return 0;
            if (value >= 1 && value <= max) return value;

            System.out.print("Out of range. Enter 0 or 1–" + max + ": ");
        }
    }


    //limit input to a specified set of characters wasd
    public static String getAllowedString(Set<String> allowedSet) {
        while (true) {
            String input = scanner.nextLine().trim().toUpperCase();

            checkQuit(input);

            if (input.isEmpty()) {
                System.out.print("Please enter a command: ");
                continue;
            }

            if (allowedSet.contains(input)) {
                return input;
            }

            System.out.print("Invalid command. Allowed: " + allowedSet + " → Try again: ");
        }
    }


    //read a non-empty string
    public static String getNonEmptyString() {
        while (true) {
            String input = scanner.nextLine().trim();

            checkQuit(input); 

            if (!input.isEmpty()) return input;
            System.out.print("Input cannot be empty: ");
        }
    }
}
