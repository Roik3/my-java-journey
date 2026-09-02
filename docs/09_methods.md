Bloques que realizan una tarea específica.

Se pueden utilizar desde otra parte del programa.

### Funciones sin valor de retorno

```java
public void nombreFuncion() {
    // Bloque función
}
```

### Funciones con parámetros / Sobrecarga

```java
public void nombreFuncion(Parametro parametro, Parametro otroParametro) {
    // Bloque función
}
```

La **sobrecarga** consiste en usar el mismo nombre de método pero con parámetros diferentes (distinto número o tipo), dando un comportamiento distinto según cómo se llame.

> [!warning] La sobrecarga no funciona por tipo de retorno Dos métodos con el mismo nombre y los mismos parámetros, pero distinto tipo de retorno, **no** son una sobrecarga válida — Java no los distingue y da error de compilación.

### Funciones con retorno

```java
public int nombreFuncion(Parametro parametro, Parametro otroParametro) {
    // Bloque función
    return numero;
}
```

> [!warning] Un método solo puede declarar un tipo de retorno No se puede escribir `public int void nombreFuncion(...)` — hay que elegir **uno solo**: el tipo que devuelve (`int`, `String`...) o `void` si no devuelve nada.