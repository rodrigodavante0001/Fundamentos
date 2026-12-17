import java.util.Scanner;

public class CopiasAcumuladas {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int total = 0;
        int leidos = 0;
        while (leidos < 3) {
            System.out.print("Tamaño del archivo " + (leidos + 1) + " (MB): ");
            int tamano = teclado.nextInt();
            total += tamano;
            leidos++;
            System.out.println("Total: " + total + " MB");
        }
        teclado.close();
    }
}
