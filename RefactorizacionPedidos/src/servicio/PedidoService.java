// Principios SRP y OCP
package servicio;

import modelo.Pedido;
import modelo.Producto;
import repositorio.PedidoRepository;
import util.CalculadoraFinanciera;

public class PedidoService {

    private final PedidoRepository repositorio;

    // Constructor
    public PedidoService(PedidoRepository repositorio) {
        this.repositorio = repositorio;
    }

    public void procesarPedido(Pedido pedido,
    EstrategiaDescuento estrategia) {

        Producto producto = pedido.getProducto();
        int cantidad = pedido.getCantidad();

        // 1. Validar stock y cantidad
        if (!producto.tieneStockSuficiente(cantidad)) {
            throw new IllegalArgumentException(
                "Cantidad inválida o stock insuficiente");
        }

        // 2. Calcular subtotal
        double subtotal = producto.getPrecioUnitario() * cantidad;

        // 3. Aplicar estrategia de descuento
        double montoTrasDescuento = estrategia.aplicarDescuento(subtotal);
        double descuento = subtotal - montoTrasDescuento;

        // 4. Calcular IVA y costo de envío
        double iva = CalculadoraFinanciera.calcularIva(montoTrasDescuento);
        double costoEnvio = CalculadoraFinanciera.calcularCostoEnvio(montoTrasDescuento);

        // 5. Calcular total
        double total = montoTrasDescuento + iva + costoEnvio;

        // 6. Asignar los resultados al pedido
        pedido.asignarTotales(subtotal, descuento, iva, costoEnvio, total);

        // 7. Actualizar stock
        producto.descontarStock(cantidad);

        // 8. Guardar el pedido
        repositorio.guardar(pedido);
    }
}