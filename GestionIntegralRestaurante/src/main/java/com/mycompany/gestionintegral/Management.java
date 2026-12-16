package com.mycompany.gestionintegral;

import java.util.ArrayList;

// Clase encargada de gestionar la red completa de restaurantes de forma centralizada
public class Management {

    // Lista dinámica polimórfica que almacena tanto restaurantes tradicionales como In & Out (agregación)
    private ArrayList<Restaurante> restaurantes;

    // Constructor: inicializa la lista vacía al crear el objeto Management
    public Management() {
        this.restaurantes = new ArrayList<>();
    }

    // Registra un nuevo restaurante en la red; devuelve false si el objeto es nulo o el id ya existe
    public boolean registrar(Restaurante r) {
        if (r == null || buscar(r.getId()) != null) {
            return false;
        }
        restaurantes.add(r);
        return true;
    }

    // Muestra por consola los datos de todos los restaurantes registrados o avisa si la lista está vacía
    public void listar() {
        if (restaurantes.isEmpty()) {
            System.out.println("No hay restaurantes registrados.");
            return;
        }
        // Recorremos la lista llamando al método heredado mostrarInformacion() de cada restaurante
        for (Restaurante r : restaurantes) {
            r.mostrarInformacion();
            System.out.println();
        }
    }

    // Busca un restaurante por su identificador único; devuelve el objeto si lo encuentra o null si no existe
    public Restaurante buscar(int id) {
        for (Restaurante r : restaurantes) {
            if (r.getId() == id) {
                return r;
            }
        }
        return null;
    }

    // Elimina un restaurante de la lista a partir de su id; devuelve false si no se encuentra
    public boolean eliminar(int id) {
        Restaurante r = buscar(id);
        if (r == null) {
            return false;
        }
        restaurantes.remove(r);
        return true;
    }

    // Devuelve el número total de restaurantes dados de alta actualmente en la red
    public int contar() {
        return restaurantes.size();
    }

    // Suma los ingresos de todos los restaurantes aplicando ejecución polimórfica sobre calcularIngresos()
    public double recaudacionTotal() {
        double total = 0;
        for (Restaurante r : restaurantes) {
            total += r.calcularIngresos();
        }
        return total;
    }

    // Calcula la recaudación media por local; devuelve 0 si la red está vacía para evitar dividir entre cero
    public double recaudacionMedia() {
        if (restaurantes.isEmpty()) {
            return 0;
        }
        return recaudacionTotal() / restaurantes.size();
    }

    // Busca y devuelve el restaurante con mayor facturación de la red (null si no hay ninguno registrado)
    public Restaurante mayorRecaudacion() {
        if (restaurantes.isEmpty()) {
            return null;
        }
        // Tomamos el primero de la lista como referencia inicial para ir comparando
        Restaurante mayor = restaurantes.get(0);
        for (Restaurante r : restaurantes) {
            if (r.calcularIngresos() > mayor.calcularIngresos()) {
                mayor = r;
            }
        }
        return mayor;
    }

    // Imprime el desglose económico de cada establecimiento junto con el total y la media global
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

    // Muestra el recuento total de establecimientos y cuántos pertenecen a cada modalidad
    public void estadisticas() {
        if (restaurantes.isEmpty()) {
            System.out.println("No hay restaurantes registrados.");
            return;
        }
        int contTradicional = 0;
        int contInOut = 0;

        // Comprobamos el tipo concreto de cada instancia con instanceof para llevar los contadores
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