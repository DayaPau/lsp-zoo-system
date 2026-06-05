# Aplicación del Principio de Sustitución de Liskov (LSP)

Proyecto de ejemplo para la materia **Calidad de Software**, enfocado en identificar y corregir una violación del principio **Liskov Substitution Principle (LSP)** mediante Java.

## 1. Definición del principio

El LSP establece que:

> Las clases derivadas deben poder sustituir a sus clases base sin alterar el comportamiento correcto del programa.

Esto significa que una clase hija debe cumplir completamente el contrato que recibe de su clase padre o de una interfaz. No debe lanzar excepciones inesperadas, deshabilitar métodos heredados ni producir comportamientos incompatibles.

## 2. Problema identificado en el código original

En la versión inicial, la clase base `Animal` definía los métodos `makeSound()` y `walk()`. La clase `Fish` heredaba de `Animal`, pero un pez no puede caminar. Por esta razón, sobrescribía `walk()` para lanzar una excepción:

```java
@Override
public void walk() {
    throw new UnsupportedOperationException("Fish can't walk.");
}
```

Esto viola el LSP porque un objeto `Fish` no puede utilizarse de forma segura en todos los lugares donde se espera un `Animal`. Al llamar `walk()` sobre un pez, el programa falla durante la ejecución.

## 3. Refactorización aplicada

La solución consiste en reducir el contrato de `Animal` únicamente al comportamiento común para todos los animales y representar las capacidades opcionales mediante interfaces específicas.

| Elemento | Responsabilidad |
|---|---|
| `Animal` (clase abstracta) | Todo animal tiene nombre y emite un sonido mediante `makeSound()` |
| `Walkable` (interfaz) | Define el contrato `walk()` únicamente para animales que caminan |
| `Swimmable` (interfaz) | Define el contrato `swim()` únicamente para animales que nadan |
| `Dog` | Extiende `Animal` e implementa `Walkable` |
| `Fish` | Extiende `Animal` e implementa `Swimmable` |
| `Duck` | Extiende `Animal` e implementa `Walkable` y `Swimmable` |
| `ZooService` | Ejecuta comportamientos usando únicamente las abstracciones correspondientes |

La clave es que **`Fish` nunca promete caminar**. Al no implementar `Walkable`, el compilador impide que un pez sea enviado a una operación que requiere caminar. El problema deja de aparecer como una excepción en tiempo de ejecución y se previene desde la compilación.

## 4. Estructura del proyecto

```text
lsp-zoo-system/
├── docs/
│   ├── ejecucion.png
│   └── salida-ejecucion.txt
├── src/
│   ├── main/java/com/dayana/calidad/lsp/
│   │   ├── Animal.java
│   │   ├── Dog.java
│   │   ├── Duck.java
│   │   ├── Fish.java
│   │   ├── Main.java
│   │   ├── Swimmable.java
│   │   ├── Walkable.java
│   │   └── ZooService.java
│   └── test/java/com/dayana/calidad/lsp/
│       └── LspContractTest.java
├── .gitignore
├── pom.xml
└── README.md
```

## 5. Diagrama conceptual

```mermaid
classDiagram
    Animal <|-- Dog
    Animal <|-- Fish
    Animal <|-- Duck
    Walkable <|.. Dog
    Walkable <|.. Duck
    Swimmable <|.. Fish
    Swimmable <|.. Duck

    class Animal {
        -String name
        +getName() String
        +makeSound()* void
    }
    class Walkable {
        <<interface>>
        +walk() void
    }
    class Swimmable {
        <<interface>>
        +swim() void
    }
```

## 6. Ejecución

Desde la raíz del proyecto, ejecutar:

```bash
mvn clean test
mvn exec:java
```

Otra opción es compilar y ejecutar directamente:

```bash
javac -d target/classes src/main/java/com/dayana/calidad/lsp/*.java
java -cp target/classes com.dayana.calidad.lsp.Main
```

El proyecto está configurado para generar archivos compatibles con **Java 8 o superior**, evitando errores de incompatibilidad de versión del runtime.

## 7. Salida esperada

```text
=== SONIDOS DE LOS ANIMALES ===
Max (perro) ladra: ¡Guau!
Nemo (pez) hace burbujas: blub blub.
Donald (pato) grazna: ¡Cuac!

=== ANIMALES QUE CAMINAN ===
Max (perro) está caminando.
Donald (pato) está caminando.

=== ANIMALES QUE NADAN ===
Nemo (pez) está nadando.
Donald (pato) está nadando.

Ejecución finalizada correctamente, sin excepciones.
```

La captura de ejecución se encuentra en [`docs/ejecucion.png`](docs/ejecucion.png).

## 8. Pruebas implementadas

La clase `LspContractTest` verifica que:

- Todos los animales pueden sustituir a `Animal` y ejecutar `makeSound()` sin errores.
- `Dog` y `Duck` cumplen correctamente el contrato `Walkable`.
- `Fish` y `Duck` cumplen correctamente el contrato `Swimmable`.
- `Fish` no implementa `Walkable`, por lo que no promete una capacidad que no puede cumplir.

## 9. Problemas resueltos

- Se eliminó `UnsupportedOperationException` del comportamiento de los animales.
- Cada subclase cumple completamente los contratos que hereda o implementa.
- El sistema trabaja con abstracciones y no depende de conversiones forzadas.
- Se evita llamar `walk()` sobre un pez desde la compilación.
- El diseño es extensible: nuevos animales implementan únicamente las capacidades que realmente poseen.

## 10. Reflexión y conclusión

El LSP no se trata solamente de usar herencia, sino de respetar contratos. En el diseño original, `Animal` prometía demasiado al indicar que todos los animales podían caminar. Esto obligaba a `Fish` a heredar una operación que no podía cumplir y provocaba una excepción en tiempo de ejecución.

Después de la refactorización, `Animal` contiene únicamente el comportamiento realmente común: emitir un sonido. Las capacidades adicionales, como caminar y nadar, se expresan mediante interfaces independientes. De esta manera, cada clase puede sustituir correctamente a las abstracciones que implementa sin generar errores ni comportamientos inesperados.

La solución cumple el principio LSP porque ningún animal rompe las promesas de su clase base o de sus interfaces.
