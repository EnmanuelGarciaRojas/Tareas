package Tareas;

import java.util.Scanner;

public class Operadores {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Escriba dos numero 1: ");
        int num1 = sc.nextInt();
        System.out.print("Escriba dos numero 2: ");
        int num2 = sc.nextInt();

        System.out.println("Suma: " + (num1 + num2));
        System.out.println("Resta: " + (num1 - num2));
        System.out.println("Multiplicacion: " + (num1 * num2));
        System.out.println("Division: " + (num1 / num2));
        System.out.println("Modulo: " + (num1 % num2));

    }
}
