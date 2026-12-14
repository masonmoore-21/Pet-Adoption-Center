package adoption.service;

// ==========================================
// Eithan Shay's Part - Pet search functionality
// ==========================================

import adoption.model.Pet;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

// Search methods are kept separate from the menu so they can be reused and tested.
public final class PetSearch {
    private PetSearch() { }

    public static List<Pet> bySpecies(List<Pet> pets, String species) {
        if (pets == null || species == null || species.isBlank()) return List.of();
        String requested = species.trim().toLowerCase(Locale.ROOT);
        return pets.stream()
                .filter(Pet::isAvailable)
                .filter(pet -> pet.getSpecies().toLowerCase(Locale.ROOT).equals(requested))
                .collect(Collectors.toUnmodifiableList());
    }

    public static List<Pet> byName(List<Pet> pets, String namePart) {
        if (pets == null || namePart == null || namePart.isBlank()) return List.of();
        String requested = namePart.trim().toLowerCase(Locale.ROOT);
        return pets.stream()
                .filter(Pet::isAvailable)
                .filter(pet -> pet.getName().toLowerCase(Locale.ROOT).contains(requested))
                .collect(Collectors.toUnmodifiableList());
    }
}
