package Tareas;

public class EntenConver {
      public static void main(String[] args) {

        int entero = 75;
        double decimal = entero;

        System.out.println("(int a double)");
        System.out.println("Antes: " + entero);
        System.out.println("Después: " + decimal);

        double valorExacto = 45.3;
        int valorCortado = (int) valorExacto;

        System.out.println("(double a int)");
        System.out.println("Antes: " + valorExacto);
        System.out.println("Después: " + valorCortado);
    }
}