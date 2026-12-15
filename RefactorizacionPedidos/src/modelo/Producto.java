package modelo;

public class Producto {
    private final String codigo;
    private String nombre;
    private double precioUnitario;
    private int stock;

    public Producto(String codigo, String nombre, double precioUnitario, int stock) {
        if (precioUnitario < 0 || stock < 0) {
            throw new IllegalArgumentException("Precio y stock no pueden ser negativos.");
        }
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioUnitario = precioUnitario;
        this.stock = stock;
    }

    public boolean tieneStockSuficiente(int cantidadSolicitada) {
        return cantidadSolicitada > 0 && this.stock >= cantidadSolicitada;
    }

    public void descontarStock(int cantidad) {
        if (!tieneStockSuficiente(cantidad)) {
            throw new IllegalStateException("Stock insuficiente para: " + nombre);
        }
        this.stock -= cantidad;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecioUnitario() { return precioUnitario; }
    public int getStock() { return stock; }
}