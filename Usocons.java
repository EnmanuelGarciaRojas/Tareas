package Tareas;

import java.util.Scanner;

public class Usocons {
    public static void main(String[] args) {

        double PI = 3.14159;
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el radio: ");
        int r = sc.nextInt();
        System.out.println("El area es: " + (PI * r * r));
        System.out.println("El perimetro es: " + (2 * PI * r));
    }
}