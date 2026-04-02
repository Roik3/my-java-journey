# Condicionales

En este apartado es donde ocurre la magia, donde de verdad empezamos a trabajar con flujos de datos.

El condicional mas usado es el bloque **if**. Este condicional nos permite ejecutar una parte del codigo si sucede algo.
```java
if (condition) {
    System.out.println("Pasa esto");
}
```

En el caso de que queramos que si no pasa una cosa ocurra otra, usaremos la palabra reservada **else**.

```java
if (condition) {
    System.out.println("Pasa esto");
} else {
    System.out.println("No pasa esto");
}
```
Hay un tercer bloque por si en el flujo hay multiples posibilidades: **else if**.
Se pueden poner multiples **else if**.

```java
if (condition) {
    System.out.println("Se cumple la primera condicion");
} else if (otherCondition) {
    System.out.println("Se cumple la segunda condicion");
} else {
    System.out.println("No se cumple ninguna condicion");
}
```

Tambien existe el bloque **switch**, que es util cuando una variable puede tomar varios valores concretos.

```java
switch (variable) {
    case valor1:
        // codigo para valor1
        break;
    case valor2:
        // codigo para valor2
        break;
    default:
        // codigo si no coincide ningun caso
}
```

Ejemplo:

```java
int dia = 3;

switch (dia) {
    case 1:
        System.out.println("Lunes");
        break;
    case 2:
        System.out.println("Martes");
        break;
    case 3:
        System.out.println("Miercoles");
        break;
    case 4:
        System.out.println("Jueves");
        break;
    case 5:
        System.out.println("Viernes");
        break;
    default:
        System.out.println("Fin de semana o valor no valido");
}
```

`break` evita que se ejecuten los siguientes `case`.

