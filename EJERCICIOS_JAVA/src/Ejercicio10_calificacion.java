import java.util.Scanner;

public class Ejercicio_diez {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa la calificación del primer parcial:");
        double parcial1 = scanner.nextDouble();
        System.out.println("Ingresa la calificación del segundo parcial:");
        double parcial2 = scanner.nextDouble();
        System.out.println("Ingresa la calificación del tercer parcial:");
        double parcial3 = scanner.nextDouble();
        double prom_parciales = (parcial1+parcial2+parcial3)/3;
        System.out.println("Ingresa la calificación del examen final:");
        double exam_final = scanner.nextDouble();
        System.out.println("Ingresa la calificación del trabajo final:");
        double trabajo_final = scanner.nextDouble();
        System.out.println("La calificación final es: " + ((prom_parciales*0.55)+(exam_final*0.3)+(trabajo_final*0.15)));
        scanner.close();
    }
}
