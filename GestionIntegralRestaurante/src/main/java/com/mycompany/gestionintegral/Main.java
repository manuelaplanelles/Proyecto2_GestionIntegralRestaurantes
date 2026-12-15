package com.mycompany.gestionintegral;

import java.net.Socket;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Management gestion = new Management();

        int opcion;
        do{
            System.out.println();
            System.out.println("*** GESTIÓN INTEGRAL DE RESTAURANTES ***");
            System.out.println("1. Registrar restaurante.");
            System.out.println("2. Listar establecimientos.");
            System.out.println("3. Buscar restaurante.");
            System.out.println("4. Gestionar establecimiento.");
            System.out.println("5. Consultar recaudación.");
            System.out.println("6. Resumen económico de la red.");
            System.out.println("7. Restaurante con mayor ingreso.");
            System.out.println("8. Eliminar restaurante.");
            System.out.println("9. Estadísticas generales.");
            System.out.println("0. Salir.");
            opcion = leerEntero(teclado, "Elegir una opción: ");

            switch (opcion) {
                case 1:
                    registrarRestaurante(teclado, gestion);
                    break;
                case 2:
                    gestion.listar();
                    break;
                case 3:
                    Restaurante r = gestion.buscar(leerEntero(teclado, "Identificador: "));
                    if (r == null){
                        System.out.println("No existe ningun restaurante con ese identificador.");
                    }else {
                        r.mostrarInformacion();
                    }
                    break;
                case 4:
                    if(gestion.contar()==0){
                        System.out.println("No hay restaurantes registrados.");
                        break;
                    }
                    Restaurante r = gestion.buscar(leerEntero(teclado, "Identificador: "));
                    if (r == null){
                        System.out.println("No existe ningun restaurante con ese identificador.");
                    }else {
                        gestionarEstablecimiento(teclado, r);
                    }
                    break;
                case 5:
                    Restaurante r = gestion.buscar(leerEntero(teclado, "Identificador: "));
                    if (r == null){
                        System.out.println("No existe ningun restaurante con ese identificador.");
                    }else {
                        System.out.println("Recaudacion de " + r.getNombre()+": "+r.calcularIngresos()+" €");
                    }
                    System.out.println("Recaudación total de la red: "+ gestion.recaudacionTotal()+" €");
                    break;
                case 6:
                    gestion.resumenEconomico();
                    break;
                case 7:
                    Restaurante mayor = gestion.mayorRecaudacion();
                    if (r == null){
                        System.out.println("No existe ningun restaurante con ese identificador.");
                    }else {
                        System.out.println("Mayor recaudación: "+mayor.getNombre()+" (id "+mayor.getId()+") con "+mayor.calcularIngresos()+" €");
                    }
                    break;
                case 8:
                    int id =  leerEntero(teclado, "Identificador del restaurante a eliminar: ");
                    if(gestion.eliminar(id)){
                        System.out.println("Restaurante "+id+" eliminado.");
                    }else{
                        System.out.println("No existe ningun restaurante con ese identificador.");
                    }
                    break;
                case 9:
                    gestion.estadisticas();
                    break;
                case 0:
                    System.out.println("Fin del programa. Hasta pronto.");
                    break;    
                default:
                    System.out.println("La opción introducida no es válida.");
            }
        }while (opcion!=0);
    }
}

