package adoption.model;

/**
 * Anything that can move through the adoption process.
 * Lets the service layer work with adoptable things
 * without depending on a specific class.
 */
public interface Adoptable {

    /** @return the current adoption status */
    AdoptionStatus getAdoptionStatus();

    /** @return true if the item can currently be adopted */
    boolean isAvailable();

    /**
     * Marks the item as having a pending application.
     * @throws IllegalStateException if it is not available
     */
    void markPending();

    /**
     * Marks the item as adopted.
     * @throws IllegalStateException if it is already adopted
     */
    void markAdopted();

    /** Returns a pending item to available (for example, a rejected application). */
    void markAvailable();
}
