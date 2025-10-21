
import java.util.List;
import java.util.UUID;

public class SistemaDePedidos {
    private final EventBus bus;

    public SistemaDePedidos(EventBus bus) {
        this.bus = bus;
    }

    public void crearPedido(String mesaId, List<String> items) {
        String pedidoId = UUID.randomUUID().toString();
        PedidoRealizadoEvent e = new PedidoRealizadoEvent(mesaId, pedidoId, items);
        System.out.println("[Pedidos] Nuevo pedido: " + e);
        bus.publicar(e);
    }
}