import java.util.Scanner;

public class Ejercicio_trece {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingresa la distancio entre los vehículos:");
        double distancia = scanner.nextDouble();
        System.out.print("Ingresa la velocidad del primer vehículo:");
        double vehiculo1 = scanner.nextDouble();
        System.out.print("Ingresa la velocidad del segundo vehículo:");
        
        double vehiculo2 = scanner.nextDouble();

        double distanciaVehiculos = Math.abs(vehiculo1 - vehiculo2);

        if (distanciaVehiculos == 0) {
            System.out.println("No se van alcanzar");
        } else {
            double tiempoHoras = distancia / distanciaVehiculos;
            double tiempoMin = tiempoHoras * 60;

            System.out.println("Se alcanzan en " + tiempoMin + " minutos.");
        }

        scanner.close();
    }
}