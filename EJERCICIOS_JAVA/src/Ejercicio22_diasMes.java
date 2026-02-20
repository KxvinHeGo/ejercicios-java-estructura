import java.util.Scanner;

public class Ejercicio_veintidos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un mes:");
        String mes = scanner.nextLine();

        if (mes.equals("Enero") || mes.equals("Marzo") || mes.equals("Mayo") || mes.equals("Julio") || mes.equals("Agosto") || mes.equals("Octubre") || mes.equals("Diciembre")) {
            System.out.println("El mes de " + mes + " tiene 31 días.");
        }
        else if (mes.equals("Abril") || mes.equals("Junio") || mes.equals("Septiembre") || mes.equals("Noviembre")) {
            System.out.println("El mes de " + mes + " tiene 30 días.");
        }
        else if (mes.equals("Febrero")) {
            System.out.println("El mes de " + mes + " tiene 28 días.");
        }
        else {
            System.out.println("Ingresa un mes válido.");
        }
        scanner.close();
    }
}