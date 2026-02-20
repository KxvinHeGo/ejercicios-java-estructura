import java.util.Scanner;

public class Ejercicio_once {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el valor de x1:");
        double x1 = scanner.nextDouble ();
        System.out.println("Ingresa el valor de y1:");
        double y1 = scanner.nextDouble ();
        System.out.println("Ingresa el valor de x2:");
        double x2 = scanner.nextDouble ();
        System.out.println("Ingresa el valor de y2:");
        double y2 = scanner.nextDouble ();
        System.out.println("La distancia entre estos dos puntos es de: " + Math.sqrt((x2 - x1)*(x2 - x1) + (y2 - y1)*(y2 - y1)));
        scanner.close();
    }
}