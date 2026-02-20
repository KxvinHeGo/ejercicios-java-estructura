import java.util.Scanner;

public class Ejercicio_uno {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("¿Cuál es tu nombre?:");
        String nombre = scanner.nextLine();
        System.out.println("Hola " + nombre + ", espero tengas un buen día.");
        scanner.close();
    }
}
