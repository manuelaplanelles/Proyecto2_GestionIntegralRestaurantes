import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Restaurante restaurante = new RestauranteInOut("In & Out Express", "Av. Principal 42", 3);
        RestauranteInOut local = (RestauranteInOut) restaurante;

        System.out.println("Restaurantes creados (static): " + Restaurante.getTotalRestaurantes());

        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n--- MENU RESTAURANTE IN & OUT ---");
            System.out.println("1. Ver informacion del restaurante");
            System.out.println("2. Registrar pedido");
            System.out.println("3. Iniciar preparacion de pedido");
            System.out.println("4. Marcar pedido como preparado");
            System.out.println("5. Entregar y cobrar pedido");
            System.out.println("6. Ver pedidos pendientes");
            System.out.println("7. Ver estado del local");
            System.out.println("8. Ver recaudacion total");
            System.out.println("9. Probar polimorfismo y contador static");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");

            if (!sc.hasNextInt()) {
                System.out.println("Error: introduce un numero valido.");
                sc.next();
                continue;
            }
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    restaurante.mostrarInformacion();
                    break;
                case 2:
                    System.out.print("ID del pedido: ");
                    int idNuevo = sc.nextInt();
                    System.out.print("Importe: ");
                    double importe = sc.nextDouble();
                    local.registrarPedido(idNuevo, importe);
                    break;
                case 3:
                    System.out.print("ID del pedido a preparar: ");
                    local.cambiarEstado(sc.nextInt(), "Preparando");
                    break;
                case 4:
                    System.out.print("ID del pedido listo: ");
                    local.cambiarEstado(sc.nextInt(), "Preparado");
                    break;
                case 5:
                    System.out.print("ID del pedido a entregar: ");
                    int idCobro = sc.nextInt();
                    System.out.print("Importe a cobrar: ");
                    double cobro = sc.nextDouble();
                    boolean ok = restaurante.gestionarPedido(idCobro, cobro);
                    System.out.println("Operacion valida: " + ok);
                    break;
                case 6:
                    local.verPendientes();
                    break;
                case 7:
                    restaurante.mostrarEstado();
                    break;
                case 8:
                    System.out.println("Caja total: " + restaurante.calcularIngresos() + "euros");
                    break;
                case 9:
                    Restaurante otroLocal = new RestauranteInOut("In & Out Centro", "Calle Mayor 10", 5);
                    System.out.println("Nuevo restaurante creado. Total actual (static): " + Restaurante.getTotalRestaurantes());
                    otroLocal.mostrarEstado();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
            }
        }
        sc.close();
    }
}