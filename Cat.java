package adoption.model;

// ==========================================
// Eithan Shay's Part - Cat model
// ==========================================

import java.time.LocalDate;

// Cat extends Pet and supplies cat-specific species information.
public class Cat extends Pet {
    public Cat(String id, String name, LocalDate dateArrived, String size,
               EnergyLevel energyLevel, String careInstructions) {
        super(id, name, dateArrived, size, energyLevel, careInstructions);
    }

    @Override public String getSpecies() { return "Cat"; }
}
