package com.mycompany.gestionintegral;

public abstract class Restaurante {
    protected int id;
    protected String nombre;
    protected String direccion;
    protected int capacidadMaxima;
    protected double caja;
    private static int totalRestaurantes = 0;

    public Restaurante(int id, String nombre, String direccion,
                       int capacidadMaxima) {
        this.id=id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.capacidadMaxima = capacidadMaxima;
        this.caja = 0;
        totalRestaurantes++;
    }
    public String getNombre() { return nombre; }
    public double getCaja() { return caja; }
    public static int getTotalRestaurantes() {
        return totalRestaurantes;
    }
    protected void registrarIngreso(double importe) {
        if (importe > 0) { caja += importe; }
    }
    public void mostrarInformacion() {
        System.out.println("Identificador: " + id);
        System.out.println("Restaurante: " + nombre);
        System.out.println("Direccion: " + direccion);
        System.out.println("Capacidad: " + capacidadMaxima);
        System.out.println("Caja: " + caja + " euros");
    }
    public abstract boolean gestionarPedido(int identificador, double importe);
    public abstract double calcularIngresos();
    public abstract void mostrarEstado();

    //getters y setters
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }
    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }
    public void setCaja(double caja) {
        this.caja = caja;
    }
    
}
