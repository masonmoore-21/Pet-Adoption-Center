package adoption;

// ==========================================
// Eithan Shay's Part - System tests
// ==========================================

import adoption.exceptions.InvalidInputException;
import adoption.model.*;
import adoption.service.AdoptionCenter;
import adoption.service.PetSearch;
import adoption.service.PetMatcher;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AdoptionCenterTest {
    @Test
    void addingPetMakesItAvailable() {
        AdoptionCenter center = new AdoptionCenter();
        Pet dog = new Dog("D-1", "Rex", LocalDate.now(), "LARGE",
                EnergyLevel.HIGH, "Daily exercise.");
        center.addPet(dog);
        assertEquals(1, center.getAvailablePets().size());
    }

    @Test
    void searchReturnsOnlyRequestedSpecies() {
        AdoptionCenter center = new AdoptionCenter();
        center.addPet(new Dog("D-1", "Rex", LocalDate.now(), "LARGE", EnergyLevel.HIGH, "Walks."));
        center.addPet(new Cat("C-1", "Milo", LocalDate.now(), "SMALL", EnergyLevel.LOW, "Indoor care."));
        assertEquals("Dog", PetSearch.bySpecies(center.getAvailablePets(), "dog").get(0).getSpecies());
    }

    @Test
    void matchingUsesSizeAndEnergyPreferences() {
        AdoptionCenter center = new AdoptionCenter();
        center.addPet(new Dog("D-1", "Rex", LocalDate.now(), "LARGE", EnergyLevel.HIGH, "Walks."));
        center.addPet(new Cat("C-1", "Milo", LocalDate.now(), "SMALL", EnergyLevel.LOW, "Indoor care."));
        Adopter adopter = new Adopter("A-1", "Alex", "alex@example.com", "555-123-4567",
                PetSize.SMALL, EnergyLevel.LOW);
        List<Pet> matches = PetMatcher.match(center.getAvailablePets(), adopter);
        assertEquals(1, matches.size());
        assertEquals("Milo", matches.get(0).getName());
    }

    @Test
    void adoptedPetIsNoLongerAvailable() throws InvalidInputException {
        AdoptionCenter center = new AdoptionCenter();
        Pet dog = new Dog("D-1", "Rex", LocalDate.now(), "LARGE", EnergyLevel.HIGH, "Walks.");
        Adopter adopter = new Adopter("A-1", "Alex", "alex@example.com", "555-123-4567",
                PetSize.ANY, EnergyLevel.ANY);
        center.addPet(dog);
        center.registerAdopter(adopter);
        center.recordAdoption("D-1", "A-1");
        assertTrue(center.getAvailablePets().isEmpty());
        assertFalse(dog.isAvailable());
    }

    @Test
    void duplicatePetIdsAreRejected() {
        AdoptionCenter center = new AdoptionCenter();
        center.addPet(new Dog("D-1", "Rex", LocalDate.now(), "LARGE", EnergyLevel.HIGH, "Walks."));
        assertThrows(IllegalArgumentException.class, () ->
                center.addPet(new Cat("D-1", "Milo", LocalDate.now(), "SMALL", EnergyLevel.LOW, "Care.")));
    }
}
