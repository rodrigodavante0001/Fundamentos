package BuclesJava;
import java.util.Scanner;

public class ElegirEquipo {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int equipo;
        do {
            System.out.print("Elige un equipo del 1 al 5: ");
            equipo = teclado.nextInt();
        } while (equipo < 1 || equipo > 5);
        System.out.println("Has elegido el equipo " + equipo);
        teclado.close();
    }
}
