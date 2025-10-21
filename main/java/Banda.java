import java.util.concurrent.*;

public class Banda {
    private final EventBus bus;
    private final ScheduledExecutorService exec = Executors.newSingleThreadScheduledExecutor();

    public Banda(EventBus bus) {
        this.bus = bus;
    }

    public void empezarConIntervalo(int segundosIntervalo) {
        exec.scheduleAtFixedRate(() -> {
            BandaTocandoEvent e = new BandaTocandoEvent(
                    "Los Seguidores de Dijkstra", "El Algoritmo del Amor", 180);
            System.out.println("[Banda] Tocando: " + e.nombreCancion());
            bus.publicar(e);
        }, 1, segundosIntervalo, TimeUnit.SECONDS);
    }

    public void detener() {
        exec.shutdownNow();
    }
}