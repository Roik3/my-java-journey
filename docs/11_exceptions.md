El mecanismo principal para el manejo de excepciones es el **try-catch**.

```java
try {
    // Código que potencialmente puede tener un error
    var result = 10 / 0;
    System.out.println(result);

    var name = null;
    System.out.println(name.toUpperCase()); // -> Error, no se puede llamar a un método sobre null

} catch (ArithmeticException e) {
    System.out.println("Error: " + e);              // -> Error: java.lang.ArithmeticException: / by zero
    System.out.println("Error: " + e.getMessage());  // -> Error: / by zero

} catch (NullPointerException e) {
    System.out.println("Error: " + e);

} catch (Exception e) {
    System.out.println("Error: " + e);

} finally { // Siempre se ejecuta
    System.out.println("Fin del bloque try-catch");
}
```

### Lanzamiento de excepciones (`throw`)

```java
var age = 15;
if (age < 18) {
    throw new IllegalArgumentException("Tienes que ser mayor de edad");
}
```

### Excepciones personalizadas

```java
public class CustomException extends Exception {

    public CustomException(String errorMessage) { // Constructor para poder lanzar la excepción
        super(errorMessage);
    }
}
```

```java
public void checkScore(int score) throws CustomException {
    if (score < 0 || score > 100) {
        throw new CustomException("Mi excepción personalizada");
    } else {
        System.out.println("Puntuación válida: " + score);
    }
}
```

```java
try { // Las excepciones personalizadas también deben manejarse con try-catch
    throwExample.checkScore(45);
} catch (CustomException e) {
    System.out.println("Error revisando la puntuación: " + e.getMessage());
}
```