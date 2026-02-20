import java.util.Scanner;

public class Ejercicio_catorce {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el primer número:");
        float num1 = scanner.nextFloat();
        System.out.println("Ingresa el segundo número:");
        float num2 = scanner.nextFloat(); 
        if (num1>num2) {
            System.out.println("El primer número es mayor.");
        } else {
            if (num1==num2) {
                System.out.println("Los dos números son iguales.");
            } else {
                System.out.println("El Segundo  número es mayor.");
            }
        }
        scanner.close();
    }
}