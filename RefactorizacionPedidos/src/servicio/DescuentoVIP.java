// Principio Abierto/Cerrado (OCP)
package servicio;

public class DescuentoVIP implements EstrategiaDescuento {
    // Porcentaje asumido para la demostración académica
    private static final double TASA_DESCUENTO = 0.10;

    @Override
    public double aplicarDescuento(double precio) {
        return precio * (1 - TASA_DESCUENTO);
    }
}