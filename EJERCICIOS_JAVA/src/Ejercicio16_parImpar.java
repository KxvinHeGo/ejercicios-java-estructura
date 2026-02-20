import java.util.Scanner;

public class Ejercicio_dieciseis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un número:");
        float num = scanner.nextFloat();
        if (num%2==0) {
            System.out.println("El número es par.");
        } else {
            System.out.println("El número es impar.");
        }
        scanner.close();
    }
}