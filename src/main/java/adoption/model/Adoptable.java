package adoption.model;

// ==========================================
// System integration contract
// ==========================================

// This interface defines the actions that every adoptable animal must support.
public interface Adoptable {
    boolean isAvailable();
    void markAdopted();
}
