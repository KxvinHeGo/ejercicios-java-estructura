import java.util.Scanner;

public class Ejercicio_trentaydosA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Introduce el número que desees saber su tabla de multiplicar:");
        int numero = scanner.nextInt();

        for (int i=1;i<=10;i++){
            System.out.println(numero + " * " + i + " = " + (numero*i));
        }
        scanner.close();
    }
}
