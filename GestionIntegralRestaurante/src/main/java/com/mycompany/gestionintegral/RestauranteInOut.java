package com.mycompany.gestionintegral;
import java.util.ArrayList;

public class RestauranteInOut extends Restaurante {
    private ArrayList<Pedido> pedidos;

    public RestauranteInOut(int id, String nombre, String direccion, int capacidadMaxima) {
        super(id, nombre, direccion, capacidadMaxima);
        this.pedidos = new ArrayList<>();
    }

    public boolean registrarPedido(int id, double importe) {
        if (id <= 0 || importe <= 0) {
            System.out.println("Error: el ID y el importe deben ser mayores que 0.");
            return false;
        }
        int activos = 0;
        for (Pedido p : pedidos) {
            if (p.getId() == id) {
                System.out.println("Error: ese ID ya existe.");
                return false;
            }
            if (!p.getEstado().equals("Entregado")) {
                activos++;
            }
        }
        if (activos >= capacidadMaxima) {
            System.out.println("Error: limite de pedidos simultaneos alcanzado.");
            return false;
        }
        pedidos.add(new Pedido(id, importe));
        System.out.println("Pedido " + id + " registrado.");
        return true;
    }

    public void cambiarEstado(int id, String nuevoEstado) {
        for (Pedido p : pedidos) {
            if (p.getId() == id) {
                if (nuevoEstado.equals("Preparando") && p.getEstado().equals("Registrado")) {
                    p.setEstado("Preparando");
                    System.out.println("Pedido " + id + " en preparacion.");
                } else if (nuevoEstado.equals("Preparado") && p.getEstado().equals("Preparando")) {
                    p.setEstado("Preparado");
                    System.out.println("Pedido " + id + " listo para entregar.");
                } else {
                    System.out.println("Error: cambio de estado no valido (estado actual: " + p.getEstado() + ").");
                }
                return;
            }
        }
        System.out.println("Error: pedido no encontrado.");
    }

    @Override
    public boolean gestionarPedido(int id, double importe) {
        for (Pedido p : pedidos) {
            if (p.getId() == id) {
                if (!p.getEstado().equals("Preparado")) {
                    System.out.println("Error: el pedido no esta preparado o ya fue entregado.");
                    return false;
                }
                if (importe != p.getImporte() || importe <= 0) {
                    System.out.println("Error: el importe no coincide (" + p.getImporte() + "euros).");
                    return false;
                }
                p.setEstado("Entregado");
                registrarIngreso(importe);
                System.out.println("Pedido " + id + " entregado y cobrado.");
                return true;
            }
        }
        System.out.println("Error: pedido no encontrado.");
        return false;
    }

    public void verPendientes() {
        System.out.println("--- Pedidos pendientes ---");
        for (Pedido p : pedidos) {
            if (!p.getEstado().equals("Entregado")) {
                System.out.println(p);
            }
        }
    }

    @Override
    public double calcularIngresos() {
        return caja;
    }

    @Override
    public void mostrarEstado() {
        int activos = 0;
        for (Pedido p : pedidos) {
            if (!p.getEstado().equals("Entregado")) activos++;
        }
        System.out.println("Pedidos activos: " + activos + "/" + capacidadMaxima + " | Total historico: " + pedidos.size());
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tipo: Restaurante In & Out (para llevar)");
    }
}