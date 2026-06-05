package com.dayana.calidad.lsp;

/**
 * Clase base que contiene únicamente el comportamiento común a todos los animales.
 * Todos los animales tienen un nombre y pueden emitir un sonido.
 */
public abstract class Animal {

    private final String name;

    protected Animal(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del animal es obligatorio.");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract void makeSound();
}
