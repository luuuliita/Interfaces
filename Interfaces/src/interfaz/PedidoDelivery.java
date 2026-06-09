package interfaz;

public class PedidoDelivery implements Calculable {
    private String cliente;
    private double precioComida;
    private double envio;

    public PedidoDelivery(String cliente, double precioComida, double envio) {
        this.cliente = cliente;
        this.precioComida = precioComida;
        this.envio = envio;
    }

    public String getCliente() { return cliente; }
    public double getPrecioComida() { return precioComida; }
    public double getEnvio() { return envio; }

    @Override
    public double calcularCosto() {
        return this.precioComida + this.envio;
    }

    @Override
    public String toString() {
        return "Pedido Delivery |Cliente=" + cliente + ", Costo Total=$" + calcularCosto() + "|";
    }
}
