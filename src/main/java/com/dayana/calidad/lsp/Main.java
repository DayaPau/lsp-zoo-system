package com.dayana.calidad.lsp;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Dog dog = new Dog("Max");
        Fish fish = new Fish("Nemo");
        Duck duck = new Duck("Donald");

        // Todos pueden sustituir correctamente a Animal porque todos cumplen makeSound().
        List<Animal> animals = Arrays.asList(dog, fish, duck);

        // Solo se incluyen objetos que cumplen el contrato Walkable.
        List<Walkable> walkableAnimals = Arrays.asList(dog, duck);

        // Solo se incluyen objetos que cumplen el contrato Swimmable.
        List<Swimmable> swimmableAnimals = Arrays.asList(fish, duck);

        ZooService zooService = new ZooService();
        zooService.makeAnimalsSound(animals);
        zooService.makeAnimalsWalk(walkableAnimals);
        zooService.makeAnimalsSwim(swimmableAnimals);

        System.out.println("\nEjecución finalizada correctamente, sin excepciones.");
    }
}
