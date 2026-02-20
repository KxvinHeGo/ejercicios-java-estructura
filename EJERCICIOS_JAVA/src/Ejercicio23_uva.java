import java.util.Scanner;

public class Ejercicio_veintitres {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingresa el precio inicial por kilo:");
        double precioInicial= scanner.nextDouble();
        System.out.println("Ingresa la cantidad de kilos:");
        double kilos= scanner.nextDouble();
        System.out.println("Ingresa el tipo de uva:");
        String tipoUva= scanner.next();
        System.out.println("Ingresa el tamaño de uva:");
        int tamanioUva= scanner.nextInt();

        if (tipoUva.equals("A")) {
            if (tamanioUva == 1) {
                precioInicial = precioInicial + 0.20;
            } else {
                precioInicial = precioInicial + 0.30;
            }
        }
        else {
            if (tamanioUva == 1) {
                precioInicial = precioInicial - 0.30;
            } else {
                precioInicial = precioInicial - 0.50;
            }
        }
        
        double ganancia = (precioInicial*kilos);

        System.out.println("La ganacia total es: " + ganancia);

        scanner.close();
    }
}