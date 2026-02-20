import java.util.Scanner;

public class Ejercicio_veintinueve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;
        int suma = 0;
        int contador = 0;

        System.out.println("Ingresa números y usa el 0 para terminar:");
        numero = scanner.nextInt();

        while (numero != 0) {
            suma = suma + numero;
            contador++;

            numero = scanner.nextInt();
        }

        if (contador > 0) {
            double media = suma / contador;

            System.out.println("La suma total es: " + suma);
            System.out.println("La media es: " + media);
        } else {
            System.out.println("No se ingresaron números.");
        }

        scanner.close();
    }
}