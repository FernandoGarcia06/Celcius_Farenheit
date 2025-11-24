import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("BIENVENIDO AL CONVERSOR DE TEMPERATURAS");
        Scanner sc = new Scanner(System.in);//Se crea el objeto Scanner para leer la entrada del usuario    

        System.out.println("Ingrese la temperatura en Celsius:");
        double C = sc.nextDouble();//declaaramos que lo que nos de el usuario es igual C


        FAC conversor = new FAC();//creamos el objeto conversor de la clase FAC 
        //incicamos que C del objeto conversor es igual a C que le pedimos al usuario
        conversor.C = C;
        // Llammamos al metodo fa del objeto conversor
         conversor.fa();
    }
}
