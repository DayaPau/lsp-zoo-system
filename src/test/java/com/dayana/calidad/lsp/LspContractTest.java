package com.dayana.calidad.lsp;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LspContractTest {

    @Test
    void todosLosAnimalesPuedenSustituirAAnimal() {
        List<Animal> animals = Arrays.asList(
                new Dog("Max"),
                new Fish("Nemo"),
                new Duck("Donald")
        );

        for (Animal animal : animals) {
            assertDoesNotThrow(animal::makeSound);
        }
    }

    @Test
    void perroYPatoCumplenElContratoWalkable() {
        List<Walkable> walkableAnimals = Arrays.asList(
                new Dog("Max"),
                new Duck("Donald")
        );

        for (Walkable animal : walkableAnimals) {
            assertDoesNotThrow(animal::walk);
        }
    }

    @Test
    void pezYPatoCumplenElContratoSwimmable() {
        List<Swimmable> swimmableAnimals = Arrays.asList(
                new Fish("Nemo"),
                new Duck("Donald")
        );

        for (Swimmable animal : swimmableAnimals) {
            assertDoesNotThrow(animal::swim);
        }
    }

    @Test
    void pezNoPrometeCaminar() {
        Fish fish = new Fish("Nemo");

        assertFalse(fish instanceof Walkable);
        assertTrue(fish instanceof Swimmable);
    }
}
