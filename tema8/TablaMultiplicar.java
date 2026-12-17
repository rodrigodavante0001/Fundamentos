import java.util.Scanner;

public class TablaMultiplicar {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Número: ");
        int numero = teclado.nextInt();
        int factor = 1;
        while (factor <= 10) {
            System.out.println(numero + " × " + factor + " = " + (numero * factor));
            factor++;
        }
        teclado.close();
    }
}