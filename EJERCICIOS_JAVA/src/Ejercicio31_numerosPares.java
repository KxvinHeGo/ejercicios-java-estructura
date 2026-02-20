import java.util.Scanner;

public class Ejercicio_trentayuno {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el primer número:");
        int num1 = scanner.nextInt();
        System.out.println("Ingresa el segundo número:");
        int num2 = scanner.nextInt();

        int inicio = Math.min(num1, num2);
        int fin = Math.max(num1, num2);

        System.out.println("Los números pares entre ellos son:");

        for (int i = inicio; i <= fin; i++) {
            if (i%2==0) {
                System.out.println(i);
            }
        }
        scanner.close();
    }
}