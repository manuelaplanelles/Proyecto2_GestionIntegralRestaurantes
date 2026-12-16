package com.mycompany.gestionintegral;

import java.util.ArrayList;

public class Management {

    private ArrayList<Restaurante> restaurantes;

    public Management() {
        this.restaurantes = new ArrayList<>();
    }

    // Devuelve false si es nulo o el id ya existe
    public boolean registrar(Restaurante r) {
        if (r == null || buscar(r.getId()) != null) {
            return false;
        }
        restaurantes.add(r);
        return true;
    }

    public void listar() {
        if (restaurantes.isEmpty()) {
            System.out.println("No hay restaurantes registrados.");
            return;
        }
        for (Restaurante r : restaurantes) {
            r.mostrarInformacion();
            System.out.println();
        }
    }



    
    // Devuelve null si no existe ningún restaurante con ese id
    public Restaurante buscar(int id) {
        for (Restaurante r : restaurantes) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    public boolean eliminar(int id) {
        Restaurante r = buscar(id);
        if (r == null) {
            return false;
        }
        restaurantes.remove(r);
        return true;
    }

    public int contar() {
        return restaurantes.size();
    }

    public double recaudacionTotal() {
        double total = 0;
        for (Restaurante r : restaurantes) {
            total += r.calcularIngresos();
        }
        return total;
    }

    // Devuelve 0 si la red está vacía para evitar dividir entre cero
    public double recaudacionMedia() {
        if (restaurantes.isEmpty()) {
            return 0;
        }
        return recaudacionTotal() / restaurantes.size();
    }

    public Restaurante mayorRecaudacion() {
        if (restaurantes.isEmpty()) {
            return null;
        }
        Restaurante mayor = restaurantes.get(0);
        for (Restaurante r : restaurantes) {
            if (r.calcularIngresos() > mayor.calcularIngresos()) {
                mayor = r;
            }
        }
        return mayor;
    }

    public void resumenEconomico() {
        if (restaurantes.isEmpty()) {
            System.out.println("No hay restaurantes registrados.");
            return;
        }
        System.out.println("**** RESUMEN ECONÓMICO DE LA RED ****");
        for (Restaurante r : restaurantes) {
            System.out.println(r.getNombre() + " (ID " + r.getId() + "): " + r.calcularIngresos() + " €");
        }
        System.out.println("Recaudación total: " + recaudacionTotal() + " €");
        System.out.println("Recaudación media: " + recaudacionMedia() + " €");
    }

    public void estadisticas() {
        if (restaurantes.isEmpty()) {
            System.out.println("No hay restaurantes registrados.");
            return;
        }
        int contTradicional = 0;
        int contInOut = 0;

        // Diferenciamos el tipo real de cada restaurante para el recuento
        for (Restaurante r : restaurantes) {
            if (r instanceof RestauranteTradicional) {
                contTradicional++;
            } else if (r instanceof RestauranteInOut) {
                contInOut++;
            }
        }

        System.out.println("**** ESTADÍSTICAS GENERALES ****");
        System.out.println("Total de restaurantes: " + contar());
        System.out.println("Tradicionales: " + contTradicional);
        System.out.println("In & Out: " + contInOut);
    }
}