# Pet Adoption Management System — Eithan Shay's Part

This project contains a working Java 17 implementation of the **System** portion:
- `AdoptionCenter`: stores and manages pets and adopters.
- `PetSearch`: filters available pets.
- `PetMatcher`: compares pet traits with adopter preferences.
- `InputHelper`: validates and sanitizes console input.
- `Main`: interactive menu.
- JUnit tests for core system behavior.

## Open in IntelliJ IDEA
1. Extract this ZIP.
2. In IntelliJ, choose **File → Open** and select the extracted `EithanShay_System` folder.
3. Allow IntelliJ to load the Maven project.
4. Run `adoption.Main`.

## Important group-integration note
To make this section compile independently, this starter includes simple `Pet`, `Dog`, `Cat`, `Adopter`, and enum model classes under `adoption.model`. Your teammates may already be creating those classes. Before merging, compare their field names and method signatures and combine the model classes rather than keeping duplicate versions. The system classes are designed to use the public methods shown in those model classes.

## Tests
Run `mvn test` in IntelliJ's Maven panel or terminal.
