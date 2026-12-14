package adoption.model;

// ==========================================
// Eithan Shay's Part - System integration contract
// ==========================================

// This interface defines the actions that every adoptable animal must support.
public interface Adoptable {
    boolean isAvailable();
    void markAdopted();
}
