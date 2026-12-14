package adoption.model;

import java.time.LocalDate;

/** A cat at the adoption center. Cats are indoor-only unless staff say otherwise. */
public class Cat extends Pet {
    private boolean indoorOnly = true;

    public Cat(String id, String name, LocalDate dateArrived, String size,
               EnergyLevel energyLevel, String careInstructions) {
        super(id, name, dateArrived, size, energyLevel, careInstructions);
    }

    @Override
    public String getSpecies() {
        return "Cat";
    }

    public boolean isIndoorOnly() {
        return indoorOnly;
    }

    public void setIndoorOnly(boolean indoorOnly) {
        this.indoorOnly = indoorOnly;
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | Indoor only: " + (indoorOnly ? "yes" : "no");
    }
}
