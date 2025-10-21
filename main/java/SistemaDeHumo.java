import java.util.function.Consumer;

public class SistemaDeHumo {
    private final EventBus bus;
    private final Consumer<BandaTocandoEvent> handler = this::onBanda;

    public SistemaDeHumo(EventBus bus) {
        this.bus = bus;
        bus.suscribir(BandaTocandoEvent.class, handler);
    }

    private void onBanda(BandaTocandoEvent e) {
        if (e.nombreCancion().equalsIgnoreCase("Through the Fire and Flames")) {
            System.out.println("[HUMO] Activando efectos de humo por: " + e.nombreCancion());
        }
    }

    public void cerrar() {
        bus.desuscribir(BandaTocandoEvent.class, handler);
    }
}