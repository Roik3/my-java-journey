# Tipos primitivos

Java tiene 8 tipos de datos primitivos. Son los tipos básicos integrados en el lenguaje.

## Tipos numéricos

### Tipos enteros
* `byte` → Rango: -128 a 127 (8 bits)
* `short` → Rango: -32,768 a 32,767 (16 bits)
* `int` → Rango: -2,147,483,648 a 2,147,483,647 (32 bits) - El más usado
* `long` → Rango: -9,223,372,036,854,775,808 a 9,223,372,036,854,775,807 (64 bits)

### Tipos de punto flotante
* `float` → Número decimal de precisión simple (32 bits)
* `double` → Número decimal de doble precisión (64 bits, más precisión)

## Tipo de carácter
* `char` → Un solo carácter entre comillas simples `' '`
  * Ejemplo: `char letter = 'A';`

## Tipo booleano
* `boolean` → Solo dos valores posibles: `true` o `false`
  * Ejemplo: `boolean isActive = true;`

## Ejemplo de uso
```java
byte age = 25;
int population = 1000000;
double price = 19.99;
float temperature = 36.5f;
char grade = 'A';
boolean isJavaFun = true;
``` 