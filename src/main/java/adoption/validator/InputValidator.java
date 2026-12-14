package adoption.validator;

public class InputValidator {

    public static boolean validEmail(String email) {
        return email != null &&
                email.contains("@") &&
                email.contains(".");
    }

    public static boolean validPhone(String phone) {
        if (phone == null) {
            return false;
        }

        String numbers = phone.replaceAll("[^0-9]", "");

        // Changed for the merge: was "exactly 10 digits". The menu accepts 10 to 15
        // digits, so this now matches it and numbers with a country code still work.
        return numbers.length() >= 10 && numbers.length() <= 15;
    }
}
