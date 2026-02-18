# Operadores 

## Operadores aritméticos
* `+` → Suma
* `-` → Resta
* `*` → Multiplicación
* `/` → División
* `%` → Módulo (resto)

### Ejemplo
```java
int a = 10, b = 3;
System.out.println(a + b);  // 13
System.out.println(a - b);  // 7
System.out.println(a * b);  // 30
System.out.println(a / b);  // 3 (división entera)
System.out.println(a % b);  // 1 (resto)
```

---

## Operadores de asignación
* `=` → Asigna un valor
* `+=` → Suma y asigna (x += 5 es igual a x = x + 5)
* `-=` → Resta y asigna
* `*=` → Multiplica y asigna
* `/=` → Divide y asigna
* `%=` → Módulo y asigna

### Ejemplo
```java
int x = 10;
x += 5;  // x = 15
x -= 3;  // x = 12
x *= 2;  // x = 24
x /= 4;  // x = 6
x %= 4;  // x = 2
```

---

## Operadores de comparación
* `==` → Igual a
* `!=` → Distinto de
* `>` → Mayor que
* `<` → Menor que
* `>=` → Mayor o igual que
* `<=` → Menor o igual que

### Ejemplo
```java
int a = 5, b = 10;
System.out.println(a == b);  // false
System.out.println(a != b);  // true
System.out.println(a > b);   // false
System.out.println(a < b);   // true
System.out.println(a >= 5);  // true
System.out.println(b <= 10); // true
```

---

## Operadores lógicos
* `&&` → AND lógico (ambas condiciones deben ser verdaderas)
* `||` → OR lógico (al menos una condición debe ser verdadera)
* `!` → NOT lógico (invierte el valor booleano)

### Ejemplo
```java
boolean esAdulto = true;
boolean tieneLicencia = false;

System.out.println(esAdulto && tieneLicencia);  // false
System.out.println(esAdulto || tieneLicencia);  // true
System.out.println(!esAdulto);                  // false
```

---

## Operadores de incremento/decremento
* `++` → Incrementa en 1
* `--` → Decrementa en 1

### Ejemplo
```java
int x = 5;
x++;  // x = 6 (post-incremento)
++x;  // x = 7 (pre-incremento)
x--;  // x = 6 (post-decremento)
--x;  // x = 5 (pre-decremento)
```

---

## Operador ternario
* `condition ? valueIfTrue : valueIfFalse`

### Ejemplo
```java
int age = 18;
String status = (age >= 18) ? "Adulto" : "Menor";
System.out.println(status);  // Adulto
```
