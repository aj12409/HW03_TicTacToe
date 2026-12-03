import java.util.Scanner;

public class SafeInput {

    /**
     * Prompts the user until a valid integer within [low, high] is entered.
     */
    public static int getRangedInt(Scanner console, String prompt, int low, int high) {
        int input = 0;
        boolean done = false;

        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (console.hasNextInt()) {
                input = console.nextInt();
                console.nextLine(); // clear newline from buffer
                if (input >= low && input <= high) {
                    done = true;
                } else {
                    System.out.println("Input out of range. Enter a number between " + low + " and " + high + ".");
                }
            } else {
                String trash = console.nextLine();
                System.out.println("Invalid input (\"" + trash + "\"). Enter a whole number.");
            }
        } while (!done);

        return input;
    }

    /**
     * Prompts the user for a Yes or No answer and returns true for Yes, false for No.
     */
    public static boolean getYNConfirm(Scanner console, String prompt) {
        while (true) {
            System.out.print(prompt + " [Y/N]: ");
            String response = console.nextLine().trim();

            if (response.equalsIgnoreCase("Y") || response.equalsIgnoreCase("Yes")) {
                return true;
            } else if (response.equalsIgnoreCase("N") || response.equalsIgnoreCase("No")) {
                return false;
            } else {
                System.out.println("Invalid response. Please enter Y or N.");
            }
        }
    }

    /**
     * Prompts the user until a non-empty, non-whitespace string is entered.
     */
    public static String getNonZeroLenString(Scanner console, String prompt) {
        String retString;
        do {
            System.out.print(prompt + ": ");
            retString = console.nextLine();
        } while (retString.trim().isEmpty());

        return retString;
    }
}
