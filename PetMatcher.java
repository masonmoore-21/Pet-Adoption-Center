package adoption.service;

// ==========================================
// Eithan Shay's Part - Adopter preference matching
// ==========================================

import adoption.model.Adopter;
import adoption.model.Pet;
import adoption.model.PetSize;
import adoption.model.EnergyLevel;

import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

// This class compares an adopter's preferences with the available pets.
public final class PetMatcher {
    private PetMatcher() { }

    public static List<Pet> match(List<Pet> pets, Adopter adopter) {
        if (pets == null || adopter == null) return List.of();

        return pets.stream()
                .filter(Pet::isAvailable)
                .filter(pet -> sizeMatches(pet.getSize(), adopter.getPreferredSize()))
                .filter(pet -> adopter.getPreferredEnergy() == EnergyLevel.ANY
                        || pet.getEnergyLevel() == adopter.getPreferredEnergy())
                .collect(Collectors.toUnmodifiableList());
    }

    private static boolean sizeMatches(String petSize, PetSize preference) {
        return preference == PetSize.ANY ||
                petSize.trim().toUpperCase(Locale.ROOT).equals(preference.name());
    }
}
