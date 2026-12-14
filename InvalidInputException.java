package adoption.exceptions;

// ==========================================
// Eithan Shay's Part - Custom validation exception
// ==========================================

// This exception represents invalid information entered by a user.
public class InvalidInputException extends Exception {
    public InvalidInputException(String message) { super(message); }
}
