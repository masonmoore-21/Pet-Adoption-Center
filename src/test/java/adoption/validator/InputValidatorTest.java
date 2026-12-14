package adoption.validator;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class InputValidatorTest {

    @Test
    void acceptsNormalEmails() {
        assertTrue(InputValidator.validEmail("jane@example.com"));
        assertTrue(InputValidator.validEmail("  jane.q+pets@mail.example.org  "));
    }

    @Test
    void rejectsBadEmails() {
        assertFalse(InputValidator.validEmail(null));
        assertFalse(InputValidator.validEmail(""));
        assertFalse(InputValidator.validEmail("jane@"));
        assertFalse(InputValidator.validEmail("jane example.com"));
        assertFalse(InputValidator.validEmail("jane@example"));
        assertFalse(InputValidator.validEmail("notanemail"));
    }

    @Test
    void acceptsNormalPhones() {
        assertTrue(InputValidator.validPhone("5551234567"));
        assertTrue(InputValidator.validPhone("555-123-4567"));
        assertTrue(InputValidator.validPhone("(555) 123-4567"));
        assertTrue(InputValidator.validPhone("+1 555 123 4567"));
    }

    @Test
    void rejectsBadPhones() {
        assertFalse(InputValidator.validPhone(null));
        assertFalse(InputValidator.validPhone("12345"));
        assertFalse(InputValidator.validPhone("555-CALL-NOW"));
        assertFalse(InputValidator.validPhone("1234567890123456"));
    }
}
