## Clases y Objetos

Las Clases son una plantilla para crear objetos.

```java
public class Person {
    // Debe declararse en un fichero .java
}
```

Los **atributos** son las características de los objetos que se crearán con la Clase.

Las Clases también pueden contener **métodos**.

```java
public class Person {
    // Atributos
    String name;
    int age;

    // Métodos
    public void saludar() {
        System.out.println("Hola, me llamo " + name + ", tengo " + age + " años");
    }
}
```

> [!warning] Un método que usa atributos no puede ser `static` Un método `static` pertenece a la clase, no a una instancia concreta, así que no puede acceder directamente a atributos como `name` o `age` (que pertenecen a cada objeto). Por eso `saludar()` va sin `static`.

Un **objeto** es una instancia de una Clase.

```java
public class Classes {
    public static void main(String[] args) {
        Person person = new Person();
        person.name = "Raul";
        person.age = 30;
        person.saludar();
    }
}
```

El método **constructor** nos permite instanciar una Clase con unos atributos definidos mediante parámetros.

```java
public class Person {
    // Atributos
    String name;
    int age;

    // Método Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Métodos
    public void saludar() {
        System.out.println("Hola, me llamo " + name + ", tengo " + age + " años");
    }
}
```

> [!warning] El constructor no lleva tipo de retorno ni `static` Un constructor **nunca** se declara con `void`, `int` u otro tipo de retorno, ni puede ser `static`. Su nombre debe coincidir exactamente con el de la clase: `public Person(...)`, no `public static void Person(...)`.

---

## Encapsulamiento

Modificadores de acceso:

- **public** — Se puede acceder desde cualquier parte del programa.
- **private** — Solo desde dentro de la misma clase.
- **protected** — Desde la misma clase, sus subclases, o el mismo package.
- **default** (sin modificador) — Solo desde el mismo package.

**Getters y Setters.**

Cuando un atributo es `private` o `protected`, podemos modificarlo con _Setters_ y acceder a él con _Getters_.

```java
public String getId() {
    return id;
}
```

```java
public void setName(String name) {
    this.name = name;
}
```

---

## Herencia

Permite heredar métodos y atributos de otra clase.

```java
public class Animal {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public void eat() {
        System.out.println("El animal con nombre " + name + " está comiendo");
    }
}
```

`super` se usa para llamar a la superclase (por ejemplo, a su constructor: `super(name)`).

---

## Polimorfismo

Permite que una clase se comporte de diferentes maneras según el contexto.

- **Polimorfismo por herencia (sobreescritura)**
    
    ```java
    public class Animal {
        public void sound() {
            System.out.println("Algún sonido");
        }
    }
    ```
    
    Ahora `sound()` se comportará diferente en función de la subclase:
    
    ```java
    public class Dog extends Animal {
        @Override
        public void sound() {
            System.out.println("Woof");
        }
    }
    ```
    
    ```java
    Animal animal = new Animal();
    animal.sound(); // -> Algún sonido
    
    Dog dog = new Dog();
    dog.sound(); // -> Woof
    ```
    
- **Polimorfismo por sobrecarga** (sobrecarga de métodos — ver 007-Funciones o Métodos)
    

---

## Abstracción

Oculta al usuario los detalles internos y le proporciona solo la funcionalidad.

```java
public abstract class Animal {

    public abstract void sound();
    // Define que existe el método, pero es la clase hija
    // la que debe implementarlo obligatoriamente.

    public void sleep() {
        System.out.println("El animal está durmiendo");
    }
}
```

```java
public class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Woof");
    }

    @Override
    public void sleep() {
        System.out.println("El perro está durmiendo");
    }
}
```

```java
public class Cat extends Animal {
    @Override
    public void sound() {
        System.out.println("Miau");
    }
}
```

```java
public interface Flying {
    void fly();
}
```

```java
public class Bird extends Animal implements Flying {
    @Override
    public void sound() {
        System.out.println("Pio-pio");
    }

    @Override
    public void fly() {
        System.out.println("El pájaro está volando");
    }
}
```

```java
public class Bat extends Animal implements Flying {
    @Override
    public void sound() {
        System.out.println("Soy Batman!");
    }

    @Override
    public void fly() {
        System.out.println("El murciélago vuela");
    }
}
```

```java
public class App {
    public static void main(String[] args) {
        // var animal = new Animal(); -> NO PERMITIRÍA INSTANCIAR (es abstracta)
        var dog = new Dog(); // -> SÍ PERMITIRÍA INSTANCIAR
    }
}
```

> [!warning] Clases anidadas por error de indentación En el apunte original, `Cat`, `Bird` y `Bat` quedaban dentro de las llaves de `Dog` por la sangría. Revisa que en tu código real `Animal`, `Dog`, `Cat`, `Bird`, `Bat`, `Flying` y `App` estén **todas al mismo nivel** (una clase/interfaz por bloque `{ }`, ninguna anidada dentro de otra sin querer).

---

## Composición

A diferencia de la Herencia, que se podría definir como **"es un..."**, la Composición se podría definir como **"tiene un..."**.

```java
public class Engine {
    public void on() {
        System.out.println("Motor encendido");
    }
}
```

```java
public class Car {
    private final Engine engine = new Engine();

    public void on() {
        engine.on();
    }
}
```

```java
public class App {
    public static void main(String[] args) {
        Car car = new Car();
        // car.engine.on(); -> Daría error (engine es private)
        car.on(); // -> Esto sí funcionaría
    }
}
```