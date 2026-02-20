import java.util.Scanner;
import java.util.Arrays;

public class Ejercicio_diecinueve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el primer número:");
        double num_uno = scanner.nextDouble();
        System.out.println("Ingresa el segundo número:");
        double num_dos = scanner.nextDouble();
        System.out.println("Ingresa el tercer número:");
        double num_tres = scanner.nextDouble();

        //Creo un arreglo para ordenar los números
        double[] numeros = {num_uno, num_dos, num_tres};
        Arrays.sort(numeros); // ordena de menor a mayor

        System.out.println("Sus número de mayor a menor son:");
        System.out.println(numeros[2] + ", " + numeros[1] + ", " + numeros[0]);

        scanner.close();
    }
}
