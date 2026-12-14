import java.util.Scanner;

public class PrioridadIncidencia {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int prioridad;
        do {
            System.out.print("Introduce la prioridad (1 a 3): ");
            prioridad = teclado.nextInt();
        } while (prioridad < 1 || prioridad > 3);
        System.out.println("Prioridad aceptada: " + prioridad);
        teclado.close();
    }
}