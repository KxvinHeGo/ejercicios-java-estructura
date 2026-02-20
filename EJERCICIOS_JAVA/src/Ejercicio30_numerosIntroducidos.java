import java.util.Scanner;

public class Ejercicio_treinta {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("¿Cuántos números vas a ingresar?:");
        int cantidad = scanner.nextInt();
        int mayores = 0;
        int menores = 0;
        int iguales = 0;

        for (int i=1;i<=cantidad;i++) {

            System.out.println("Ingresa el número " + i + ":");
            int numero = scanner.nextInt();

            if (numero > 0) {
                mayores++;
            } else if (numero < 0) {
                menores++;
            } else {
                iguales++;
            }
        }

        System.out.println("Los números mayores que 0 fueron: " + mayores);
        System.out.println("Los números menores que 0 fueron: " + menores);
        System.out.println("Los números iguales a 0 fueron: " + iguales);

        scanner.close();
    }
}
