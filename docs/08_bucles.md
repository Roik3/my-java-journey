Permiten ejecutar un bloque de código varias veces.

```java
String[] names = { "Raul", "Pozo", "Sebastian" };
```

```java
HashSet<Integer> numbers = new HashSet<>();
numbers.add(1);
numbers.add(2);
numbers.add(3);
numbers.add(4);
numbers.add(5);
```

```java
HashMap<String, String> emails = new HashMap<>();
emails.put("Raul", "raul_kia@gmail.com");
emails.put("Pozo", "kia@gmail.com");
emails.put("Raul", "raul@gmail.com"); // sobrescribe el valor anterior de "Raul"
```

### For

```java
for (int index = 0; index < condicion; index++) {
    // Bloque
}
```

```java
for (int index = 5; index > condicion; index -= 2) {
    // Bloque
}
```

> [!warning] Sintaxis del `for` Las tres partes del `for` van separadas por **punto y coma** (`;`), no por comas: `for (inicio; condición; incremento)`.

### forEach

```java
for (String name : names) {
    System.out.println(name);
}
```

```java
for (Integer number : numbers) {
    System.out.println(number);
}
```

```java
for (Map.Entry<String, String> email : emails.entrySet()) {
    System.out.println(email.getKey());
    System.out.println(email.getValue());
}
```

### While

Se repite mientras la condición sea cierta.

```java
while (condicion) {
    // Bloque
}
```

### Do while

Se ejecuta al menos una vez, y luego se repite mientras la condición sea cierta.

```java
do {
    // Bloque
} while (condicion);
```

### Control de bucles

- **break**
    
    Permite salir del bucle. No es una práctica recomendada abusar de ella.
    
    ```java
    for (int i = 0; i < 5; i++) {
        if (i == 3) {
            break;
        }
        System.out.println(i); // -> 0, 1, 2
    }
    ```
    
- **continue**
    
    Salta a la siguiente iteración, sin ejecutar el resto del bloque en esa vuelta.
    
    ```java
    for (int i = 0; i < 5; i++) {
        if (i == 3) {
            continue;
        }
        System.out.println(i); // -> 0, 1, 2, 4
    }
    ```