import java.util.Scanner;

public class RepiteOperacion {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int repetir;
        do {
            System.out.println("Diagnóstico realizado");
            System.out.print("¿Repetir? (1 = sí, 0 = terminar): ");
            repetir = teclado.nextInt();
        } while (repetir == 1);
        teclado.close();
    }
}