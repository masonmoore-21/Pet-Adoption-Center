package classes;

import enums.PetSize;
import enums.EnergyLevel;
import validator.InputValidator;
import exceptions.InvalidInputException;

public class Adopter extends Person {

    private boolean hasChildren;
    private boolean hasOtherPets;
    private PetSize preferredSize;
    private EnergyLevel preferredEnergy;


    public Adopter(String firstName, String lastName, int age,
                   String email, String phone,
                   boolean hasChildren, boolean hasOtherPets,
                   PetSize preferredSize, EnergyLevel preferredEnergy)
            throws InvalidInputException {

        super(firstName, lastName, age, email, phone);

        if (!InputValidator.validEmail(email)) {
            throw new InvalidInputException("Invalid email address.");
        }

        if (!InputValidator.validPhone(phone)) {
            throw new InvalidInputException("Invalid phone number.");
        }

        this.hasChildren = hasChildren;
        this.hasOtherPets = hasOtherPets;
        this.preferredSize = preferredSize;
        this.preferredEnergy = preferredEnergy;
    }


    public boolean hasChildren() {
        return hasChildren;
    }

    public boolean hasOtherPets() {
        return hasOtherPets;
    }


    public PetSize getPreferredSize() {
        return preferredSize;
    }

    public EnergyLevel getPreferredEnergy() {
        return preferredEnergy;
    }
}