- **Null**
    
    Solo se puede usar con objetos (referencia vacía), no con tipos primitivos (`int`, `boolean`...).
    
    ```java
    String name = null;
    ```
    
- **Import**
    
    Se usa para importar clases de otros paquetes.
    
    ```java
    import basic.oop_c08.Person;
    ```
    
- **Scanner**
    
    Se usa para pedir datos al usuario por teclado.
    
    ```java
    import java.util.Scanner;
    
    Scanner scan = new Scanner(System.in);
    ```
    
- **Scope (Ámbito de actuación)**
    
    - **Globales** — Atributos de la clase, accesibles desde toda ella.
        
        ```java
        public class Classes {
            String globalName = "Raul";
        
            public static void main(String[] args) {
                // ...
            }
        }
        ```
        
    - **Locales** — Variables declaradas dentro de un método, solo visibles ahí.
        
        ```java
        public class Classes {
            public static void main(String[] args) {
                String localName = "Raul";
                // ...
            }
        }
        ```
        
- **Static**
    
    Algo `static` pertenece a la **clase**, no a cada instancia — se comparte entre todos los objetos y se puede usar sin crear un objeto (ej. `Math.random()`).