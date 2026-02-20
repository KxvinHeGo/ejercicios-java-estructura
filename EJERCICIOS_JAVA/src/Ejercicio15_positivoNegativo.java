import java.util.Scanner;

public class Ejercicio_quince {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un número:");
        float num = scanner.nextFloat();
        if (num>0) {
            System.out.println("El número es positivo.");
        } else {
            if (num==0) {
                System.out.println("El número es cero.");
            } else {
                System.out.println("El número es negativo.");
            }
        }
        scanner.close();
    }
}