# Variables & Constants

## Variables

### Definition
A **variable** is a space in memory that stores a value. This value can change during runtime.

### Declaration & Initialization
```java
int age;              // Declaration only
age = 25;             // Initialization

int score = 100;      // Declaration + Initialization
String name = "John"; // Works with any type
```

### ⚠️ Good Practices - Naming Variables
* Normally use **lowerCamelCase** in Java
  * Example: `userName`, `totalScore`, `isActive`
* Can start with `_`, `$`, lowercase or uppercase letter
* Java is **Case Sensitive** (`variable` and `Variable` are different)
* **Cannot** use reserved words (`int`, `class`, `public`, `void`, etc.)

---

## Constants

### Definition
A **constant** is like a variable but its value **cannot change** after initialization. Use the `final` keyword to declare it.

### Declaration & Initialization
```java
final int ID = 123456789;
final double PI = 3.14159;
final String APP_NAME = "MyApp";
```

### ⚠️ Good Practices - Naming Constants
* Usually use **UPPERCASE** letters
* If it has multiple words, use `_` to separate them
  * Example: `MAX_VALUE`, `DEFAULT_TIMEOUT`, `DATABASE_URL`  