package com.dayana.calidad.lsp;

import java.util.List;

/**
 * Servicio que trabaja con abstracciones y respeta sus contratos.
 * No realiza conversiones forzadas ni llama capacidades inexistentes.
 */
public class ZooService {

    public void makeAnimalsSound(List<? extends Animal> animals) {
        System.out.println("=== SONIDOS DE LOS ANIMALES ===");
        for (Animal animal : animals) {
            animal.makeSound();
        }
    }

    public void makeAnimalsWalk(List<? extends Walkable> walkableAnimals) {
        System.out.println("\n=== ANIMALES QUE CAMINAN ===");
        for (Walkable animal : walkableAnimals) {
            animal.walk();
        }
    }

    public void makeAnimalsSwim(List<? extends Swimmable> swimmableAnimals) {
        System.out.println("\n=== ANIMALES QUE NADAN ===");
        for (Swimmable animal : swimmableAnimals) {
            animal.swim();
        }
    }
}
