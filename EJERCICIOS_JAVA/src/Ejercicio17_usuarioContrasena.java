import java.util.Scanner;

public class Ejercicio_diecisiete {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        String nombre_usuario = ("Kevinhenao");
        String contrasena_usuario = ("Kevin123");

        System.out.println("Ingresa el usuario:");
        String usuario = scanner.nextLine();
        System.out.println("Ingresa la contraseña:");
        String contrasena = scanner.nextLine();

        if (usuario.equals(nombre_usuario) && contrasena.equals(contrasena_usuario)) {
            System.out.println("Has entrado al sistema.");
        }
        else{
            System.out.println("Nombre de usuario o contraseña incorrecto, vuelve a intentar");
        }
        scanner.close();
    }
}