package com.mycompany.restaurantetradicional;

import java.util.Scanner;

/** Programa principal: alta del restaurante y menú de gestión del comedor. */
public class AppRestaurante {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        // ---------- Alta del restaurante ----------
        System.out.println("**** ALTA DEL RESTAURANTE ****");
        System.out.print("Nombre del Restaurante: ");
        String nombre = teclado.nextLine();
        System.out.print("Dirección del Restaurante: ");
        String direccion = teclado.nextLine();
        System.out.print("Capacidad máxima (personas): ");
        int capacidad = teclado.nextInt();
        teclado.nextLine();                         // limpia el Intro de nextInt
        System.out.print("Número de mesas: ");
        int numMesas = teclado.nextInt();
        teclado.nextLine();

        // Un objeto, dos referencias: hija para los métodos propios, padre para el polimorfismo
        RestauranteTradicional tradicional1 = new RestauranteTradicional(nombre, direccion, capacidad, numMesas);
        Restaurante restaurante = tradicional1;
        System.out.println("Restaurantes dados de alta: " + Restaurante.getTotalRestaurantes());

        // ---------- Menú ----------
        int opcion;
        do {
            System.out.println();
            System.out.println("**** MENÚ · " + tradicional1.getNombre() + " ****");
            System.out.println("1. Registrar ocupación de una mesa");
            System.out.println("2. Liberar una mesa");
            System.out.println("3. Consultar mesas disponibles");
            System.out.println("4. Facturar una mesa");
            System.out.println("5. Mostrar ocupación del comedor");
            System.out.println("6. Calcular recaudación");
            System.out.println("7. Información del restaurante");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:     // Registrar ocupación
                    if (tradicional1.consultarMesasDisponibles() == 0) {
                        System.out.println("Lo lamento. No hay mesas disponibles.");
                    } else {
                        System.out.print("¿Cuántas personas? ");
                        int personas = teclado.nextInt();
                        teclado.nextLine();
                        if (personas > tradicional1.consultarAforoDisponible()) {
                            System.out.println("Lo lamento. Solo tenemos para " + tradicional1.consultarAforoDisponible() + " personas.");
                        } else {
                            int mesaAsignada = tradicional1.registrarMesa(personas);
                            System.out.println("Reserva realizada su mesa es la número: " + mesaAsignada + ".");
                        }
                    }
                    break;
                case 2:     // Liberar una mesa
                    System.out.print("¿Qué mesa quieres liberar? ");
                    int mesaLiberar = teclado.nextInt();
                    teclado.nextLine();
                    String errorLiberar = tradicional1.errorLiberar(mesaLiberar);
                    if (!errorLiberar.isEmpty()) {
                        System.out.println(errorLiberar);
                    } else {
                        tradicional1.liberarMesa(mesaLiberar);
                        System.out.println("Mesa " + mesaLiberar + " liberada.");
                    }
                    break;
                case 3:     // Consultar mesas disponibles
                    System.out.println("Mesas disponibles: " + tradicional1.consultarMesasDisponibles());
                    break;
                case 4:     // Facturar una mesa
                    System.out.print("¿Qué mesa quieres facturar? ");
                    int mesaFacturar = teclado.nextInt();
                    teclado.nextLine();
                    String errorFacturar = tradicional1.errorFacturacion(mesaFacturar);
                    if (!errorFacturar.isEmpty()) {
                        System.out.println(errorFacturar);
                    } else {
                        System.out.print("Importe: ");
                        double importe = teclado.nextDouble();
                        teclado.nextLine();
                        if (restaurante.gestionarPedido(mesaFacturar, importe)) {
                            System.out.println("Mesa " + mesaFacturar + " cobrada: " + importe + " €.");
                        } else {
                            System.out.println("El importe no es válido.");
                        }
                    }
                    break;
                case 5:     // Mostrar ocupación (polimorfismo)
                    restaurante.mostrarEstado();
                    break;
                case 6:     // Calcular recaudación (polimorfismo)
                    System.out.println("Recaudación: " + restaurante.calcularIngresos() + " €");
                    break;
                case 7:     // Información del restaurante (polimorfismo)
                    restaurante.mostrarInformacion();
                    break;
                case 0:
                    System.out.println("Fin del programa. Hasta pronto.");
                    break;
                default:
                    System.out.println("La opción introducida no es válida.");
            }
        } while (opcion != 0);
    }
}