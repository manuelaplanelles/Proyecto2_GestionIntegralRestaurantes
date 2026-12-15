package com.mycompany.gestionintegral;

public class Pedido {
    private int id;
    private double importe;
    private String estado; // "Registrado", "Preparando", "Preparado", "Entregado"

    public Pedido(int id, double importe) {
        this.id = id;
        this.importe = importe;
        this.estado = "Registrado";
    }

    public int getId() { return id; }
    public double getImporte() { return importe; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Pedido " + id + " - " + importe + "euros (" + estado + ")";
    }
}