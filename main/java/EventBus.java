import java.util.concurrent.*;
import java.util.*;
import java.util.function.Consumer;

public class EventBus {
    private final ConcurrentMap<Class<?>, CopyOnWriteArrayList<Consumer<? super Object>>> subscribers = new ConcurrentHashMap<>();

    public <T> void suscribir(Class<T> tipoEvento, Consumer<T> suscriptor) {
        subscribers.computeIfAbsent(tipoEvento, k -> new CopyOnWriteArrayList<>())
                .add((Consumer<? super Object>) suscriptor);
    }

    public <T> void desuscribir(Class<T> tipoEvento, Consumer<T> suscriptor) {
        List<Consumer<? super Object>> list = subscribers.get(tipoEvento);
        if (list != null) list.remove((Consumer<? super Object>) suscriptor);
    }

    @SuppressWarnings("unchecked")
    public void publicar(Object evento) {
        // Notificar suscriptores del tipo exacto
        List<Consumer<? super Object>> exact = subscribers.get(evento.getClass());
        if (exact != null) {
            for (Consumer<? super Object> c : exact) {
                try { c.accept(evento); } catch (Exception e) { e.printStackTrace(); }
            }
        }

        // Notificar suscriptores a Object.class (escuchan todo)
        List<Consumer<? super Object>> all = subscribers.get(Object.class);
        if (all != null) {
            for (Consumer<? super Object> c : all) {
                try { c.accept(evento); } catch (Exception e) { e.printStackTrace(); }
            }
        }
    }
}