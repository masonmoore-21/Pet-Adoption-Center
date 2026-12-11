package adoption.model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

class PetTest {

    private Dog newDog() {
        return new Dog(1, "Buddy", 3, "Labrador", Gender.MALE, Size.LARGE,
                "Yellow", true, LocalDate.now().minusDays(10),
                "Likes fetch", EnergyLevel.HIGH);
    }

    private Cat newCat() {
        return new Cat(2, "Mia", 2, "Siamese", Gender.FEMALE, Size.SMALL,
                "Cream", true, LocalDate.now().minusDays(5), "", true);
    }

    @Test
    void speciesAndDaysAtCenter() {
        assertEquals("Dog", newDog().getSpecies());
        assertEquals("Cat", newCat().getSpecies());
        assertEquals(10, newDog().getDaysAtCenter());
    }

    @Test
    void careInstructionsDifferBySpecies() {
        assertTrue(newDog().getCareInstructions().contains("walks"));
        assertTrue(newCat().getCareInstructions().contains("litter"));
    }

    @Test
    void rejectsBlankName() {
        assertThrows(IllegalArgumentException.class, () -> newDog().setName("   "));
    }

    @Test
    void rejectsNegativeAge() {
        assertThrows(IllegalArgumentException.class, () -> newDog().setAge(-1));
    }

    @Test
    void rejectsFutureArrivalDate() {
        assertThrows(IllegalArgumentException.class, () ->
                new Cat(3, "Tom", 1, "Tabby", Gender.MALE, Size.SMALL, "Gray",
                        true, LocalDate.now().plusDays(1), "", false));
    }

    @Test
    void trimsText() {
        Dog dog = newDog();
        dog.setName("  Max  ");
        assertEquals("Max", dog.getName());
    }

    @Test
    void adoptionStatusFlow() {
        Dog dog = newDog();
        assertTrue(dog.isAvailable());
        dog.markPending();
        assertEquals(AdoptionStatus.PENDING, dog.getAdoptionStatus());
        assertThrows(IllegalStateException.class, dog::markPending);
        dog.markAdopted();
        assertThrows(IllegalStateException.class, dog::markAdopted);
        assertThrows(IllegalStateException.class, dog::markAvailable);
    }
}
