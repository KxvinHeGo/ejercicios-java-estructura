import java.util.Scanner;

public class Ejercicio_veinticinco {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa la duración de la llamada en minutos:");
        int minutos = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Ingresa el día:");
        String dia = scanner.nextLine();
        System.out.println("Ingresa el turno (mañana o tarde):");
        String turno = scanner.nextLine();

        double costo = 0;

        if (minutos <= 5) {
            costo = minutos*1;
        }
        else if (minutos <= 8) {
            costo = (5*1) + (minutos-5)*0.80;
        }
        else if (minutos <= 10) {
            costo = (5*1) + (3*0.80) + (minutos-8)*0.70;
        }
        else {
            costo = (5*1) + (3*0.80) + (2*0.70) + (minutos-10)*0.50;
        }

        double impuesto = 0;

        // Impuestos
        if (dia.equals("domingo")) {
            impuesto = costo*0.03;
        }
        else {
            if (turno.equals("mañana")) {
                impuesto = costo*0.15;
            }
            else {
                impuesto = costo*0.10;
            }
        }

        double total = costo+impuesto;

        System.out.println("Costo base: " + costo + " euros");
        System.out.println("Impuesto: " + impuesto + " euros");
        System.out.println("Total a pagar: " + total + " euros");

        scanner.close();
    }
}