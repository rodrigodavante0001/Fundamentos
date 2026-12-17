import java.util.Scanner;

public class LecturasHastaCero {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int suma = 0;
        int lecturas = 0;
        System.out.print("Consumo en W (0 para terminar): ");
        int consumo = teclado.nextInt();
        while (consumo != 0) {
            if (consumo > 0) {
                suma += consumo;
                lecturas++;
            }
            System.out.print("Consumo en W (0 para terminar): ");
            consumo = teclado.nextInt();
        }
        System.out.println("Suma: " + suma + " W");
        System.out.println("Lecturas positivas: " + lecturas);
        teclado.close();
    }
}