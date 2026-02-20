import java.util.Scanner;

public class Ejercicio_dos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("¿Cuál es tu edad?:");
        int edad = scanner.nextInt();
        System.out.println("Tu edad en 10 años será de " + (edad+10) + " años");
        scanner.close();
    }
}
