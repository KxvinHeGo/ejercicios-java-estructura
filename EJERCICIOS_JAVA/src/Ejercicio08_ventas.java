import java.util.Scanner;

public class Ejercicio_ocho {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa cuál es tu sueldo base:");
        double sueldo = scanner.nextDouble();
        System.out.println("Ingresa el valor de tu primera venta:");
        double venta1 = scanner.nextDouble();
        System.out.println("Ingresa el valor de tu segunda venta:");
        double venta2 = scanner.nextDouble();
        System.out.println("Ingresa el valor de tu tercera venta:");
        double venta3 = scanner.nextDouble();
        double comision = (venta1+venta2+venta3)*0.1;
        System.out.println("El dinero obtenido por comisiones será de: " + comision);
        System.out.println("El dinero total obtenido es: " + (sueldo+comision));
        scanner.close();
    }
}