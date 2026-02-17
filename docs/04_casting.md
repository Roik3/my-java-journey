# Casting 
## Definition
Casting means converting one data type into another.

### Widening Casting
Works because there is no risk of losing information. Java does this automatically.

```java
int myInt = 10;           // 10
double myDouble = myInt;  // 10.0 (automatic conversion)
```

### Narrowing Casting 
This casting must be done manually by placing the target type in parentheses `()` in front of the value.
This is required because narrowing may result in data loss.

```java
double myDouble = 9.28;         // 9.28
int myInt = (int) myDouble;     // 9 (decimal part is lost)
```