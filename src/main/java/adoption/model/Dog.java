package adoption.model;

// ==========================================
// Eithan Shay's Part - Dog model
// ==========================================

import java.time.LocalDate;

// Dog extends Pet and supplies dog-specific species information.
public class Dog extends Pet {
    public Dog(String id, String name, LocalDate dateArrived, String size,
               EnergyLevel energyLevel, String careInstructions) {
        super(id, name, dateArrived, size, energyLevel, careInstructions);
    }

    @Override public String getSpecies() { return "Dog"; }
}
