# Fundamentos de Java - Introducción

## Método main

Todo programa en Java empieza ejecutándose en el método `main`.
**Ejemplos:**
```java
public static void main(String[] args) { 
        System.out.println("Hola Mundo!");
        
    }
```

## Comentarios

Podemos comentar código usando `//` para comentarios de una sola línea o `/* */` para comentarios en bloque.

**Ejemplos:**
```java
// Esto es un comentario de una sola línea
int x = 5; // comentario en línea

/* Esto es un
   comentario de varias líneas */
```

## Imprimir en terminal

Usa `System.out.print()` para mostrar salida sin salto de línea, o `System.out.println()` para salida con salto de línea.

**Ejemplos:**
```java
System.out.print("Hola"); // imprime sin salto de línea
System.out.println("Mundo"); // imprime con salto de línea
System.out.println("Hola Mundo"); // lo más común
```

## Punto y coma (;)

En Java, **cada sentencia debe terminar con punto y coma** (`;`).

**Sentencias que requieren `;`:**
```java
int x = 10;
String name = "John";
System.out.println("Hola");
return x;
```

**Excepciones (NO necesitan punto y coma):**
- Declaraciones de clase: `public class MyClass {`
- Declaraciones de método: `public void myMethod() {`
- Estructuras de control: `if (condition) {`, `for (int i = 0; i < 10; i++) {`
- Llaves de cierre: `}`

**Ejemplo:**
```java
public class Ejemplo {           // Sin punto y coma
    public static void main(String[] args) {  // Sin punto y coma
        int number = 5;           // Punto y coma obligatorio
        if (number > 0) {         // Sin punto y coma
            System.out.println("Positivo");  // Punto y coma obligatorio
        }                         // Sin punto y coma
    }
}
```

