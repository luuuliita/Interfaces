package interfaz;

public class PedidoRetiro implements Calculable {
    private String cliente;
    private double precioComida;

    public PedidoRetiro(String cliente, double precioComida) {
        this.cliente = cliente;
        this.precioComida = precioComida;
    }

    public String getCliente() { return cliente; }
    public double getPrecioComida() { return precioComida; }

    @Override
    public double calcularCosto() {
        return this.precioComida; 
    }

    @Override
    public String toString() {
        return "Pedido Retiro [Cliente=" + cliente + ", Costo Total=$" + calcularCosto() + "]";
    }
}
