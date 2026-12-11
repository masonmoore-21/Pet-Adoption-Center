package adoption.model;

import java.time.LocalDate;

/** A dog at the adoption center. Adds an energy level to the shared pet data. */
public class Dog extends Pet {

    private EnergyLevel energyLevel;

    public Dog(int petID, String name, int age, String breed, Gender gender,
               Size size, String furColor, boolean houseTrained,
               LocalDate dateArrived, String careInfo, EnergyLevel energyLevel) {
        super(petID, name, age, breed, gender, size, furColor,
                houseTrained, dateArrived, careInfo);
        setEnergyLevel(energyLevel);
    }

    public EnergyLevel getEnergyLevel() {
        return energyLevel;
    }

    public void setEnergyLevel(EnergyLevel energyLevel) {
        if (energyLevel == null) {
            throw new IllegalArgumentException("Energy level is required.");
        }
        this.energyLevel = energyLevel;
    }

    @Override
    public String getSpecies() {
        return "Dog";
    }

    @Override
    public String getCareInstructions() {
        String base = "Needs daily walks and regular vet visits. Energy level: "
                + energyLevel + ".";
        return getCareInfo().isEmpty() ? base : base + " " + getCareInfo();
    }
}
