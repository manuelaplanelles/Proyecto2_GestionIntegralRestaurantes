package com.mycompany.gestionintegral;

/**
 * Restaurante tradicional (modalidad A): gestiona un comedor por mesas.
 * La mesa N se guarda en la posición N-1 de los arrays.
 */
public class RestauranteTradicional extends Restaurante {

    private int[] mesas;               // personas sentadas en cada mesa (0 = libre)
    private boolean[] mesaFacturada;   // true = la mesa ya ha pagado
    private int aforoOcupado;          // personas que hay dentro ahora

    /** Crea el restaurante con todas las mesas libres. */
    public RestauranteTradicional(int id, String nombre, String direccion, int capacidadMaxima, int numMesas) {
        super(id, nombre, direccion, capacidadMaxima);
        mesas = new int[numMesas];
        mesaFacturada = new boolean[numMesas];
    }

    /** Sienta la reserva en la primera mesa libre. Devuelve el número de mesa o -1. */
    public int registrarMesa(int personas) {
        for (int i = 0; i < mesas.length; i++) {
            if (mesas[i] == 0) {
                mesas[i] = personas;
                aforoOcupado += personas;
                return i + 1;
            }
        }
        return -1;
    }

    /** Libera la mesa y descuenta sus personas del aforo. */
    public boolean liberarMesa(int mesa) {
        if (!errorLiberar(mesa).isEmpty()) {
            return false;
        }
        aforoOcupado -= mesas[mesa - 1];   // antes de vaciar la mesa
        mesas[mesa - 1] = 0;
        mesaFacturada[mesa - 1] = false;
        return true;
    }
    /** Devuelve el motivo por el que no se puede liberar la mesa, o "" si se puede. */
    public String errorLiberar(int mesa) {
        if (mesa < 1 || mesa > mesas.length) {
            return "La mesa " + mesa + " no existe.";
        }
        if (mesas[mesa - 1] == 0) {
            return "La mesa " + mesa + " ya está libre.";
        }
        return "";
    }


    /** Devuelve cuántas mesas están libres. */
    public int consultarMesasDisponibles() {
        int mesasLibres = 0;
        for (int i = 0; i < mesas.length; i++) {
            if (mesas[i] == 0) {
                mesasLibres++;
            }
        }
        return mesasLibres;
    }

    /** Devuelve cuántas plazas quedan libres. */
    public int consultarAforoDisponible() {
        return capacidadMaxima - aforoOcupado;
    }

    /** Devuelve el motivo por el que no se puede facturar la mesa, o "" si se puede. */
    public String errorFacturacion(int mesa) {
        if (mesa < 1 || mesa > mesas.length) {
            return "La mesa " + mesa + " no existe.";
        }
        if (mesas[mesa - 1] == 0) {
            return "La mesa " + mesa + " está libre.";
        }
        if (mesaFacturada[mesa - 1]) {
            return "La mesa " + mesa + " ya está cobrada.";
        }
        return "";
    }
    /** Factura la mesa (identificador = número de mesa). True solo si la operación es válida. */
    @Override
    public boolean gestionarPedido(int identificador, double importe) {
        if (!errorFacturacion(identificador).isEmpty() || importe <= 0) {
            return false;
        }
        registrarIngreso(importe);
        mesaFacturada[identificador - 1] = true;
        return true;
    }


    // ---------- Métodos heredados de Restaurante ----------



    /** Devuelve lo acumulado en caja. */
    @Override
    public double calcularIngresos() {
        return caja;
    }

    /** Muestra el estado de cada mesa y el aforo. */
    @Override
    public void mostrarEstado() {
        System.out.println("**** Ocupación del comedor ****");
        for (int i = 0; i < mesas.length; i++) {
            if (mesas[i] == 0) {
                System.out.println("Mesa " + (i + 1) + ": libre");
            } else if (mesaFacturada[i]) {
                System.out.println("Mesa " + (i + 1) + ": ocupada (" + mesas[i] + " personas) · cobrada");
            } else {
                System.out.println("Mesa " + (i + 1) + ": ocupada (" + mesas[i] + " personas)");
            }
        }
        System.out.println("Aforo: " + aforoOcupado + " de " + capacidadMaxima + " personas");
    }

    /** Amplía la información del padre con los datos del comedor. */
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Mesas: " + mesas.length + " (libres: " + consultarMesasDisponibles() + ")");
        System.out.println("Aforo disponible: " + consultarAforoDisponible() + " personas");
    }
}