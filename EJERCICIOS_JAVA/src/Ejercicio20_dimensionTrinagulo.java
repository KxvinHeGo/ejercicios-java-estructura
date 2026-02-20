import java.util.Scanner;

public class Ejercicio_veinte {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el primer valor del triángulo:");
        double ladoA = scanner.nextDouble();
        System.out.println("Ingresa el segundo valor del triángulo:");
        double ladoB = scanner.nextDouble();
        System.out.println("Ingresa el tercer valor del triángulo:");
        double ladoC = scanner.nextDouble();

        // Equilátero
        if (ladoA == ladoB && ladoB == ladoC) {
            System.out.println("Es un triángulo equilátero");
        }
        // Pitágoras
        else if (ladoA*ladoA + ladoB*ladoB == ladoC*ladoC) {
            System.out.println("Es un triángulo rectángulo");
        }
        // Isósceles
        else if (ladoA == ladoB && ladoA == ladoC && ladoB == ladoC) {
            System.out.println("Es un triángulo isósceles");
        }
        else {
            System.out.println("Es un triángulo escaleno");
        }

        scanner.close();
    }
}
