package Tareas;
import java.util.Scanner;

public class Conversion {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Escribe 1 para C->F, 2 para F->C: ");
        int opcion = sc.nextInt();
        System.out.print("Escribe la temperatura a convertir: ");
        double temp = sc.nextDouble();

        if (opcion == 1) {
            System.out.println((temp * 9.0 / 5.0) + 32);
        } else {
            System.out.println((temp - 32) * (5.0 / 9.0));
        }
    }
}
