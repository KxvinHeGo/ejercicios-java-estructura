import java.util.Scanner;

public class Ejercicio_veintiseis {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el día de la semana (del 1 al 7):");
        int dia = scanner.nextInt();

        if (dia==1) {
            System.out.println("el día es Lunes.");
        }
        else if (dia==2) {
            System.out.println("el día es Martes.");  
        }
        else if (dia==3) {
            System.out.println("el día es Miércoles.");  
        }
        else if (dia==4) {
            System.out.println("el día es Jueves.");  
        }
        else if (dia==5) {
            System.out.println("el día es Viernes.");  
        }
        else if (dia==6) {
            System.out.println("el día es Sábado.");  
        }
        else if (dia==7) {
            System.out.println("el día es Domingo.");  
        }
        else{
            System.out.println("Ingresa un número válido.");
        }
        scanner.close();
    }
}
