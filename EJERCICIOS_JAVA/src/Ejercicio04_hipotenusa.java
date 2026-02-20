import java.util.Scanner;

public class Ejercicio_cuatro {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el primer cateto:");
        int cateto1 = scanner.nextInt();
        System.out.println("Ingresa el segundo cateto:");
        int cateto2 = scanner.nextInt();
        System.out.println("La hipotenusa del triángulo es: " + Math.sqrt(cateto1*cateto1+cateto2*cateto2));
        scanner.close();
    }
}