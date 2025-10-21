
import java.util.concurrent.*;
import java.util.function.Consumer;

public class Barra {
    private final EventBus bus;
    private final ScheduledExecutorService exec = Executors.newSingleThreadScheduledExecutor();
    private final Consumer<PedidoRealizadoEvent> handler = this::onPedido;

    public Barra(EventBus bus) {
        this.bus = bus;
        bus.suscribir(PedidoRealizadoEvent.class, handler);
    }

    public Barra(EventBus bus, EventBus bus1) {
        this.bus = bus1;
    }

    private void onPedido(PedidoRealizadoEvent e) {
        e.items().stream()
                .filter(item -> item.toLowerCase().contains("cerveza") ||
                        item.toLowerCase().contains("cola") ||
                        item.toLowerCase().contains("bebida"))
                .forEach(item -> {
                    System.out.println("[Barra] Preparando bebida: " + item + " para mesa " + e.mesaId());
                    exec.schedule(() -> {
                        BebidaServidaEvent be = new BebidaServidaEvent(e.mesaId(), item);
                        System.out.println("[Barra] Bebida servida: " + be);
                        bus.publicar(be);
                    }, 2, TimeUnit.SECONDS);
                });
    }

    public void cerrar() {
        exec.shutdownNow();
        bus.desuscribir(PedidoRealizadoEvent.class, handler);
    }
}