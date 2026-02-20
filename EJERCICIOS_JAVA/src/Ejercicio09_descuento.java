import java.util.Scanner;

public class Ejercicio_nueve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el valor de la compra:");
        double compra = scanner.nextDouble();
        double descuento = (compra*0.15);
        System.out.println("El precio total con descuento es de: " + (compra-descuento));
        scanner.close();
    }
}