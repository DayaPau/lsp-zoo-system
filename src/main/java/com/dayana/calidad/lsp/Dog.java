package com.dayana.calidad.lsp;

/**
 * Un perro es un animal y además puede caminar.
 */
public class Dog extends Animal implements Walkable {

    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " (perro) ladra: ¡Guau!");
    }

    @Override
    public void walk() {
        System.out.println(getName() + " (perro) está caminando.");
    }
}
