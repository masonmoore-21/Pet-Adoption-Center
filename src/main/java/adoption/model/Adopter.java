package adoption.model;

import adoption.exceptions.InvalidInputException;
import adoption.validator.InputValidator;
import java.util.Locale;

public class Adopter extends Person {

    // Added for the merge: the system looks adopters up by ID.
    private String id;

    private boolean hasChildren;
    private boolean hasOtherPets;
    private PetSize preferredSize;
    private EnergyLevel preferredEnergy;

    // Added for the merge: used as the age when it was not recorded.
    private static final int AGE_NOT_RECORDED = -1;


    // Original constructor, with the ID added as the first argument.
    public Adopter(String id, String firstName, String lastName, int age,
                   String email, String phone,
                   boolean hasChildren, boolean hasOtherPets,
                   PetSize preferredSize, EnergyLevel preferredEnergy)
            throws InvalidInputException {

        super(firstName, lastName, age, email, phone);

        if (id == null || id.isBlank()) {
            throw new InvalidInputException("Adopter ID is required.");
        }

        if (!InputValidator.validEmail(email)) {
            throw new InvalidInputException("Invalid email address.");
        }

        if (!InputValidator.validPhone(phone)) {
            throw new InvalidInputException("Invalid phone number.");
        }

        if (preferredSize == null || preferredEnergy == null) {
            throw new InvalidInputException("Preferences are required.");
        }

        // IDs are stored in upper case because AdoptionCenter looks them up in upper case.
        this.id = id.trim().toUpperCase(Locale.ROOT);
        this.hasChildren = hasChildren;
        this.hasOtherPets = hasOtherPets;
        this.preferredSize = preferredSize;
        this.preferredEnergy = preferredEnergy;
    }

    // Added for the merge: the shorter constructor used by Main and AdoptionCenterTest.
    // It takes one full-name string and throws an unchecked exception, because the
    // existing system code calls it without handling InvalidInputException.
    public Adopter(String id, String fullName, String email, String phone,
                   PetSize preferredSize, EnergyLevel preferredEnergy) {

        super(firstNameOf(fullName), lastNameOf(fullName), AGE_NOT_RECORDED, email, phone);

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Adopter ID is required.");
        }

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Name is required.");
        }

        if (!InputValidator.validEmail(email)) {
            throw new IllegalArgumentException("A valid email is required.");
        }

        if (!InputValidator.validPhone(phone)) {
            throw new IllegalArgumentException("Phone must contain 10 to 15 digits.");
        }

        if (preferredSize == null || preferredEnergy == null) {
            throw new IllegalArgumentException("Preferences are required.");
        }

        this.id = id.trim().toUpperCase(Locale.ROOT);
        this.hasChildren = false;
        this.hasOtherPets = false;
        this.preferredSize = preferredSize;
        this.preferredEnergy = preferredEnergy;
    }


    // Added for the merge.
    public String getId() {
        return id;
    }

    // Added for the merge: Main and PetMatcher display the adopter's full name.
    public String getName() {
        return (getFirstName() + " " + getLastName()).trim();
    }


    public boolean hasChildren() {
        return hasChildren;
    }

    public boolean hasOtherPets() {
        return hasOtherPets;
    }


    public PetSize getPreferredSize() {
        return preferredSize;
    }

    public EnergyLevel getPreferredEnergy() {
        return preferredEnergy;
    }

    // Added for the merge: Main prints adopters with this.
    @Override
    public String toString() {
        return "Adopter | ID: " + id + " | Name: " + getName()
                + " | Email: " + getEmail() + " | Phone: " + getPhone()
                + " | Preferred size: " + preferredSize
                + " | Preferred energy: " + preferredEnergy
                + " | Children: " + (hasChildren ? "yes" : "no")
                + " | Other pets: " + (hasOtherPets ? "yes" : "no");
    }

    // Added for the merge: the first word is the first name, the rest is the last name.
    private static String firstNameOf(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            return "";
        }
        return fullName.trim().split("\\s+", 2)[0];
    }

    private static String lastNameOf(String fullName) {
        if (fullName == null || fullName.isBlank()) {
            return "";
        }
        String[] parts = fullName.trim().split("\\s+", 2);
        return parts.length > 1 ? parts[1] : "";
    }
}
