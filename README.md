# Pet Adoption Center

A console application, written in Java 17 with Maven, that manages a pet adoption center. Staff can view available pets, search them, register adopters, match pets to an adopter's preferences, and record adoptions.

## Features

- Dogs and cats, each with species information, how long the center has had them, and care instructions
- Adopters with basic details (name, email, phone) and preferences for pet size and energy level
- Search pets by species or name
- Match available pets to an adopter's preferences
- Record an adoption, which removes the pet from the available list
- Input validation and exception handling on everything the user types

## Project structure

```
src/main/java/adoption
├── Main.java                  Interactive console menu
├── model                      Pet, Dog, Cat, Adoptable, Person, Adopter and the enums
├── service                    AdoptionCenter, PetSearch, PetMatcher, InputHelper
├── validator                  InputValidator (email and phone checks)
└── exceptions                 InvalidInputException
src/test/java/adoption         JUnit 5 tests
```

### Design notes

- `Pet` is abstract and implements the `Adoptable` interface. `Dog` and `Cat` extend it and each provide their own species and care details.
- `Adopter` extends `Person`.
- Pet details are validated when an object is created, so an invalid pet or adopter can never exist.
- Pets and adopters are kept in maps in `AdoptionCenter`, so lookups by ID are fast.

## How to run

1. Open the project folder in IntelliJ IDEA and let it load the Maven project.
2. Run `adoption.Main`.

## Tests

Run `mvn test` from the Maven panel or a terminal.

## Team

| Member | Section |
|--------|---------|
| Mason  | Pets: `Pet`, `Dog`, `Cat`, `Adoptable`, `AdoptionStatus` |
| Brian | People: `Person`, `Adopter`, `InputValidator` |
| Eithan  | System: `Main`, `AdoptionCenter`, `PetSearch`, `PetMatcher`, `InputHelper`, tests, Maven setup |
