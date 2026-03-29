package examples.p04_casting;

public class Casting {

    public static void main(String[] args) {
        //Cast autommático
        int num = 3; 
        double myDouble = num;
        System.out.println(myDouble);
        // Cast de reducción
        double newDouble = 8.4;
        int newInt = (int) newDouble;
        System.out.println(newInt);
        
    }
}
