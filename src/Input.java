import java.util.Scanner;

public class Input {
    private static final Scanner sc = new Scanner(System.in);

    public static String text(String message) {
        System.out.print(message);
        return sc.nextLine().trim();
    }

    public static int number(String message) {
        while (true) {
            try {
                return Integer.parseInt(text(message));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static double decimal(String message) {
        while (true) {
            try {
                return Double.parseDouble(text(message));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
