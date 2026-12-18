// Evidencia de ejecución del sistema refactorizado
import modelo.Cliente;
import modelo.Pedido;
import modelo.Producto;
import repositorio.PedidoRepository;
import servicio.DescuentoRegular;
import servicio.DescuentoVIP;
import servicio.PedidoService;

public class Main {

    //Método principal
    public static void main(String[] args) {

        // 1. Crear el repositorio y el servicio
        PedidoRepository repositorio = new PedidoRepository();
        PedidoService servicio = new PedidoService(repositorio);

        // 2. Crear los clientes
        Cliente clienteRegular = new Cliente("C001", "Genesis", false);
        Cliente clienteVIP = new Cliente("C002", "Alberto", true);

        // 3. Crear los productos
        Producto producto1 = new Producto("P001", "Teclado", 40.00, 10);
        Producto producto2 = new Producto("P002", "Monitor", 200.00, 5);

        // 4. Crear dos pedidos diferentes
        Pedido pedido1 = new Pedido(1, clienteRegular, producto1, 2);
        Pedido pedido2 = new Pedido(2, clienteVIP, producto2, 1);

        // 5. Procesar los pedidos
        servicio.procesarPedido(pedido1, new DescuentoRegular());
        servicio.procesarPedido(pedido2, new DescuentoVIP());

        // 6. Mostrar los resultados
        System.out.println("SISTEMA DE GESTION DE PEDIDOS");
        //Recorrer los pedidos almacenados
        for (Pedido pedido : repositorio.listarPedidos()) {
            mostrarPedido(pedido);
        }

        // 7. Verificar el almacenamiento
        System.out.println("\nTotal de pedidos registrados: "
                + repositorio.listarPedidos().size());
    }

    // Método para mostrar los resultados de cada pedido
    private static void mostrarPedido(Pedido pedido) {

        System.out.println("\n--------------------------------");
        System.out.println("Pedido Nro: " + pedido.getNumeroPedido());
        System.out.println("Cliente: " + pedido.getCliente().getNombre());
        System.out.println("Tipo: " +
                (pedido.getCliente().isVip() ? "VIP" : "Regular"));
        System.out.println("Producto: " + pedido.getProducto().getNombre());
        System.out.println("Cantidad: " + pedido.getCantidad());

        System.out.println("Subtotal: $" + pedido.getSubtotal());
        System.out.println("Descuento: $" + pedido.getDescuento());
        System.out.println("IVA: $" + pedido.getIva());
        System.out.println("Envio: $" + pedido.getCostoEnvio());
        System.out.println("Total: $" + pedido.getTotal()); //mostrar los valores monetarios

        System.out.println("Stock restante: "
                + pedido.getProducto().getStock());
        System.out.println("--------------------------------");
    }
}