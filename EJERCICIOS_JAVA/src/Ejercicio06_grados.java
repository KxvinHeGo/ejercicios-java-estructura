import java.util.Scanner;

public class Ejercicio_seis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa la temperatura en grados Fahrenheit:");
        double Fahrenheit = scanner.nextDouble();
        System.out.println("La temperatura en grados Celsius es: " + ((Fahrenheit-32)*(5.0/9.0)) + " °C");
        scanner.close();
    }
}