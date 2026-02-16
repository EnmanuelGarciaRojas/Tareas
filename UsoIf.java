package Tareas;

import java.util.Scanner;

public class UsoIf {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su calificacion (0-100): ");
        int calificacion = sc.nextInt();

        char Caracter;

        if (calificacion >= 90) {
            Caracter = 'A';
        } else if (calificacion >= 80) {
            Caracter = 'B';
        } else if (calificacion >= 70) {
            Caracter = 'C';
        } else if (calificacion >= 60) {
            Caracter = 'D';
        } else {
            Caracter = 'F';
        }

        System.out.println("Su calificacion es: " + Caracter);

        if (calificacion >= 70) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Reprobado");
        }

    }
}