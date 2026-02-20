import java.util.Scanner;

public class Ejercicio_trentaydosB {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el número de la base:");
        int base = scanner.nextInt();
        System.out.println("Ingresa el número del exponente:");
        double exponente = scanner.nextDouble();
        double resultado = 1;

        for (int i = 1; i <= exponente; i++) {
            resultado = resultado * base;
        }

        System.out.println("El resultado es: " + resultado);
        scanner.close();
    }
}
