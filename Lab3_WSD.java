package com.mycompany.lab3_wsd;

import java.util.InputMismatchException;
import java.util.Scanner;

class Animal {
    private String type;        // тип
    private String animalClass; // клас
    private String family;      // сімейство
    private String genus;       // рід
    private String species;     // вид
    private String subspecies;  // підвид
    private int age;            // вік
    private String color;       // окрас

    // Конструктор
    public Animal(String type, String animalClass, String family, String genus, 
                  String species, String subspecies, int age, String color) {
        this.type = type;
        this.animalClass = animalClass;
        this.family = family;
        this.genus = genus;
        this.species = species;
        this.subspecies = subspecies;
        this.age = age;
        this.color = color;
    }

    public int getAge() { return age; }
    public String getFamily() { return family; }
    public String getSpecies() { return species; }
    public String getColor() { return color; }

    @Override
    public String toString() {
        return String.format("Type: %s | Class: %s | Family: %s | Genus: %s | Species: %s | Subspecies: %s | Age: %d | Color: %s",
                type, animalClass, family, genus, species, subspecies, age, color);
    }
}

public class Lab3_WSD {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Animal[] animals = {
            new Animal("Chordata", "Mammalia", "Felidae", "Panthera", "Lion", "African Lion", 5, "Yellow"),
            new Animal("Chordata", "Mammalia", "Canidae", "Canis", "Wolf", "Gray Wolf", 3, "Gray"),
            new Animal("Chordata", "Mammalia", "Felidae", "Felis", "Cat", "Domestic Cat", 7, "White"),
            new Animal("Chordata", "Aves", "Columbidae", "Columba", "Pigeon", "Rock Dove", 2, "Gray"),
            new Animal("Chordata", "Reptilia", "Viperidae", "Vipera", "Snake", "Common European Adder", 4, "Black"),
            new Animal("Chordata", "Mammalia", "Felidae", "Panthera", "Tiger", "Bengal Tiger", 6, "Orange")
        };

        try {
            System.out.print("\n1. Enter age to find older animals: ");
            int inputAge = scanner.nextInt(); 
            scanner.nextLine();
            printAnimalsOlderThan(animals, inputAge);

            System.out.print("\n2. Enter family name (e.g., Felidae, Canidae): ");
            String inputFamily = scanner.nextLine();
            printAnimalsByFamily(animals, inputFamily);

            System.out.print("\n3. Enter species (e.g., Cat, Lion): ");
            String inputSpecies = scanner.nextLine();
            System.out.print("   Enter color (e.g., White, Yellow): ");
            String inputColor = scanner.nextLine();
            printAnimalsBySpeciesAndColor(animals, inputSpecies, inputColor);

        } catch (InputMismatchException e) {
            System.out.println("\n[ERROR] Invalid input! You must enter a valid integer number for age.");
        } finally {
            scanner.close();
            System.out.println("\n--- PROGRAM FINISHED ---");
        }
    }

    public static void printAnimalsOlderThan(Animal[] animals, int age) {
        System.out.println(">>> Animals older than " + age + " years:");
        boolean found = false;
        for (Animal animal : animals) {
            if (animal.getAge() > age) {
                System.out.println(animal.toString());
                found = true;
            }
        }
        if (!found) System.out.println("No animals found matching this criteria.");
    }
    public static void printAnimalsByFamily(Animal[] animals, String family) {
        System.out.println(">>> Animals of family '" + family + "':");
        boolean found = false;
        for (Animal animal : animals) {
            if (animal.getFamily().equalsIgnoreCase(family)) {
                System.out.println(animal.toString());
                found = true;
            }
        }
        if (!found) System.out.println("No animals found matching this criteria.");
    }

    public static void printAnimalsBySpeciesAndColor(Animal[] animals, String species, String color) {
        System.out.println(">>> Animals of species '" + species + "' and color '" + color + "':");
        boolean found = false;
        for (Animal animal : animals) {
            if (animal.getSpecies().equalsIgnoreCase(species) && animal.getColor().equalsIgnoreCase(color)) {
                System.out.println(animal.toString());
                found = true;
            }
        }
        if (!found) System.out.println("No animals found matching this criteria.");
    }
}