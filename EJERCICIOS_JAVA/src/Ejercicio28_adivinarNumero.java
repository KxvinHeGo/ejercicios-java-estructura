import java.util.Scanner;

public class Ejercicio_veintiocho {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numAleatorio = (int)(Math.random() * 100) + 1;
        int intentos = 10;
        int numero;

        while (intentos > 0) {

            System.out.println("Adivina el número entre 1 y 100:");
            numero = scanner.nextInt();
            intentos--;

            if (numero == numAleatorio) {
                System.out.println("¡Correcto! Lo acertaste en " + (10 - intentos) + " intentos.");
                break;
            }
            else if (numero < numAleatorio) {
                System.out.println("El número es mayor");
            }
            else {
                System.out.println("El número es menor");
            }

            System.out.println("Intentos restantes: " + intentos);
        }

        if (intentos == 0) {
            System.out.println("Se acabaron los intentos. El número era: " + numAleatorio);
        }

        scanner.close();
    }
}
