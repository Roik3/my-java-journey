# Casting 
## Definición
El casting significa convertir un tipo de dato en otro.

### Casting de ampliación
Funciona porque no hay riesgo de perder información. Java lo hace automáticamente.

```java
int myInt = 10;           // 10
double myDouble = myInt;  // 10.0 (conversión automática)
```

### Casting de reducción
Este casting debe hacerse manualmente colocando el tipo de destino entre paréntesis `()` delante del valor.
Es necesario porque la reducción puede provocar pérdida de datos.

```java
double myDouble = 9.28;         // 9.28
int myInt = (int) myDouble;     // 9 (se pierde la parte decimal)
```