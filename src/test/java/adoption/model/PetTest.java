package adoption.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class PetTest {

    private Dog newDog() {
        return new Dog("d-1", "Buddy", LocalDate.now().minusDays(10),
                "large", EnergyLevel.HIGH, "Daily walks.");
    }

    private Cat newCat() {
        return new Cat("C-1", "Mia", LocalDate.now().minusDays(5),
                "SMALL", EnergyLevel.LOW, "Litter box and fresh water.");
    }

    @Test
    void speciesAndDaysAtCenter() {
        assertEquals("Dog", newDog().getSpecies());
        assertEquals("Cat", newCat().getSpecies());
        assertEquals(10, newDog().getDaysAtCenter());
    }

    @Test
    void idAndSizeAreNormalized() {
        Dog dog = newDog();
        assertEquals("D-1", dog.getId());
        assertEquals("LARGE", dog.getSize());
    }

    @Test
    void textIsTrimmed() {
        Dog dog = new Dog("D-2", "  Max  ", LocalDate.now(), "MEDIUM",
                EnergyLevel.MEDIUM, "  Walks.  ");
        assertEquals("Max", dog.getName());
        assertEquals("Walks.", dog.getCareInstructions());
    }

    @Test
    void rejectsBlankName() {
        assertThrows(IllegalArgumentException.class, () ->
                new Dog("D-3", "   ", LocalDate.now(), "SMALL", EnergyLevel.LOW, "Walks."));
    }

    @Test
    void rejectsFutureArrivalDate() {
        assertThrows(IllegalArgumentException.class, () ->
                new Cat("C-3", "Tom", LocalDate.now().plusDays(1), "SMALL", EnergyLevel.LOW, "Food."));
    }

    @Test
    void rejectsInvalidSize() {
        assertThrows(IllegalArgumentException.class, () ->
                new Dog("D-4", "Rex", LocalDate.now(), "HUGE", EnergyLevel.HIGH, "Walks."));
        assertThrows(IllegalArgumentException.class, () ->
                new Dog("D-5", "Rex", LocalDate.now(), "ANY", EnergyLevel.HIGH, "Walks."));
    }

    @Test
    void rejectsEnergyLevelAny() {
        assertThrows(IllegalArgumentException.class, () ->
                new Dog("D-6", "Rex", LocalDate.now(), "SMALL", EnergyLevel.ANY, "Walks."));
    }

    @Test
    void optionalDetailsAreValidated() {
        Dog dog = newDog();
        assertEquals("Unknown", dog.getBreed());
        assertEquals(-1, dog.getAgeYears());
        dog.setBreed("Labrador");
        dog.setAgeYears(3);
        assertEquals("Labrador", dog.getBreed());
        assertEquals(3, dog.getAgeYears());
        assertThrows(IllegalArgumentException.class, () -> dog.setAgeYears(-1));
        assertThrows(IllegalArgumentException.class, () -> dog.setAgeYears(31));
        assertThrows(IllegalArgumentException.class, () -> dog.setBreed(" "));
    }

    @Test
    void catsAreIndoorOnlyByDefault() {
        Cat cat = newCat();
        assertTrue(cat.isIndoorOnly());
        cat.setIndoorOnly(false);
        assertFalse(cat.isIndoorOnly());
    }

    @Test
    void dogExerciseNeedsDependOnEnergy() {
        assertTrue(newDog().getExerciseNeeds().contains("Long walks"));
    }

    @Test
    void markAdoptedMakesPetUnavailable() {
        Dog dog = newDog();
        assertTrue(dog.isAvailable());
        dog.markAdopted();
        assertFalse(dog.isAvailable());
    }

    @Test
    void newPetStartsAvailable() {
        Dog dog = newDog();
        assertEquals(AdoptionStatus.AVAILABLE, dog.getAdoptionStatus());
        assertTrue(dog.isAvailable());
    }

    @Test
    void pendingPetIsNotAvailable() {
        Dog dog = newDog();
        dog.markPending();
        assertEquals(AdoptionStatus.PENDING, dog.getAdoptionStatus());
        assertFalse(dog.isAvailable());
    }

    @Test
    void cannotMarkPendingTwice() {
        Dog dog = newDog();
        dog.markPending();
        assertThrows(IllegalStateException.class, dog::markPending);
    }

    @Test
    void rejectedApplicationReturnsPetToAvailable() {
        Dog dog = newDog();
        dog.markPending();
        dog.markAvailable();
        assertTrue(dog.isAvailable());
    }

    @Test
    void adoptedPetCannotBecomeAvailableAgain() {
        Dog dog = newDog();
        dog.markAdopted();
        assertEquals(AdoptionStatus.ADOPTED, dog.getAdoptionStatus());
        assertThrows(IllegalStateException.class, dog::markAvailable);
    }

    @Test
    void summaryShowsStatus() {
        assertTrue(newCat().getSummary().contains("Status: AVAILABLE"));
    }
}
