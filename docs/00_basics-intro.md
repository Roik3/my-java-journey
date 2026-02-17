# Java Basics - Introduction

## Comments

We can comment code using `//` for single-line comments or `/* */` for block comments.

**Examples:**
```java
// This is a single-line comment
int x = 5; // inline comment

/* This is a 
   multi-line comment */
```

## Print to Terminal

Use `System.out.print()` to display output without a newline, or `System.out.println()` for output with a newline.

**Examples:**
```java
System.out.print("Hello"); // prints without newline
System.out.println("World"); // prints with newline
System.out.println("Hello World"); // most common
```

## Semicolons (;)

In Java, **every statement must end with a semicolon** (`;`).

**Statements that require `;`:**
```java
int x = 10;
String name = "John";
System.out.println("Hello");
return x;
```

**Exceptions (NO semicolon needed):**
- Class declarations: `public class MyClass {`
- Method declarations: `public void myMethod() {`
- Control structures: `if (condition) {`, `for (int i = 0; i < 10; i++) {`
- Closing braces: `}`

**Example:**
```java
public class Example {           // No semicolon
    public static void main(String[] args) {  // No semicolon
        int number = 5;           // Semicolon required
        if (number > 0) {         // No semicolon
            System.out.println("Positive");  // Semicolon required
        }                         // No semicolon
    }
}
```

