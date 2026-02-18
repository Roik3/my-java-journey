package examples.p02_variables_constants;

public class VariablesConstants {

    public static void main(String[] args) {

        byte age = 30;
        int year = 2025;

        int bDay = year - age;
        System.out.println("El año de nacimiento es: "+ bDay);

        final int ID  = 49381730;
        System.out.println("El ID de Jonh Doe es: " + ID);
    }
    
}
