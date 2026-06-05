package com.dayana.calidad.lsp;

/**
 * Un pez es un animal y puede nadar. No implementa Walkable porque no camina.
 */
public class Fish extends Animal implements Swimmable {

    public Fish(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " (pez) hace burbujas: blub blub.");
    }

    @Override
    public void swim() {
        System.out.println(getName() + " (pez) está nadando.");
    }
}
