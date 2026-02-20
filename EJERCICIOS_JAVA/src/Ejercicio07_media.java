import java.util.Scanner;

public class Ejercicio_siete {
    public static void main(String[] args) {
        System.out.println("Ingresa el primer número:");
        Scanner scanner = new Scanner(System.in);
        double num1 = scanner.nextDouble();
        System.out.println("Ingresa el segundo número:");
        double num2 = scanner.nextDouble();
        System.out.println("Ingresa el segundo número:");
        double num3 = scanner.nextDouble();
        System.out.println("La media de estos datos es: " + (num1+num2+num3)/3);
        scanner.close();
    }
}