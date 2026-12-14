package adoption.model;

import java.time.LocalDate;

/** A dog at the adoption center. */
public class Dog extends Pet {

    public Dog(String id, String name, LocalDate dateArrived, String size,
               EnergyLevel energyLevel, String careInstructions) {
        super(id, name, dateArrived, size, energyLevel, careInstructions);
    }

    @Override
    public String getSpecies() {
        return "Dog";
    }

    /** @return how much exercise this dog needs, based on its energy level */
    public String getExerciseNeeds() {
        switch (getEnergyLevel()) {
            case LOW:
                return "Short daily walks";
            case HIGH:
                return "Long walks and active play every day";
            default:
                return "Regular daily walks and playtime";
        }
    }

    @Override
    public String getSummary() {
        return super.getSummary() + " | Exercise: " + getExerciseNeeds();
    }
}
