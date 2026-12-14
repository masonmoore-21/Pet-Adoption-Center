package adoption.service;

// ==========================================
// Eithan Shay's Part - Input validation and sanitization
// ==========================================

import adoption.exceptions.InvalidInputException;
import java.util.Scanner;

// Centralizing input checks avoids repeating validation logic in every menu option.
public final class InputHelper {
    private InputHelper() { }

    public static String readRequiredText(Scanner scanner, String prompt) throws InvalidInputException {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) throw new InvalidInputException("No input was received.");
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) throw new InvalidInputException("This field cannot be blank.");
        // Remove control characters so unusual pasted input is not stored as-is.
        value = value.replaceAll("[\\p{Cntrl}&&[^\\t]]", "");
        if (value.length() > 100) throw new InvalidInputException("Input must be 100 characters or fewer.");
        return value;
    }

    public static int readInt(Scanner scanner, String prompt, int min, int max) throws InvalidInputException {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) throw new InvalidInputException("No input was received.");
        String value = scanner.nextLine().trim();
        try {
            int number = Integer.parseInt(value);
            if (number < min || number > max)
                throw new InvalidInputException("Enter a number from " + min + " to " + max + ".");
            return number;
        } catch (NumberFormatException ex) {
            throw new InvalidInputException("Please enter a whole number.");
        }
    }

    public static String readEmail(Scanner scanner, String prompt) throws InvalidInputException {
        String email = readRequiredText(scanner, prompt);
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
            throw new InvalidInputException("Please enter a valid email address.");
        return email;
    }

    public static String readPhone(Scanner scanner, String prompt) throws InvalidInputException {
        String phone = readRequiredText(scanner, prompt);
        String digits = phone.replaceAll("\\D", "");
        if (!digits.matches("\\d{10,15}"))
            throw new InvalidInputException("Phone number must contain 10 to 15 digits.");
        return phone;
    }

    public static <T extends Enum<T>> T readEnum(Scanner scanner, String prompt, Class<T> enumType)
            throws InvalidInputException {
        String value = readRequiredText(scanner, prompt).toUpperCase();
        try {
            return Enum.valueOf(enumType, value);
        } catch (IllegalArgumentException ex) {
            throw new InvalidInputException("Choose one of the listed values.");
        }
    }
}
