package com.dayana.calidad.lsp;

/**
 * Un pato es un animal que puede caminar y nadar.
 */
public class Duck extends Animal implements Walkable, Swimmable {

    public Duck(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println(getName() + " (pato) grazna: ¡Cuac!");
    }

    @Override
    public void walk() {
        System.out.println(getName() + " (pato) está caminando.");
    }

    @Override
    public void swim() {
        System.out.println(getName() + " (pato) está nadando.");
    }
}
