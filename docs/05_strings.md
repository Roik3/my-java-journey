# String
## Definición
Podemos definir 'String' como una ***concatenación*** de carácteres.
String es una clase. Por lo tanto se puede instanciar.

## Ejemplo
```java
System.out.println('c' + 'a' + 's' + 'a');

String var = "casa";
System.out.println(var);
```

## Métodos básicos
+ Concatenación
```java
String name = "Jonh";
String lastName = "Doe";
System.out.println(name + " " + lastName); // Se pone un espacio entre comillas para añadir el espacio entre Strings
```
+ length
```java
System.out.println(name.length()); // Devuelve la longitud del String
```
+ chartAt()
```java
System.out.println(name.charAt(1)); // Devuelve el caracter en la posicion 1
```

+ substring()
```java
String text = "Programacion";

System.out.println(text.substring(0, 4)); // "Prog" (desde indice 0 hasta 4 sin incluir 4)
System.out.println(text.substring(4));    // "ramacion" (desde indice 4 hasta el final)
```

+ toUpperCase() / toLowerCase()
```java
String city = "Barcelona";

System.out.println(city.toUpperCase()); // "BARCELONA"
System.out.println(city.toLowerCase()); // "barcelona"
```

+ contains()
```java
String phrase = "Aprender Java paso a paso";

System.out.println(phrase.contains("Java")); // true
System.out.println(phrase.contains("Python")); // false
```

+ equals() / equalsIgnoreCase()
```java
String a = "hola";
String b = "Hola";

System.out.println(a.equals(b)); // false (compara exacto, mayusculas/minusculas incluidas)
System.out.println(a.equalsIgnoreCase(b)); // true (ignora mayusculas/minusculas)
```

+ trim()
```java
String raw = "   texto con espacios   ";
String clean = raw.trim();

System.out.println("[" + raw + "]");   // [   texto con espacios   ]
System.out.println("[" + clean + "]"); // [texto con espacios]
```

+ replace()
```java
String sentence = "Me gusta Java";

System.out.println(sentence.replace("Java", "programar")); // "Me gusta programar"
System.out.println(sentence.replace('a', 'A')); // "Me gustA JAvA"
```