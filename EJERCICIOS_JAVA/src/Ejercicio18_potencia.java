import java.util.Scanner;

public class Ejercicio_dieciocho {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el valor de la base:");
        float base = scanner.nextFloat();
        System.out.println("Ingresa el valor del exponente:");
        float exponente = scanner.nextFloat();
        double potencia = Math.pow(base, exponente);
        System.out.println("Tu resultado es: " + potencia);
        scanner.close();
    }
}
