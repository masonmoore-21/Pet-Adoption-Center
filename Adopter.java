package adoption.model;

// ==========================================
// Eithan Shay's Part - Standalone integration model
// ==========================================

// Adopter stores contact details and the preferences used by PetMatcher.
public class Adopter {
    private final String id;
    private final String name;
    private final String email;
    private final String phone;
    private final PetSize preferredSize;
    private final EnergyLevel preferredEnergy;

    public Adopter(String id, String name, String email, String phone,
                   PetSize preferredSize, EnergyLevel preferredEnergy) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Adopter ID is required.");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is required.");
        if (email == null || !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"))
            throw new IllegalArgumentException("A valid email is required.");
        if (phone == null || !phone.replaceAll("\\D", "").matches("\\d{10,15}"))
            throw new IllegalArgumentException("Phone must contain 10 to 15 digits.");
        if (preferredSize == null || preferredEnergy == null)
            throw new IllegalArgumentException("Preferences are required.");
        this.id = id.trim();
        this.name = name.trim();
        this.email = email.trim();
        this.phone = phone.trim();
        this.preferredSize = preferredSize;
        this.preferredEnergy = preferredEnergy;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public PetSize getPreferredSize() { return preferredSize; }
    public EnergyLevel getPreferredEnergy() { return preferredEnergy; }

    @Override public String toString() {
        return "Adopter | ID: " + id + " | Name: " + name + " | Email: " + email +
                " | Phone: " + phone + " | Preferred size: " + preferredSize +
                " | Preferred energy: " + preferredEnergy;
    }
}
