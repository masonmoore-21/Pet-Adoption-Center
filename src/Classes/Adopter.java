
package classes;

import Classes.Person;

public class Adopter extends Person {

    private boolean hasChildren;
    private boolean hasOtherPets;

    public Adopter(String firstName, String lastName, int age,
                   String email, String phone,
                   boolean hasChildren, boolean hasOtherPets) {

        super(firstName, lastName, age, email, phone);

        this.hasChildren = hasChildren;
        this.hasOtherPets = hasOtherPets;
    }

    public boolean hasChildren() {
        return hasChildren;
    }

    public boolean hasOtherPets() {
        return hasOtherPets;
    }
}
