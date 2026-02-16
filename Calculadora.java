package Tareas;

import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("Menu:");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Salir");
            System.out.print("Ingrese una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese un numero: ");
                    int num1 = sc.nextInt();
                    System.out.print("Ingrese otro numero: ");
                    int num2 = sc.nextInt();
                    System.out.println("Suma: " + (num1 + num2));
                    break;
                case 2:
                    System.out.print("Ingrese un numero: ");
                    int num3 = sc.nextInt();
                    System.out.print("Ingrese otro numero: ");
                    int num4 = sc.nextInt();
                    System.out.println("Resta: " + (num3 - num4));
                    break;
                case 3:
                    System.out.print("Ingrese un numero: ");
                    int num5 = sc.nextInt();
                    System.out.print("Ingrese otro numero: ");
                    int num6 = sc.nextInt();
                    System.out.println("MultiplicaciÃ³n: " + (num5 * num6));
                    break;
                case 4:
                    System.out.print("Ingrese un numero: ");
                    int num7 = sc.nextInt();
                    System.out.print("Ingrese otro numero: ");
                    int num8 = sc.nextInt();
                    if (num8 != 0) {
                        System.out.println("Division: " + (num7 / num8));
                    } else {
                        System.out.println("No se puede dividir por cero.");
                    }
                    break;
                case 5:
                    break;
                default:
                    break;
            }
        } while (opcion != 5);
    }
}
