import java.util.*;

public class GestorTurnos {

    private MockApiTurnos api;
    private int turnoActual;
    private int siguienteTurno;

    // =================== INICIO PATRÓN OBSERVER ===================
    private List<Observer> observadores = new ArrayList<>();

    // Permite que los observadores se suscriban
    public void agregarObservador(Observer obs) {
        observadores.add(obs);
    }

    // Permite que los observadores se desuscriban
    public void eliminarObservador(Observer obs) {
        observadores.remove(obs);
    }

    // Notifica a todos los observadores
    private void notificarObservadores() {
        for (Observer obs : observadores) {
            obs.actualizar(turnoActual, siguienteTurno);
        }
    }
    // =================== FIN PATRÓN OBSERVER ===================

    public GestorTurnos() {
        api = new MockApiTurnos();
        actualizarDesdeApi();
    }

    private void actualizarDesdeApi() {
        var datos = api.obtenerDatos();
        turnoActual = datos.get("turnoActual");
        siguienteTurno = datos.get("siguienteTurno");
    }

    public void siguienteTurno() {
        api.avanzarTurno();
        actualizarDesdeApi();
        notificarObservadores(); // 🔔 Notificamos el cambio
    }

    public void reiniciar() {
        api.reiniciar();
        actualizarDesdeApi();
        notificarObservadores(); // 🔔 Notificamos el reinicio
    }

    public String mostrarTurnoActual() {
        return "Turno actual: " + (turnoActual == 0 ? "Ninguno" : turnoActual);
    }

    public String mostrarProximoTurno() {
        return "Próximo turno: " + siguienteTurno;
    }
}
