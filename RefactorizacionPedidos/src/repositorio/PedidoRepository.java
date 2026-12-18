//Responsabilidad Única (SRP — Single Responsibility Principle)
package repositorio;

import java.util.ArrayList;
import java.util.List;
import modelo.Pedido;

public class PedidoRepository {
    //Almacenamiento de los pedidos
    private final List<Pedido> pedidos = new ArrayList<>();
    //Método para guardar pedidos
    public void guardar(Pedido pedido) {
        pedidos.add(pedido);
    }
    //Método para consultar los pedidos
    public List<Pedido> listarPedidos() {
        return new ArrayList<>(pedidos);
    }
}
