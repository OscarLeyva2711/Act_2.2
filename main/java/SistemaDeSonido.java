import java.util.function.Consumer;

public class SistemaDeSonido {
    private final EventBus bus;
    private final Consumer<BandaTocandoEvent> handler = this::onBanda;

    public SistemaDeSonido(EventBus bus) {
        this.bus = bus;
        bus.suscribir(BandaTocandoEvent.class, handler);
    }

    private void onBanda(BandaTocandoEvent e) {
        System.out.println("[Sonido] Ajustando ecualizador para: " + e.nombreCancion());
    }

    public void cerrar() {
        bus.desuscribir(BandaTocandoEvent.class, handler);
    }
}