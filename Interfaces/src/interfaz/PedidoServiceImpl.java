package interfaz;
import java.util.ArrayList;

public class PedidoServiceImpl implements PedidoService {
    private ArrayList<Calculable> listaPedidos = new ArrayList<>();

    @Override
    public void agregarPedido(Calculable pedido) {
        listaPedidos.add(pedido);
        System.out.println("Pedido registrado correctamente.");
    }

    @Override
    public void mostrarCostosDePedidos() {
        if (listaPedidos.isEmpty()) {
            System.out.println("No hay pedidos en el sistema.");
        } else {
            System.out.println("------ Detalle de Costos ------");
            listaPedidos.stream().forEach(p -> {
                System.out.println(p + "Costo calculado: $" + p.calcularCosto());
            });
        }
    }

    @Override
    public double obtenerFacturacionTotal() {
        if (listaPedidos.isEmpty()) return 0.0;

        return listaPedidos.stream()
                .map(p -> p.calcularCosto()) 
                .reduce(0.0, (suma, costo) -> suma + costo); 
    }
}
	

