import java.util.function.Consumer;

public class PanelLED {
    private final EventBus bus;
    private final Consumer<Object> handler = this::onEvento;

    public PanelLED(EventBus bus) {
        this.bus = bus;
        bus.suscribir(Object.class, handler);
    }

    private void onEvento(Object e) {
        System.out.println("[PANEL LED] Notificación -> " + e);
    }

    public void cerrar() {
        bus.desuscribir(Object.class, handler);
    }
}