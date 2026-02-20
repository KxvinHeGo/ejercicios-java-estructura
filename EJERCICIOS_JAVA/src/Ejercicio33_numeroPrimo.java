import java.util.Scanner;

public class Ejercicio_trentaytres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa un número:");
        int numero = scanner.nextInt();
        boolean primo = true;

        if (numero <= 1) {
            primo = false;
        }

        for (int i = 2; i < numero; i++) {
            if (numero % i == 0) {
                primo = false;
                break;
            }
        }

        if (primo) {
            System.out.println("El número que ingresaste es un número primo.");
        } else {
            System.out.println("El número que ingresaste no es un número primo.");
        }

        scanner.close();
    }
} 