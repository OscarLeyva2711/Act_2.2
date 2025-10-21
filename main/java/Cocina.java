

import java.util.concurrent.*;
import java.util.function.Consumer;

public class Cocina {
    private final EventBus bus;
    private final ScheduledExecutorService exec = Executors.newSingleThreadScheduledExecutor();
    private final Consumer<PedidoRealizadoEvent> handler = this::onPedido;

    public Cocina(EventBus bus) {
        this.bus = bus;
        bus.suscribir(PedidoRealizadoEvent.class, handler);
    }

    public Cocina(EventBus bus, EventBus bus1) {
        this.bus = bus1;
    }

    private void onPedido(PedidoRealizadoEvent e) {
        e.items().stream()
                .filter(item -> item.toLowerCase().contains("hamburguesa") ||
                        item.toLowerCase().contains("pizza") ||
                        item.toLowerCase().contains("plato") ||
                        item.toLowerCase().contains("comida"))
                .forEach(item -> {
                    System.out.println("[Cocina] Cocinando: " + item + " (pedido " + e.pedidoId() + ")");
                    exec.schedule(() -> {
                        ComidaPreparadaEvent ce = new ComidaPreparadaEvent(e.pedidoId(), item);
                        System.out.println("[Cocina] Comida lista: " + ce);
                        bus.publicar(ce);
                    }, 5, TimeUnit.SECONDS);
                });
    }

    public void cerrar() {
        exec.shutdownNow();
        bus.desuscribir(PedidoRealizadoEvent.class, handler);
    }
}