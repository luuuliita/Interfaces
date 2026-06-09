package interfaz;

import java.util.Scanner;

public class MainPedidos {
    public static void main(String[] args) {
        PedidoService servicio = new PedidoServiceImpl();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        servicio.agregarPedido(new PedidoDelivery("Luciana", 4500.0, 800.0));
        servicio.agregarPedido(new PedidoRetiro("Brisa", 3200.0));
        servicio.agregarPedido(new PedidoDelivery("Ana", 6000.0, 1000.0));

        do {
            System.out.println("------GESTIÓN DE PEDIDO----");
            System.out.println("1. Mostrar costo individual de cada pedido");
            System.out.println("2. Obtener facturación total");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> servicio.mostrarCostosDePedidos();
                case 2 -> {
                	System.out.println("Facturación total acumulada en el día: $" + servicio.obtenerFacturacionTotal());
                }
                case 0 -> System.out.println("Saliendo del sistema de pedidos...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        scanner.close();
    }
}