## Arrays

- Estructura de datos que almacena variables del mismo tipo.
- Estructura estática (tamaño fijo).
- Se puede acceder desde un índice del array.

Sintaxis:

```java
int[] intArray = new int[size];
```

```java
String[] names = { "Raul", "Pozo", "Sebastian" };
```

Acceso:

```java
System.out.println(names[0]); // -> Raul
```

Modificación:

```java
names[0] = "Rocio";
```

---

## Listas

- Muy parecido a los Arrays.
- Estructura dinámica (crece/decrece).
- Estructura ordenada (mantiene el orden de inserción).

Sintaxis:

```java
ArrayList<String> names = new ArrayList<>();
ArrayList<Integer> ages = new ArrayList<>();
var numbers = new ArrayList<Integer>();
```

### Tamaño

```java
names.size(); // -> actualmente 0
```

### Añadir elemento

```java
names.add("Raul");
names.add("Pozo");
names.add("Sebastian");

System.out.println(names.size()); // -> 3
```

### Acceder a los elementos

```java
System.out.println(names.getFirst()); // -> Raul
System.out.println(names.get(1));     // -> Pozo
System.out.println(names.getLast());  // -> Sebastian
```

> [!warning] `getFirst()` / `getLast()` Estos métodos son de **Java 21+** (interfaz `SequencedCollection`). Si el curso usa una versión anterior de Java, no existirán — usa `names.get(0)` y `names.get(names.size() - 1)` en su lugar.

### Modificar los elementos

```java
names.set(2, "raul_kia@gmail.com");
System.out.println(names.getLast()); // -> raul_kia@gmail.com
```

### Eliminación

```java
names.remove(2);
System.out.println(names.get(2)); // -> Error: IndexOutOfBoundsException
```

### Buscar elemento

```java
System.out.println(names.contains("Raul"));              // -> true
System.out.println(names.contains("raul_kia@gmail.com")); // -> false
```

### Limpiar ArrayList

```java
names.clear();
System.out.println(names.size()); // -> 0
```

_Repasar métodos de ArrayList. Hay muchos._

---

## Sets

- Tipo de estructura especial que solo almacena datos únicos.
- No permite duplicados.
- Estructura desordenada (no garantiza el orden de inserción ni de recorrido).
- Es rapidísimo (búsquedas en tiempo casi constante).

Sintaxis:

```java
HashSet<String> names = new HashSet<>();
var numbers = new HashSet<Integer>();
```

### Tamaño

```java
names.size(); // -> actualmente 0
```

### Añadir elemento

```java
names.add("Raul");
names.add("Pozo");
names.add("Sebastian");
names.add("raul_kia@gmail.com");

System.out.println(names.size()); // -> 4
```

> [!warning] Orden en HashSet `HashSet` **no garantiza ningún orden**. El orden que veas al imprimirlo puede variar entre ejecuciones y no debe darse por fijo (a diferencia de `ArrayList`).

### Eliminar elementos

```java
names.remove("raul_kia@gmail.com");
```

### Buscar elemento

```java
System.out.println(names.contains("Raul"));    // -> true
System.out.println(names.contains("Alvarez"));  // -> false
```

Al ser un Set, los duplicados se ignoran:

```java
names.add("Raul");
names.add("Raul");
names.add("Raul");
// "Raul" sigue apareciendo una sola vez en el set
```

### Operaciones de conjuntos

```java
numbers.add(1);
numbers.add(2);
numbers.add(3);

names.addAll(numbers); // -> Error: numbers es HashSet<Integer>, names es HashSet<String> (tipos incompatibles)
```

```java
var countries = new HashSet<String>();
countries.add("España");
countries.add("México");
countries.add("Argentina");

names.addAll(countries); // une ambos sets en "names"
```

```java
names.removeAll(countries); // elimina de "names" los elementos que también están en "countries"
```

```java
names.retainAll(countries); // deja en "names" solo los elementos que también están en "countries"
```

> [!info] `remove()` vs `removeAll()` `remove(elemento)` quita **un único elemento**. Para quitar todos los elementos de otra colección de golpe, se usa `removeAll(coleccion)`.

---

## Maps

- Almacena un conjunto de pares **clave-valor**.
- Se almacena de forma desordenada (con `HashMap`).
- No admite claves repetidas (si añades una clave existente, sobrescribe el valor).

Sintaxis:

```java
HashMap<String, String> names = new HashMap<>();
var numbers = new HashMap<Integer, String>();
```

### Tamaño

```java
System.out.println(names.size());
```

### Añadir elemento

```java
names.put("Raul", "raul_kia@gmail.com");
names.put("Pozo", "kio@gmail.com");
names.put("Sebastian", "raul_p@gmail.com");

System.out.println(names.size()); // -> 3
System.out.println(names); // -> {Raul=raul_kia@gmail.com, Pozo=kio@gmail.com, Sebastian=raul_p@gmail.com}
```

### Acceder a los elementos

```java
System.out.println(names.get("Raul")); // -> raul_kia@gmail.com
System.out.println(names.get("Dev"));  // -> null
```

### Verificar elemento (por clave o valor)

```java
System.out.println(names.containsKey("Raul"));               // -> true
System.out.println(names.containsKey("Dev"));                // -> false
System.out.println(names.containsValue("raul_kia@gmail.com")); // -> true
```

### Eliminar elemento

```java
names.remove("Sebastian");
```

### Limpiar

```java
names.clear();
```

### Modificar elementos

```java
names.put("Brais", "brais@gmail.com");
System.out.println(names); // -> {Brais=brais@gmail.com}

names.put("Brais", "braismouredev@gmail.com"); // put con clave existente sobrescribe el valor
System.out.println(names); // -> {Brais=braismouredev@gmail.com}
```

```java
names.replace("Raul", "brais@gmail.com"); // reemplaza el valor solo si la clave ya existe
```

```java
names.putIfAbsent("Pozo", "kio@gmail.com"); // lo añade solo si la clave no existe todavía
```

```java
System.out.println(names.isEmpty()); // -> false
System.out.println(names.values());  // -> devuelve TODOS los valores del map (una colección), no solo uno
```

