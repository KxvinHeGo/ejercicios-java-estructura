import java.util.Scanner;

public class Ejercicio_doce {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el valor de A");
        double A = scanner.nextDouble();
        double C = A;
        System.out.println("Ingresa el valor de B");
        double B = scanner.nextDouble();
        A = B;
        B = C;
        System.out.println("Intercambiados los valores, A es: " + A + " y B es: " + B);
        scanner.close();
    }
}