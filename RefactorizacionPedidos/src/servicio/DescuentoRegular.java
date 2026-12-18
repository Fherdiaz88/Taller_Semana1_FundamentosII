// Principio Abierto/Cerrado (OCP)
package servicio;

public class DescuentoRegular implements EstrategiaDescuento {
    // Sobreescritura del método. indica que estamos implementando un método declarado previamente en la interfaz
    @Override
    public double aplicarDescuento(double precio) {
        return precio; // Sin descuento
    }
}