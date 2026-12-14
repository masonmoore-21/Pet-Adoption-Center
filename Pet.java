package adoption.model;

// ==========================================
// Eithan Shay's Part - Standalone integration model
// ==========================================

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

// The abstract parent class holds information shared by dogs and cats.
public abstract class Pet implements Adoptable {
    private final String id;
    private final String name;
    private final LocalDate dateArrived;
    private final String size;
    private final EnergyLevel energyLevel;
    private final String careInstructions;
    private boolean available = true;

    protected Pet(String id, String name, LocalDate dateArrived, String size,
                  EnergyLevel energyLevel, String careInstructions) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Pet ID is required.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Pet name is required.");
        if (dateArrived == null || dateArrived.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("Arrival date must be today or earlier.");
        if (size == null || size.isBlank()) throw new IllegalArgumentException("Pet size is required.");
        if (energyLevel == null) throw new IllegalArgumentException("Energy level is required.");
        if (careInstructions == null || careInstructions.isBlank())
            throw new IllegalArgumentException("Care instructions are required.");

        this.id = id.trim();
        this.name = name.trim();
        this.dateArrived = dateArrived;
        this.size = size.trim().toUpperCase();
        this.energyLevel = energyLevel;
        this.careInstructions = careInstructions.trim();
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public LocalDate getDateArrived() { return dateArrived; }
    public String getSize() { return size; }
    public EnergyLevel getEnergyLevel() { return energyLevel; }
    public String getCareInstructions() { return careInstructions; }
    public long getDaysAtCenter() { return ChronoUnit.DAYS.between(dateArrived, LocalDate.now()); }
    @Override public boolean isAvailable() { return available; }
    @Override public void markAdopted() { available = false; }

    // Subclasses provide their species name, demonstrating runtime polymorphism.
    public abstract String getSpecies();

    public String getSummary() {
        return getSpecies() + " | ID: " + id + " | Name: " + name +
                " | Size: " + size + " | Energy: " + energyLevel +
                " | Days at center: " + getDaysAtCenter() +
                " | Available: " + available + " | Care: " + careInstructions;
    }
}
