package adoption.model;

import java.time.LocalDate;

/** A cat at the adoption center. Adds an indoor-only flag to the shared pet data. */
public class Cat extends Pet {

    private boolean indoorOnly;

    public Cat(int petID, String name, int age, String breed, Gender gender,
               Size size, String furColor, boolean houseTrained,
               LocalDate dateArrived, String careInfo, boolean indoorOnly) {
        super(petID, name, age, breed, gender, size, furColor,
                houseTrained, dateArrived, careInfo);
        this.indoorOnly = indoorOnly;
    }

    public boolean isIndoorOnly() {
        return indoorOnly;
    }

    public void setIndoorOnly(boolean indoorOnly) {
        this.indoorOnly = indoorOnly;
    }

    @Override
    public String getSpecies() {
        return "Cat";
    }

    @Override
    public String getCareInstructions() {
        String base = "Needs a litter box, scratching post and regular vet visits."
                + (indoorOnly ? " Indoor only." : " Can go outdoors.");
        return getCareInfo().isEmpty() ? base : base + " " + getCareInfo();
    }
}
