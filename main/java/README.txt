#  La Taberna del Bus de Eventos

###  Descripción
Este proyecto implementa una arquitectura **basada en eventos (Event Bus)** en Java.
El escenario simula una taberna universitaria llamada **"El Gólem Alquímico"**, donde distintos sistemas (barra, cocina, banda, panel LED, etc.) se comunican **sin conocerse directamente**, mediante un **EventBus**.

Cada componente se registra como **publicador (publisher)** o **suscriptor (subscriber)** y actúa de forma independiente.
Esto permite añadir nuevos comportamientos sin modificar el código existente (desacoplamiento total).

---

##  Conceptos Principales

###  Event Bus
Es el canal de comunicación central.
Los componentes pueden:
- **Publicar eventos** (`publicar(evento)`)
- **Suscribirse a tipos de eventos** (`suscribir(tipoEvento, suscriptor)`)

### Componentes
| Componente | Rol | Evento que maneja/publica |
|-------------|------|----------------------------|
| **SistemaDePedidos** | Publicador | Publica `PedidoRealizadoEvent` |
| **Barra** | Suscriptor + Publicador | Escucha `PedidoRealizadoEvent` → publica `BebidaServidaEvent` |
| **Cocina** | Suscriptor + Publicador | Escucha `PedidoRealizadoEvent` → publica `ComidaPreparadaEvent` |
| **Banda** | Publicador | Publica periódicamente `BandaTocandoEvent` |
| **SistemaDeSonido** | Suscriptor | Escucha `BandaTocandoEvent` |
| **PanelLED** | Suscriptor global | Escucha todos los eventos (`Object.class`) |
| **SistemaDeHumo** | Suscriptor (BONUS) | Escucha `BandaTocandoEvent` y reacciona si la canción es especial |

---

##  Estructura del Proyecto
LaTabernaDelBusDeEventos/
├── README.md
└── src/
├── bus/
│   └── EventBus.java
├── events/
│   ├── PedidoRealizadoEvent.java
│   ├── BebidaServidaEvent.java
│   ├── ComidaPreparadaEvent.java
│   └── BandaTocandoEvent.java
├── components/
│   ├── SistemaDePedidos.java
│   ├── Barra.java
│   ├── Cocina.java
│   ├── Banda.java
│   ├── SistemaDeSonido.java
│   ├── PanelLED.java
│   └── SistemaDeHumo.java
└── main/
└── Main.java

---

## ⚙️ Requisitos Técnicos
- Java **17** o superior (usa `record`)
- No se necesita ningún framework externo
- Se puede ejecutar por consola

---

##  Compilación y Ejecución

Desde la raíz del proyecto, abre una terminal y ejecuta:

```bash
# 1 Compilar
javac -d out src/**/*.java

# 2 Ejecutar
java -cp out main.Main

#  Flujo de Ejemplo
	1.	SistemaDePedidos crea un pedido:

	2.	Se publica un PedidoRealizadoEvent.
	•	Barra detecta la bebida y tras 2 segundos publica BebidaServidaEvent.
	•	Cocina detecta la comida y tras 5 segundos publica ComidaPreparadaEvent.
	3.	El PanelLED muestra mensajes para cada evento.
	4.	La Banda publica cada cierto tiempo un BandaTocandoEvent,
y SistemaDeSonido ajusta su ecualizador.
	5.	(BONUS) El SistemaDeHumo se activa si la banda toca “Through the Fire and Flames”.

#  Ejemplo de Salida Esperada
[Pedidos] Nuevo pedido: PedidoRealizadoEvent[mesaId=Mesa 5, pedidoId=123, items=[Cerveza, Hamburguesa]]
[Barra] Preparando bebida: Cerveza para mesa Mesa 5
[Cocina] Cocinando: Hamburguesa (pedido 123)
[Banda] Tocando: El Algoritmo del Amor
[Sonido] Ajustando ecualizador para: El Algoritmo del Amor
[PANEL LED] Notificación -> BandaTocandoEvent[...]
[Barra] Bebida servida: BebidaServidaEvent[mesaId=Mesa 5, bebida=Cerveza]
[PANEL LED] Notificación -> BebidaServidaEvent[...]
[Cocina] Comida lista: ComidaPreparadaEvent[pedidoId=123, plato=Hamburguesa]
[PANEL LED] Notificación -> ComidaPreparadaEvent[...]
[Main] Demo finalizada. Cerrando servicios...

# BONUS – Extensibilidad

El proyecto demuestra que se puede agregar un nuevo suscriptor (SistemaDeHumo)
sin modificar ni el EventBus ni la Banda.

