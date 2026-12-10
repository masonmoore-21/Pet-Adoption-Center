package tests;

import classes.Adopter;
import enums.PetSize;
import enums.EnergyLevel;
import exceptions.InvalidInputException;

public class AdopterTest {

    public static void main(String[] args) {

        try {
            Adopter adopter = new Adopter(
                    "John",
                    "Doe",
                    25,
                    "john@email.com",
                    "2175551234",
                    false,
                    true,
                    PetSize.MEDIUM,
                    EnergyLevel.HIGH
            );

            System.out.println("Adopter test passed!");
            try {
                Adopter badAdopter = new Adopter(
                        "James",
                        "Lebron",
                        22,
                        "notanemail",
                        "2175551234",
                        false,
                        false,
                        PetSize.SMALL,
                        EnergyLevel.LOW
                );

            } catch (InvalidInputException e) {
                System.out.println("Invalid email test passed!");
            }

        } catch (InvalidInputException e) {
            System.out.println("Adopter test failed: " + e.getMessage());
        }
    }
}