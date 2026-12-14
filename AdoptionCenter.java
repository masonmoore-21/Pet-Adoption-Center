package adoption.service;

// ==========================================
// Eithan Shay's Part
// Member 3 - Adoption Center System
// ==========================================

import adoption.exceptions.InvalidInputException;
import adoption.model.Adopter;
import adoption.model.Pet;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

// This class is the central service that stores and manages the center's records.
public class AdoptionCenter {
    // Maps provide fast lookup by ID and prevent duplicate IDs.
    private final Map<String, Pet> pets = new LinkedHashMap<>();
    private final Map<String, Adopter> adopters = new LinkedHashMap<>();

    public void addPet(Pet pet) {
        if (pet == null) throw new IllegalArgumentException("Pet cannot be null.");
        if (pets.containsKey(pet.getId())) throw new IllegalArgumentException("A pet with that ID already exists.");
        pets.put(pet.getId(), pet);
    }

    public void registerAdopter(Adopter adopter) {
        if (adopter == null) throw new IllegalArgumentException("Adopter cannot be null.");
        if (adopters.containsKey(adopter.getId()))
            throw new IllegalArgumentException("An adopter with that ID already exists.");
        adopters.put(adopter.getId(), adopter);
    }

    public boolean removePet(String petId) {
        return pets.remove(normalizeId(petId)) != null;
    }

    public Optional<Pet> findPet(String petId) {
        return Optional.ofNullable(pets.get(normalizeId(petId)));
    }

    public Optional<Adopter> findAdopter(String adopterId) {
        return Optional.ofNullable(adopters.get(normalizeId(adopterId)));
    }

    public List<Pet> getAvailablePets() {
        // Return a new list so callers cannot directly modify the internal collection.
        List<Pet> result = new ArrayList<>();
        for (Pet pet : pets.values()) if (pet.isAvailable()) result.add(pet);
        return Collections.unmodifiableList(result);
    }

    public List<Adopter> getAdopters() {
        return Collections.unmodifiableList(new ArrayList<>(adopters.values()));
    }

    public void recordAdoption(String petId, String adopterId) throws InvalidInputException {
        Pet pet = findPet(petId).orElseThrow(() -> new InvalidInputException("Pet ID was not found."));
        findAdopter(adopterId).orElseThrow(() -> new InvalidInputException("Adopter ID was not found."));
        if (!pet.isAvailable()) throw new InvalidInputException("This pet has already been adopted.");

        // Marking the pet unavailable prevents it from being adopted a second time.
        pet.markAdopted();
    }

    private String normalizeId(String id) {
        return id == null ? "" : id.trim().toUpperCase();
    }
}
