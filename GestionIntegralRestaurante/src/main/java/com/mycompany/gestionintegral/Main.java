package com.mycompany.gestionintegral;

import java.util.Scanner;

/** Programa principal: menú de consola para gestionar la red de restaurantes desde Management. */
public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Management gestion = new Management();

        int opcion;
        do {
            System.out.println();
            System.out.println("**** GESTIÓN INTEGRAL DE RESTAURANTES ****");
            System.out.println("1. Registrar restaurante");
            System.out.println("2. Listar establecimientos");
            System.out.println("3. Buscar restaurante");
            System.out.println("4. Gestionar establecimiento");
            System.out.println("5. Consultar recaudación");
            System.out.println("6. Resumen económico de la red");
            System.out.println("7. Restaurante con mayor ingreso");
            System.out.println("8. Eliminar restaurante");
            System.out.println("9. Estadísticas generales");
            System.out.println("0. Salir");
            opcion = leerEntero(teclado, "Elige una opción: ");

            switch (opcion) {
                case 1:     //Registrar restaurante
                    registrarRestaurante(teclado, gestion);
                    break;
                case 2:     //Listar establecimientos
                    gestion.listar();
                    break;
                case 3: {   //Buscar restaurante
                    // Llaves en el case para que cada variable r solo exista dentro de su case
                    Restaurante r = gestion.buscar(leerEntero(teclado, "Identificador: "));
                    if (r == null) {
                        System.out.println("No existe ningún restaurante con ese identificador.");
                    } else {
                        r.mostrarInformacion();
                    }
                    break;
                }
                case 4: {   //Gestionar establecimiento
                    Restaurante r = gestion.buscar(leerEntero(teclado, "Identificador: "));
                    if (r == null) {
                        System.out.println("No existe ningún restaurante con ese identificador.");
                    } else {
                        gestionarEstablecimiento(teclado, r);
                    }
                    break;
                }
                case 5: {   //Consultar recaudación
                    Restaurante r = gestion.buscar(leerEntero(teclado, "Identificador: "));
                    if (r == null) {
                        System.out.println("No existe ningún restaurante con ese identificador.");
                    } else {
                        System.out.println("Recaudación de " + r.getNombre() + ": " + r.calcularIngresos() + " €");
                    }
                    System.out.println("Recaudación total de la red: " + gestion.recaudacionTotal() + " €");
                    break;
                }
                case 6:     //Resumen económico de la red
                    gestion.resumenEconomico();
                    break;
                case 7: {   //Restaurante con mayor ingreso
                    Restaurante mayor = gestion.mayorRecaudacion();
                    if (mayor == null) {
                        System.out.println("No hay restaurantes registrados.");
                    } else {
                        System.out.println("Mayor recaudación: " + mayor.getNombre() + " con " + mayor.calcularIngresos() + " €");
                    }
                    break;
                }
                case 8: {   //Eliminar restaurante
                    int id = leerEntero(teclado, "Identificador del restaurante a eliminar: ");
                    if (gestion.eliminar(id)) {
                        System.out.println("Restaurante " + id + " eliminado.");
                    } else {
                        System.out.println("No existe ningún restaurante con ese identificador.");
                    }
                    break;
                }
                case 9:     //Estadísticas generales
                    gestion.estadisticas();
                    break;
                case 0:
                    System.out.println("Fin del programa. Hasta pronto.");
                    break;
                default:
                    System.out.println("La opción introducida no es válida.");
            }
        } while (opcion != 0);
    }

    /** Pide el tipo y los datos del restaurante, lo crea y lo registra en Management. */
    private static void registrarRestaurante(Scanner teclado, Management gestion) {
        System.out.println("1. Restaurante tradicional");
        System.out.println("2. Restaurante In & Out");
        int tipo = leerEntero(teclado, "Tipo: ");
        if (tipo != 1 && tipo != 2) {
            System.out.println("Tipo no válido.");
            return;
        }

        int id = leerEntero(teclado, "Identificador: ");
        if (gestion.buscar(id) != null) {
            System.out.println("Ya existe un restaurante con ese identificador.");
            return;
        }
        String nombre = leerTexto(teclado, "Nombre: ");
        String direccion = leerTexto(teclado, "Dirección: ");

        if (tipo == 1) {
            int capacidad = leerEntero(teclado, "Capacidad máxima (personas): ");
            int mesas = leerEntero(teclado, "Número de mesas: ");
            gestion.registrar(new RestauranteTradicional(id, nombre, direccion, capacidad, mesas));
        } else {
            int capacidad = leerEntero(teclado, "Pedidos simultáneos máximos: ");
            gestion.registrar(new RestauranteInOut(id, nombre, direccion, capacidad));
        }
        System.out.println("Restaurante registrado.");
    }

    /** Submenú del restaurante elegido: solo muestra las operaciones de su modalidad. */
    private static void gestionarEstablecimiento(Scanner teclado, Restaurante r) {
        int opcion;
        do {
            System.out.println();
            System.out.println("**** " + r.getNombre() + " ****");
            System.out.println("1. Ver información");
            System.out.println("2. Consultar estado");
            System.out.println("3. Consultar recaudación");
            System.out.println("4. Cobrar (mesa en tradicional / pedido en In & Out)");
            if (r instanceof RestauranteTradicional) {
                System.out.println("5. Ocupar mesa");
                System.out.println("6. Liberar mesa");
            } else {
                System.out.println("7. Registrar pedido");
                System.out.println("8. Iniciar preparación");
                System.out.println("9. Marcar como preparado");
                System.out.println("10. Ver pedidos pendientes");
            }
            System.out.println("0. Volver");
            opcion = leerEntero(teclado, "Elige una opción: ");

            switch (opcion) {
                // Opciones comunes: cada tipo ejecuta su versión (polimorfismo)
                case 1:
                    r.mostrarInformacion();
                    break;
                case 2:
                    r.mostrarEstado();
                    break;
                case 3:
                    System.out.println("Recaudación: " + r.calcularIngresos() + " €");
                    break;
                case 4: {
                    int identificador = leerEntero(teclado, "Número de mesa o de pedido: ");
                    double importe = leerDouble(teclado, "Importe: ");
                    if (r.gestionarPedido(identificador, importe)) {
                        System.out.println("Cobro registrado.");
                    } else {
                        System.out.println("Operación no válida.");
                    }
                    break;
                }
                // Cases agrupados para no repetir código: el 5 no lleva break y sigue al 6,
                // y el 7, 8 y 9 siguen al 10. Dentro de cada método se distingue la opción.
                case 5:
                case 6:
                    if (r instanceof RestauranteTradicional) {
                        operacionTradicional(teclado, (RestauranteTradicional) r, opcion);
                    } else {
                        System.out.println("Operación bloqueada: solo para restaurantes tradicionales.");
                    }
                    break;
                case 7:
                case 8:
                case 9:
                case 10:
                    if (r instanceof RestauranteInOut) {
                        operacionInOut(teclado, (RestauranteInOut) r, opcion);
                    } else {
                        System.out.println("Operación bloqueada: solo para restaurantes In & Out.");
                    }
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal.");
                    break;
                default:
                    System.out.println("La opción introducida no es válida.");
            }
        } while (opcion != 0);
    }

    /** Operaciones del restaurante tradicional: ocupar (5) o liberar (6) una mesa. */
    private static void operacionTradicional(Scanner teclado, RestauranteTradicional t, int opcion) {
        if (opcion == 5) {
            if (t.consultarMesasDisponibles() == 0) {
                System.out.println("No hay mesas disponibles.");
            } else {
                int personas = leerEntero(teclado, "¿Cuántas personas? ");
                if (personas > t.consultarAforoDisponible()) {
                    System.out.println("Solo queda aforo para " + t.consultarAforoDisponible() + " personas.");
                } else {
                    System.out.println("Mesa asignada: " + t.registrarMesa(personas));
                }
            }
        } else {
            int mesa = leerEntero(teclado, "Mesa a liberar: ");
            String error = t.errorLiberar(mesa);
            if (!error.isEmpty()) {
                System.out.println(error);
            } else {
                t.liberarMesa(mesa);
                System.out.println("Mesa " + mesa + " liberada.");
            }
        }
    }

    /** Operaciones del In & Out: registrar (7), preparar (8), marcar listo (9) y ver pendientes (10). */
    private static void operacionInOut(Scanner teclado, RestauranteInOut io, int opcion) {
        switch (opcion) {
            case 7: {
                int idPedido = leerEntero(teclado, "Identificador del pedido: ");
                double importe = leerDouble(teclado, "Importe: ");
                io.registrarPedido(idPedido, importe);
                break;
            }
            case 8:
                io.cambiarEstado(leerEntero(teclado, "Pedido a preparar: "), "Preparando");
                break;
            case 9:
                io.cambiarEstado(leerEntero(teclado, "Pedido listo: "), "Preparado");
                break;
            case 10:
                io.verPendientes();
                break;
        }
    }

    //Lectura de datos: el programa no se cierra si se escribe un dato no válido

    /** Pide un número entero hasta que se introduce uno válido. */
    private static int leerEntero(Scanner teclado, String mensaje) {
        System.out.print(mensaje);
        while (!teclado.hasNextInt()) {
            System.out.print("Error: introduce un número entero. " + mensaje);
            teclado.next();
        }
        int valor = teclado.nextInt();
        teclado.nextLine();                 // limpia el Intro de nextInt
        return valor;
    }

    /** Pide un número decimal hasta que se introduce uno válido. */
    private static double leerDouble(Scanner teclado, String mensaje) {
        System.out.print(mensaje);
        while (!teclado.hasNextDouble()) {
            System.out.print("Error: introduce un número. " + mensaje);
            teclado.next();
        }
        double valor = teclado.nextDouble();
        teclado.nextLine();
        return valor;
    }

    /** Pide un texto hasta que no esté vacío. */
    private static String leerTexto(Scanner teclado, String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = teclado.nextLine().trim();
        } while (texto.isEmpty());
        return texto;
    }
}