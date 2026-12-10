package validator;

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

        return numbers.length() == 10;
    }
}
