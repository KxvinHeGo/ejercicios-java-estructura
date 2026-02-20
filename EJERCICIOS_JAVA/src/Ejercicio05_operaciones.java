import java.util.Scanner;

public class Ejercicio_cinco {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el primer número:");
        int num1 = scanner.nextInt();
        System.out.println("Ingresa el segundo número:");
        int num2 = scanner.nextInt();
        System.out.println("La suma entre los dos números es: " + (num1+num2));
        System.out.println("La resta entre los dos números es: " + (num1-num2));
        System.out.println("La división entre los dos números es: " + (num1/num2));
        System.out.println("La multplicacíon entre los dos números es: " + (num1*num2));
        scanner.close();   
    }
}
