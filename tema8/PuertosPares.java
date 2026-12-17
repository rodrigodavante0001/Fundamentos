import java.util.Scanner;

public class PuertosPares {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Límite (positivo): ");
        int limite = teclado.nextInt();
        int puerto = 2;
        while (puerto <= limite) {
            System.out.println(puerto);
            puerto += 2;
        }
        teclado.close();
    }
}
