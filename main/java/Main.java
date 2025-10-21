

import java.util.Arrays;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        EventBus bus = new EventBus();

        SistemaDePedidos pedidos = new SistemaDePedidos(bus);
        Barra barra = new Barra(bus);
        Cocina cocina = new Cocina(bus);
        Banda banda = new Banda(bus);
        SistemaDeSonido sonido = new SistemaDeSonido(bus);
        PanelLED panel = new PanelLED(bus);
        SistemaDeHumo humo = new SistemaDeHumo(bus); // BONUS

        banda.empezarConIntervalo(10);
        pedidos.crearPedido("Mesa 5", Arrays.asList("Cerveza", "Hamburguesa"));

        TimeUnit.SECONDS.sleep(20);

        System.out.println("[Main] Demo finalizada. Cerrando servicios...");
        banda.detener();
        barra.cerrar();
        cocina.cerrar();
        sonido.cerrar();
        panel.cerrar();
        humo.cerrar();

        TimeUnit.SECONDS.sleep(1);
    }
}