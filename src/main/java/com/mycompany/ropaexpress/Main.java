package com.mycompany.ropaexpress;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> carrito = new ArrayList<>();
        double total = 0;
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion(sc);

            switch (opcion) {
                case 1:
                    System.out.print("Precio del producto: ");
                    String input = sc.nextLine();
                    try {
                        double precio = Double.parseDouble(input);
                        carrito.add(precio);
                        System.out.println("Producto agregado.");
                    } catch (NumberFormatException e) {
                        System.out.println("Entrada inválida. Ingrese un número.");
                    }
                    break;
                case 3:
                    if (carrito.isEmpty()) {
                        System.out.println("No hay productos.");
                        break;
                    }
                    total = calcularTotal(carrito);
                    System.out.println("\n--- REPORTE ---");
                    System.out.println("Productos: " + carrito.size());
                    System.out.println("Total a pagar: $" + String.format("%.2f", total));
                    break;
                case 4:
                    System.out.println("Gracias por visitar Tienda Express.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 4);

        sc.close();
    }

    static void mostrarMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1. Agregar producto");
        System.out.println("3. Pagar");
        System.out.println("4. Salir");
        System.out.print("Opción: ");
    }

    static int leerOpcion(Scanner sc) {
        return Integer.parseInt(sc.nextLine());
    }

    static double calcularTotal(List<Double> carrito) {
        double suma = 0;
        for (double p : carrito) suma += p;
        return suma;
    }
}