package interfaz;

public interface PedidoService {
    void agregarPedido(Calculable pedido);
    void mostrarCostosDePedidos();
    double obtenerFacturacionTotal(); 
}