package adoption.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import adoption.exceptions.InvalidInputException;
import org.junit.jupiter.api.Test;

class AdopterTest {

    private Adopter newAdopter() throws InvalidInputException {
        return new Adopter("a-1", "Jane", "Public", 34, "jane@example.com",
                "(555) 123-4567", true, false, PetSize.SMALL, EnergyLevel.LOW);
    }

    // The next two tests keep the scenarios from the original AdopterTest, which
    // was a main() program, so they now run automatically with mvn test.
    @Test
    void originalScenarioValidAdopterIsAccepted() throws InvalidInputException {
        Adopter adopter = new Adopter("A-10", "John", "Doe", 25, "john@email.com",
                "2175551234", false, true, PetSize.MEDIUM, EnergyLevel.HIGH);
        assertEquals("John Doe", adopter.getName());
        assertFalse(adopter.hasChildren());
        assertTrue(adopter.hasOtherPets());
        assertEquals(PetSize.MEDIUM, adopter.getPreferredSize());
        assertEquals(EnergyLevel.HIGH, adopter.getPreferredEnergy());
    }

    @Test
    void originalScenarioInvalidEmailIsRejected() {
        assertThrows(InvalidInputException.class, () ->
                new Adopter("A-11", "James", "Lebron", 22, "notanemail",
                        "2175551234", false, false, PetSize.SMALL, EnergyLevel.LOW));
    }

    @Test
    void fullConstructorStoresDetails() throws InvalidInputException {
        Adopter adopter = newAdopter();
        assertEquals("A-1", adopter.getId());
        assertEquals("Jane Public", adopter.getName());
        assertEquals(34, adopter.getAge());
        assertEquals("jane@example.com", adopter.getEmail());
        assertTrue(adopter.hasChildren());
        assertFalse(adopter.hasOtherPets());
        assertEquals(PetSize.SMALL, adopter.getPreferredSize());
        assertEquals(EnergyLevel.LOW, adopter.getPreferredEnergy());
    }

    @Test
    void adopterIsAPerson() throws InvalidInputException {
        Person person = newAdopter();
        assertEquals("Jane", person.getFirstName());
        assertEquals("Public", person.getLastName());
    }

    @Test
    void fullConstructorRejectsBadPhoneAndBlankId() {
        assertThrows(InvalidInputException.class, () ->
                new Adopter("A-12", "Jane", "Public", 30, "jane@example.com",
                        "12345", false, false, PetSize.SMALL, EnergyLevel.LOW));
        assertThrows(InvalidInputException.class, () ->
                new Adopter("  ", "Jane", "Public", 30, "jane@example.com",
                        "5551234567", false, false, PetSize.SMALL, EnergyLevel.LOW));
    }

    @Test
    void fullConstructorRejectsMissingPreferences() {
        assertThrows(InvalidInputException.class, () ->
                new Adopter("A-13", "Jane", "Public", 30, "jane@example.com",
                        "5551234567", false, false, null, EnergyLevel.LOW));
    }

    @Test
    void menuConstructorSplitsFullName() {
        Adopter adopter = new Adopter("A-2", "Jane Q Public", "jane@example.com",
                "555-123-4567", PetSize.ANY, EnergyLevel.ANY);
        assertEquals("Jane", adopter.getFirstName());
        assertEquals("Q Public", adopter.getLastName());
        assertEquals("Jane Q Public", adopter.getName());
        assertEquals(-1, adopter.getAge());
        assertFalse(adopter.hasChildren());
        assertFalse(adopter.hasOtherPets());
    }

    @Test
    void singleWordNameIsAllowed() {
        Adopter adopter = new Adopter("A-3", "Madonna", "m@example.com",
                "5551234567", PetSize.MEDIUM, EnergyLevel.MEDIUM);
        assertEquals("Madonna", adopter.getName());
        assertEquals("", adopter.getLastName());
    }

    @Test
    void menuConstructorRejectsBadInput() {
        assertThrows(IllegalArgumentException.class, () ->
                new Adopter("A-4", "Jane Public", "not-an-email", "5551234567",
                        PetSize.SMALL, EnergyLevel.LOW));
        assertThrows(IllegalArgumentException.class, () ->
                new Adopter("A-5", "Jane Public", "jane@example.com", "12345",
                        PetSize.SMALL, EnergyLevel.LOW));
        assertThrows(IllegalArgumentException.class, () ->
                new Adopter("A-6", "   ", "jane@example.com", "5551234567",
                        PetSize.SMALL, EnergyLevel.LOW));
        assertThrows(IllegalArgumentException.class, () ->
                new Adopter("A-7", "Jane Public", "jane@example.com", "5551234567",
                        null, EnergyLevel.LOW));
    }

    @Test
    void idsAreStoredInUpperCase() {
        Adopter adopter = new Adopter("  a-8  ", "Jane Public", "jane@example.com",
                "5551234567", PetSize.SMALL, EnergyLevel.LOW);
        assertEquals("A-8", adopter.getId());
    }

    @Test
    void toStringShowsKeyDetails() throws InvalidInputException {
        String text = newAdopter().toString();
        assertTrue(text.contains("A-1"));
        assertTrue(text.contains("Jane Public"));
        assertTrue(text.contains("Children: yes"));
    }
}
