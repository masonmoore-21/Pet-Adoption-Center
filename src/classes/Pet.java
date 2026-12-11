package adoption.model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Base class for every pet at the adoption center.
 * Holds the data shared by all species and validates it,
 * so subclasses and other classes can trust the values.
 */
public abstract class Pet implements Adoptable {

    private static final int MAX_NAME_LENGTH = 50;
    private static final int MAX_AGE_YEARS = 30;
    private static final int MAX_TEXT_LENGTH = 500;

    private final int petID;
    private String name;
    private int age;
    private String breed;
    private Gender gender;
    private Size size;
    private String furColor;
    private boolean houseTrained;
    private final LocalDate dateArrived;
    private String careInfo;
    private AdoptionStatus adoptionStatus;

    /**
     * Creates a pet. New pets start as {@link AdoptionStatus#AVAILABLE}.
     *
     * @throws IllegalArgumentException if any value is invalid
     */
    protected Pet(int petID, String name, int age, String breed, Gender gender,
                  Size size, String furColor, boolean houseTrained,
                  LocalDate dateArrived, String careInfo) {
        if (petID <= 0) {
            throw new IllegalArgumentException("Pet ID must be positive.");
        }
        if (dateArrived == null) {
            throw new IllegalArgumentException("Date arrived is required.");
        }
        if (dateArrived.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Date arrived cannot be in the future.");
        }
        this.petID = petID;
        this.dateArrived = dateArrived;
        setName(name);
        setAge(age);
        setBreed(breed);
        setGender(gender);
        setSize(size);
        setFurColor(furColor);
        this.houseTrained = houseTrained;
        setCareInfo(careInfo);
        this.adoptionStatus = AdoptionStatus.AVAILABLE;
    }

    // ----- Subclass-specific behavior -----

    /** @return the species name, such as "Dog" or "Cat" */
    public abstract String getSpecies();

    /** @return care instructions specific to the species */
    public abstract String getCareInstructions();

    // ----- Getters -----

    public int getPetID() { return petID; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getBreed() { return breed; }
    public Gender getGender() { return gender; }
    public Size getSize() { return size; }
    public String getFurColor() { return furColor; }
    public boolean isHouseTrained() { return houseTrained; }
    public LocalDate getDateArrived() { return dateArrived; }
    public String getCareInfo() { return careInfo; }

    /** @return whole days the pet has been at the center */
    public long getDaysAtCenter() {
        return ChronoUnit.DAYS.between(dateArrived, LocalDate.now());
    }

    // ----- Setters (validated) -----

    public void setName(String name) {
        this.name = requireText(name, "Name", MAX_NAME_LENGTH);
    }

    public void setAge(int age) {
        if (age < 0 || age > MAX_AGE_YEARS) {
            throw new IllegalArgumentException(
                    "Age must be between 0 and " + MAX_AGE_YEARS + ".");
        }
        this.age = age;
    }

    public void setBreed(String breed) {
        this.breed = requireText(breed, "Breed", MAX_NAME_LENGTH);
    }

    public void setGender(Gender gender) {
        if (gender == null) {
            throw new IllegalArgumentException("Gender is required.");
        }
        this.gender = gender;
    }

    public void setSize(Size size) {
        if (size == null) {
            throw new IllegalArgumentException("Size is required.");
        }
        this.size = size;
    }

    public void setFurColor(String furColor) {
        this.furColor = requireText(furColor, "Fur color", MAX_NAME_LENGTH);
    }

    public void setHouseTrained(boolean houseTrained) {
        this.houseTrained = houseTrained;
    }

    /** Care info is optional; null becomes an empty string. */
    public void setCareInfo(String careInfo) {
        if (careInfo == null) {
            this.careInfo = "";
            return;
        }
        String trimmed = careInfo.trim();
        if (trimmed.length() > MAX_TEXT_LENGTH) {
            throw new IllegalArgumentException(
                    "Care info cannot exceed " + MAX_TEXT_LENGTH + " characters.");
        }
        this.careInfo = trimmed;
    }

    // ----- Adoptable -----

    @Override
    public AdoptionStatus getAdoptionStatus() {
        return adoptionStatus;
    }

    @Override
    public boolean isAvailable() {
        return adoptionStatus == AdoptionStatus.AVAILABLE;
    }

    @Override
    public void markPending() {
        if (!isAvailable()) {
            throw new IllegalStateException(name + " is not available.");
        }
        adoptionStatus = AdoptionStatus.PENDING;
    }

    @Override
    public void markAdopted() {
        if (adoptionStatus == AdoptionStatus.ADOPTED) {
            throw new IllegalStateException(name + " is already adopted.");
        }
        adoptionStatus = AdoptionStatus.ADOPTED;
    }

    @Override
    public void markAvailable() {
        if (adoptionStatus == AdoptionStatus.ADOPTED) {
            throw new IllegalStateException(name + " is already adopted.");
        }
        adoptionStatus = AdoptionStatus.AVAILABLE;
    }

    // ----- Display -----

    /** @return a multi-line summary of this pet for display */
    public String getInfo() {
        return getSpecies() + ": " + name + " (ID " + petID + ")\n"
                + "Breed: " + breed + ", Age: " + age + ", Gender: " + gender + "\n"
                + "Size: " + size + ", Fur: " + furColor
                + ", House trained: " + (houseTrained ? "yes" : "no") + "\n"
                + "At center: " + getDaysAtCenter() + " days\n"
                + "Status: " + adoptionStatus + "\n"
                + "Care: " + getCareInstructions();
    }

    @Override
    public String toString() {
        return getSpecies() + " #" + petID + " " + name + " [" + adoptionStatus + "]";
    }

    /** Trims text and rejects blank or overly long values. */
    protected static String requireText(String value, String field, int maxLength) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " cannot be blank.");
        }
        String trimmed = value.trim();
        if (trimmed.length() > maxLength) {
            throw new IllegalArgumentException(
                    field + " cannot exceed " + maxLength + " characters.");
        }
        return trimmed;
    }
}
