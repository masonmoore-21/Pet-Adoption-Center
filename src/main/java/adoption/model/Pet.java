package adoption.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

/**
 * Abstract parent class for every pet at the center.
 * Holds the information shared by dogs and cats and validates it,
 * so the rest of the system can trust the values it receives.
 */
public abstract class Pet implements Adoptable {
    private static final int MAX_NAME_LENGTH = 50;
    private static final int MAX_TEXT_LENGTH = 500;
    private static final int MAX_AGE_YEARS = 30;
    private static final int UNKNOWN_AGE = -1;

    private final String id;
    private final String name;
    private final LocalDate dateArrived;
    private final String size;
    private final EnergyLevel energyLevel;
    private final String careInstructions;
    private AdoptionStatus status = AdoptionStatus.AVAILABLE;

    // Optional details with safe defaults. They keep the original constructor
    // unchanged and are validated through their setters.
    private String breed = "Unknown";
    private int ageYears = UNKNOWN_AGE;
    private boolean houseTrained = false;

    /**
     * Creates a pet that is available for adoption.
     *
     * @throws IllegalArgumentException if any value is missing or invalid
     */
    protected Pet(String id, String name, LocalDate dateArrived, String size,
                  EnergyLevel energyLevel, String careInstructions) {
        // IDs are stored in upper case because AdoptionCenter looks them up in upper case.
        this.id = requireText(id, "Pet ID", MAX_NAME_LENGTH).toUpperCase(Locale.ROOT);
        this.name = requireText(name, "Pet name", MAX_NAME_LENGTH);
        if (dateArrived == null || dateArrived.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Arrival date must be today or earlier.");
        }
        this.dateArrived = dateArrived;
        this.size = validateSize(size);
        if (energyLevel == null || energyLevel == EnergyLevel.ANY) {
            throw new IllegalArgumentException("A pet needs a specific energy level (LOW, MEDIUM or HIGH).");
        }
        this.energyLevel = energyLevel;
        this.careInstructions = requireText(careInstructions, "Care instructions", MAX_TEXT_LENGTH);
    }

    // ----- Required details -----

    public String getId() { return id; }
    public String getName() { return name; }
    public LocalDate getDateArrived() { return dateArrived; }
    public String getSize() { return size; }
    public EnergyLevel getEnergyLevel() { return energyLevel; }
    public String getCareInstructions() { return careInstructions; }

    /** @return whole days the pet has been at the center */
    public long getDaysAtCenter() {
        return ChronoUnit.DAYS.between(dateArrived, LocalDate.now());
    }

    // ----- Optional details -----

    public String getBreed() { return breed; }

    public void setBreed(String breed) {
        this.breed = requireText(breed, "Breed", MAX_NAME_LENGTH);
    }

    /** @return age in years, or -1 if it has not been recorded */
    public int getAgeYears() { return ageYears; }

    public void setAgeYears(int ageYears) {
        if (ageYears < 0 || ageYears > MAX_AGE_YEARS) {
            throw new IllegalArgumentException("Age must be between 0 and " + MAX_AGE_YEARS + ".");
        }
        this.ageYears = ageYears;
    }

    public boolean isHouseTrained() { return houseTrained; }

    public void setHouseTrained(boolean houseTrained) { this.houseTrained = houseTrained; }

    // ----- Adoptable -----

    @Override public boolean isAvailable() { return status == AdoptionStatus.AVAILABLE; }

    @Override public void markAdopted() { status = AdoptionStatus.ADOPTED; }

    /** @return where this pet is in the adoption process */
    public AdoptionStatus getAdoptionStatus() { return status; }

    /**
     * Marks the pet as having a pending application.
     *
     * @throws IllegalStateException if the pet is not currently available
     */
    public void markPending() {
        if (status != AdoptionStatus.AVAILABLE) {
            throw new IllegalStateException(name + " is not available for a new application.");
        }
        status = AdoptionStatus.PENDING;
    }

    /**
     * Returns a pending pet to available, for example after a rejected application.
     *
     * @throws IllegalStateException if the pet has already been adopted
     */
    public void markAvailable() {
        if (status == AdoptionStatus.ADOPTED) {
            throw new IllegalStateException(name + " has already been adopted.");
        }
        status = AdoptionStatus.AVAILABLE;
    }

    // ----- Species-specific behavior -----

    /** Subclasses supply their species name, which is runtime polymorphism. */
    public abstract String getSpecies();

    /** @return a one-line description of the pet for menus and lists */
    public String getSummary() {
        String summary = getSpecies() + " | ID: " + id + " | Name: " + name +
                " | Size: " + size + " | Energy: " + energyLevel +
                " | Days at center: " + getDaysAtCenter() +
                " | Available: " + isAvailable() + " | Status: " + status + " | Care: " + careInstructions +
                " | Breed: " + breed;
        if (ageYears != UNKNOWN_AGE) {
            summary += " | Age: " + ageYears;
        }
        return summary + " | House trained: " + (houseTrained ? "yes" : "no");
    }

    // ----- Validation helpers -----

    /** Trims the text and rejects blank or overly long values. */
    private static String requireText(String value, String field, int maxLength) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " is required.");
        }
        String trimmed = value.trim();
        if (trimmed.length() > maxLength) {
            throw new IllegalArgumentException(field + " cannot exceed " + maxLength + " characters.");
        }
        return trimmed;
    }

    /** Accepts SMALL, MEDIUM or LARGE in any letter case and stores it in upper case. */
    private static String validateSize(String size) {
        String message = "Pet size must be SMALL, MEDIUM or LARGE.";
        if (size == null || size.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        String normalized = size.trim().toUpperCase(Locale.ROOT);
        PetSize parsed;
        try {
            parsed = PetSize.valueOf(normalized);
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException(message);
        }
        if (parsed == PetSize.ANY) {
            throw new IllegalArgumentException(message);
        }
        return normalized;
    }
}
