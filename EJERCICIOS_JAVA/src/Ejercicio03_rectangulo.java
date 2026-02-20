import java.util.Scanner;

public class Ejercicio_tres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa la base del rectángulo:");
        int base = scanner.nextInt();
        System.out.println("Ingresa la altura del rectángulo:");
        int altura = scanner.nextInt();
        System.out.println("El perímetro del rectángulo es: " + (2*(base+altura)));
        System.out.println("El área del rectángulo es: " + (base*altura));
        scanner.close();
    }
}
