# Operators 

## Arithmetic Operators
* `+` → Addition
* `-` → Subtraction
* `*` → Multiplication
* `/` → Division
* `%` → Modulo (remainder)

### Example
```java
int a = 10, b = 3;
System.out.println(a + b);  // 13
System.out.println(a - b);  // 7
System.out.println(a * b);  // 30
System.out.println(a / b);  // 3 (integer division)
System.out.println(a % b);  // 1 (remainder)
```

---

## Assignment Operators
* `=` → Assigns value
* `+=` → Add and assign (x += 5 is same as x = x + 5)
* `-=` → Subtract and assign
* `*=` → Multiply and assign
* `/=` → Divide and assign
* `%=` → Modulo and assign

### Example
```java
int x = 10;
x += 5;  // x = 15
x -= 3;  // x = 12
x *= 2;  // x = 24
x /= 4;  // x = 6
x %= 4;  // x = 2
```

---

## Comparison Operators
* `==` → Equal to
* `!=` → Not equal to
* `>` → Greater than
* `<` → Less than
* `>=` → Greater than or equal to
* `<=` → Less than or equal to

### Example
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

## Logical Operators
* `&&` → Logical AND (both conditions must be true)
* `||` → Logical OR (at least one condition must be true)
* `!` → Logical NOT (inverts the boolean value)

### Example
```java
boolean isAdult = true;
boolean hasLicense = false;

System.out.println(isAdult && hasLicense);  // false
System.out.println(isAdult || hasLicense);  // true
System.out.println(!isAdult);               // false
```

---

## Increment/Decrement Operators
* `++` → Increment by 1
* `--` → Decrement by 1

### Example
```java
int x = 5;
x++;  // x = 6 (post-increment)
++x;  // x = 7 (pre-increment)
x--;  // x = 6 (post-decrement)
--x;  // x = 5 (pre-decrement)
```

---

## Ternary Operator
* `condition ? valueIfTrue : valueIfFalse`

### Example
```java
int age = 18;
String status = (age >= 18) ? "Adult" : "Minor";
System.out.println(status);  // Adult
```
