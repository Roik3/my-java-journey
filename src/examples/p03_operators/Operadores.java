package examples.p03_operators;

public class Operadores {
    
    public static void main(String[] args) {
        System.out.println("=== Operadores aritmeticos ===");
        int a = 10;
        int b = 3;
        System.out.println("a = " + a + ", b = " + b);
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b) + " (division entera)");
        System.out.println("a % b = " + (a % b) + " (resto)");
        System.out.println("(double) a / b = " + ((double) a / b) + " (division con decimales)");

        System.out.println("\n=== Operadores de asignacion ===");
        int x = 10;
        System.out.println("x inicial = " + x);
        x += 5;
        System.out.println("x += 5 -> " + x);
        x -= 3;
        System.out.println("x -= 3 -> " + x);
        x *= 2;
        System.out.println("x *= 2 -> " + x);
        x /= 4;
        System.out.println("x /= 4 -> " + x);
        x %= 4;
        System.out.println("x %= 4 -> " + x);

        System.out.println("\n=== Operadores de comparacion ===");
        System.out.println("a == b -> " + (a == b));
        System.out.println("a != b -> " + (a != b));
        System.out.println("a > b  -> " + (a > b));
        System.out.println("a < b  -> " + (a < b));
        System.out.println("a >= 10 -> " + (a >= 10));
        System.out.println("b <= 3  -> " + (b <= 3));

        System.out.println("\n=== Operadores logicos ===");
        boolean esAdulto = true;
        boolean tieneLicencia = false;
        System.out.println("esAdulto && tieneLicencia -> " + (esAdulto && tieneLicencia));
        System.out.println("esAdulto || tieneLicencia -> " + (esAdulto || tieneLicencia));
        System.out.println("!esAdulto -> " + (!esAdulto));

        System.out.println("\n=== Incremento y decremento ===");
        int n = 5;
        int postIncremento = n++;
        System.out.println("post-incremento: valor usado = " + postIncremento + ", n final = " + n);
        int preIncremento = ++n;
        System.out.println("pre-incremento: valor usado = " + preIncremento + ", n final = " + n);
        int postDecremento = n--;
        System.out.println("post-decremento: valor usado = " + postDecremento + ", n final = " + n);
        int preDecremento = --n;
        System.out.println("pre-decremento: valor usado = " + preDecremento + ", n final = " + n);

        System.out.println("\n=== Operador ternario ===");
        int edad = 17;
        String estado = (edad >= 18) ? "Adulto" : "Menor";
        System.out.println("edad = " + edad + " -> " + estado);
    }
}
