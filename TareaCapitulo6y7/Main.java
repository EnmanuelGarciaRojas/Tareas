package Tareas.TareaCapitulo6y7;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("=============================================================");
            System.out.println("\t\t\tMENU");
            System.out.println("=============================================================");
            System.out.println("1. Cuenta Bancaria");
            System.out.println("2. Polimorfismo con Empleados");
            System.out.println("3. Ocultamiento de atributos");
            System.out.println("4. Arrays y referencias");
            System.out.println("5. Figuras geometricas");
            System.out.println("6. Gestion de productos");
            System.out.println("7. Inventario con arrays");
            System.out.println("8. Copia de arrays");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            while (!sc.hasNextInt()) {
                System.out.print("Ingrese un número válido: ");
                sc.next();
            }

            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("\n>>> Cuenta Bancaria <<<");

                    CuentaBancaria cuenta = new CuentaBancaria("001", 1000);
                    cuenta.depositar(500);
                    cuenta.retirar(200);

                    System.out.println("Saldo actual: " + cuenta.getSaldo());
                    break;

                case 2:
                    System.out.println("\n>>> Polimorfismo con Empleados <<<");

                    Empleado e1 = new Empleado.EmpleadoFijo("Juan", 25000);
                    Empleado e2 = new Empleado.EmpleadoPorHora("Ana", 80, 200);

                    System.out.println("Salario Juan: " + e1.calcularSalario());
                    System.out.println("Salario Ana: " + e2.calcularSalario());
                    break;

                case 3:
                    System.out.println("\n>>> Ocultamiento de atributos <<<");

                    ClaseA obj = new ClaseB();
                    System.out.println("Valor de x: " + obj.x);
                    break;

                case 4:
                    System.out.println("\n>>> Arrays y referencias <<<");

                    int[] array1 = { 1, 2, 3, 4 };
                    int[] array2 = array1;

                    array2[1] = 99;

                    System.out.println("Contenido del primer array:");
                    for (int n : array1) {
                        System.out.println(n);
                    }
                    break;

                case 5:
                    System.out.println("\n>>> Figuras Geometricas <<<");

                    Figura[] figuras = new Figura[3];
                    figuras[0] = new Cuadrado(4);
                    figuras[1] = new Rectangulo(3, 5);
                    figuras[2] = new Circulo(2);

                    for (Figura f : figuras) {
                        System.out.println("Area: " + f.area());
                    }
                    break;

                case 6:
                    System.out.println("\n>>> Gestion de Productos <<<");

                    Producto prod = new Producto("Laptop", 50000, 10);
                    prod.vender(2);

                    System.out.println("Producto: " + prod.getNombre());
                    System.out.println("Stock restante: " + prod.getStock());
                    break;

                case 7:
                    System.out.println("\n>>> Inventario con Arrays <<<");

                    Producto[] inventario = new Producto[3];

                    inventario[0] = new Producto("Mouse", 500, 5);
                    inventario[1] = new Producto("Teclado", 1000, 0);
                    inventario[2] = new Producto("Monitor", 8000, 3);

                    double total = 0;

                    for (Producto p : inventario) {
                        if (p.getStock() > 0) {
                            System.out.println(p.getNombre());
                            total += p.getPrecio() * p.getStock();
                        }
                    }

                    System.out.println("Valor total inventario: " + total);
                    break;

                case 8:
                    System.out.println("\n<<<>>> Copia de Arrays <<<>>>");

                    int[] original = { 10, 20, 30 };
                    int[] copia = original.clone();

                    copia[0] = 999;

                    System.out.println("Array original:");
                    for (int n : original) {
                        System.out.println(n);
                    }

                    System.out.println("Array copia:");
                    for (int n : copia) {
                        System.out.println(n);
                    }

                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}