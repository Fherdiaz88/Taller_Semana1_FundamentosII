package modelo;

public class Pedido {
    private final int numeroPedido;
    private final Cliente cliente;
    private final Producto producto;
    private final int cantidad;
    private double subtotal;
    private double descuento;
    private double iva;
    private double costoEnvio;
    private double total;

    public Pedido(int numeroPedido, Cliente cliente, Producto producto, int cantidad) {
        this.numeroPedido = numeroPedido;
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public void asignarTotales(double subtotal, double descuento, double iva, double costoEnvio, double total) {
        this.subtotal = subtotal;
        this.descuento = descuento;
        this.iva = iva;
        this.costoEnvio = costoEnvio;
        this.total = total;
    }

    public int getNumeroPedido() { return numeroPedido; }
    public Cliente getCliente() { return cliente; }
    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public double getSubtotal() { return subtotal; }
    public double getDescuento() { return descuento; }
    public double getIva() { return iva; }
    public double getCostoEnvio() { return costoEnvio; }
    public double getTotal() { return total; }
}