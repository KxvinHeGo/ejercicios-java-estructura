import java.util.Scanner;

public class Ejercicio_veinticuatro {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa la cantidad de alumnos:");
        int cantAlumnos = scanner.nextInt();

        double pagoAlumno;
        double total;

        if (cantAlumnos >= 100) {
            pagoAlumno = 65;
            total = cantAlumnos*pagoAlumno;

        } else if (cantAlumnos >= 50) {
            pagoAlumno = 70;
            total = cantAlumnos*pagoAlumno;

        } else if (cantAlumnos >= 30) {
            pagoAlumno = 95;
            total = cantAlumnos*pagoAlumno;

        } else {
            total = 4000;
            pagoAlumno = total/cantAlumnos;
        }

        System.out.println("Cada alumno paga: " + pagoAlumno + " euros");
        System.out.println("Total a pagar a la compañía: " + total + " euros");
        scanner.close();
    }
}