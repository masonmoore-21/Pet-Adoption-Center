package adoption;

// ==========================================
// Eithan Shay's Part
// Member 3 - System Development
// Pet Adoption Management System
// ==========================================

import adoption.exceptions.InvalidInputException;
import adoption.model.*;
import adoption.service.AdoptionCenter;
import adoption.service.InputHelper;
import adoption.service.PetMatcher;
import adoption.service.PetSearch;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    // One scanner is shared so input is not accidentally consumed by multiple scanners.
    private static final Scanner SCANNER = new Scanner(System.in);

    // The center object keeps the pet and adopter information for the running program.
    private static final AdoptionCenter CENTER = new AdoptionCenter();

    public static void main(String[] args) {
        // Add sample pets so the menu has information to display when first launched.
        loadSamplePets();

        System.out.println("====================================");
        System.out.println("       PET ADOPTION CENTER");
        System.out.println("====================================");

        boolean running = true;
        while (running) {
            printMenu();
            try {
                int choice = InputHelper.readInt(SCANNER, "Choose an option: ", 1, 7);
                switch (choice) {
                    case 1 -> showPets();
                    case 2 -> searchPets();
                    case 3 -> registerAdopter();
                    case 4 -> showAdopters();
                    case 5 -> matchPets();
                    case 6 -> recordAdoption();
                    case 7 -> {
                        running = false;
                        System.out.println("Thank you for visiting the Pet Adoption Center.");
                    }
                    default -> System.out.println("Please choose a listed option.");
                }
            } catch (InvalidInputException ex) {
                // Display a helpful message instead of allowing bad input to crash the program.
                System.out.println("Input error: " + ex.getMessage());
            } catch (RuntimeException ex) {
                // Last-resort handling keeps an unexpected menu error from abruptly ending the app.
                System.out.println("Something went wrong. Please try again.");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("1. View available pets");
        System.out.println("2. Search pets by species");
        System.out.println("3. Register an adopter");
        System.out.println("4. View registered adopters");
        System.out.println("5. Match pets to an adopter");
        System.out.println("6. Record an adoption");
        System.out.println("7. Exit");
    }

    private static void loadSamplePets() {
        // These examples make it easier to test the application before adding real records.
        CENTER.addPet(new Dog("D-100", "Buddy", LocalDate.now().minusDays(12),
                "Medium", EnergyLevel.HIGH, "Daily walks and regular brushing."));
        CENTER.addPet(new Cat("C-200", "Luna", LocalDate.now().minusDays(20),
                "Small", EnergyLevel.LOW, "Indoor care, fresh water, and daily play."));
    }

    private static void showPets() {
        List<Pet> pets = CENTER.getAvailablePets();
        if (pets.isEmpty()) {
            System.out.println("There are currently no available pets.");
            return;
        }
        pets.forEach(pet -> System.out.println(pet.getSummary()));
    }

    private static void searchPets() throws InvalidInputException {
        String species = InputHelper.readRequiredText(SCANNER, "Enter species (Dog/Cat): ");
        List<Pet> results = PetSearch.bySpecies(CENTER.getAvailablePets(), species);
        if (results.isEmpty()) System.out.println("No available pets matched that species.");
        else results.forEach(pet -> System.out.println(pet.getSummary()));
    }

    private static void registerAdopter() throws InvalidInputException {
        String name = InputHelper.readRequiredText(SCANNER, "Full name: ");
        String email = InputHelper.readEmail(SCANNER, "Email: ");
        String phone = InputHelper.readPhone(SCANNER, "Phone number: ");
        PetSize size = InputHelper.readEnum(SCANNER, "Preferred size (SMALL/MEDIUM/LARGE/ANY): ", PetSize.class);
        EnergyLevel energy = InputHelper.readEnum(SCANNER, "Preferred energy (LOW/MEDIUM/HIGH/ANY): ", EnergyLevel.class);

        // A generated ID avoids asking users to create their own unique record number.
        String adopterId = "A-" + (CENTER.getAdopters().size() + 1);
        Adopter adopter = new Adopter(adopterId, name, email, phone, size, energy);
        CENTER.registerAdopter(adopter);
        System.out.println("Adopter registered successfully. ID: " + adopterId);
    }

    private static void showAdopters() {
        if (CENTER.getAdopters().isEmpty()) {
            System.out.println("No adopters have registered yet.");
            return;
        }
        CENTER.getAdopters().forEach(adopter -> System.out.println(adopter));
    }

    private static void matchPets() throws InvalidInputException {
        if (CENTER.getAdopters().isEmpty()) {
            System.out.println("Register an adopter first.");
            return;
        }
        String id = InputHelper.readRequiredText(SCANNER, "Enter adopter ID: ");
        Adopter adopter = CENTER.findAdopter(id)
                .orElseThrow(() -> new InvalidInputException("No adopter found with that ID."));
        List<Pet> matches = PetMatcher.match(CENTER.getAvailablePets(), adopter);
        if (matches.isEmpty()) System.out.println("No pets currently match those preferences.");
        else {
            System.out.println("Pets matching " + adopter.getName() + "'s preferences:");
            matches.forEach(pet -> System.out.println(pet.getSummary()));
        }
    }

    private static void recordAdoption() throws InvalidInputException {
        String petId = InputHelper.readRequiredText(SCANNER, "Pet ID to adopt: ");
        String adopterId = InputHelper.readRequiredText(SCANNER, "Adopter ID: ");
        CENTER.recordAdoption(petId, adopterId);
        System.out.println("Adoption recorded successfully.");
    }
}
