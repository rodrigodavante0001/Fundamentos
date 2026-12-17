import java.util.Scanner;

public class ColaImpresion {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Trabajos en la cola: ");
        int trabajos = teclado.nextInt();
        while (trabajos > 0) {
            trabajos--;
            System.out.println("Quedan " + trabajos);
        }
        teclado.close();
    }
}