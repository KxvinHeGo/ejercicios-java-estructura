import java.util.Scanner;

public class Ejercicio_trentaycuatro {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa la cantidad de trabajadores: ");
        int  cantidadTrabajadores = scanner.nextInt();

        double total = 0;

        for (int i = 1; i <= cantidadTrabajadores; i++) {

            System.out.println("Trabajador " + i);

            System.out.print("Horas trabajadas:");
            double horas = scanner.nextDouble();

            System.out.print("Pago por hora:");
            double pago = scanner.nextDouble();

            double sueldo = horas * pago;

            System.out.println("El sueldo semanal es:" + sueldo);

            total += sueldo;
        }

        System.out.println("El total a pagar de la empresa es: " + total);

        scanner.close();
    }
}