# Variables y constantes

## Variables

### Definición
Una **variable** es un espacio en memoria que almacena un valor. Ese valor puede cambiar durante la ejecución.

### Declaración e inicialización
```java
int age;              // Solo declaración
age = 25;             // Inicialización

int score = 100;      // Declaración + inicialización
String name = "John"; // Funciona con cualquier tipo
```

### ⚠️ Buenas prácticas - Nombrar variables
* En Java normalmente se usa **lowerCamelCase**
  * Ejemplo: `userName`, `totalScore`, `isActive`
* Puede empezar con `_`, `$`, letra minúscula o mayúscula
* Java es **sensible a mayúsculas y minúsculas** (`variable` y `Variable` son diferentes)
* **No se pueden** usar palabras reservadas (`int`, `class`, `public`, `void`, etc.)

---

## Constantes

### Definición
Una **constante** es como una variable, pero su valor **no puede cambiar** después de inicializarse. Se declara con la palabra clave `final`.

### Declaración e inicialización
```java
final int ID = 123456789;
final double PI = 3.14159;
final String APP_NAME = "MyApp";
```

### ⚠️ Buenas prácticas - Nombrar constantes
* Normalmente se usan letras en **UPPERCASE**
* Si tiene varias palabras, usa `_` para separarlas
  * Ejemplo: `MAX_VALUE`, `DEFAULT_TIMEOUT`, `DATABASE_URL`  