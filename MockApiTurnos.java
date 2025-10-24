import java.util.*;

public class MockApiTurnos {
    private Map<String, Integer> datos;
    private List<Persona> personas;

    public MockApiTurnos() {
        datos = new HashMap<>();
        datos.put("turnoActual", 0);
        datos.put("siguienteTurno", 1);

        // Simulamos una "base de datos" con personas
        personas = new ArrayList<>();
        personas.add(new Persona("Juan", "Pérez", 30));
        personas.add(new Persona("María", "González", 25));
        personas.add(new Persona("Carlos", "López", 40));
        personas.add(new Persona("Lucía", "Martínez", 35));
    }

    public Map<String, Integer> obtenerDatos() {
        System.out.println("[MockAPI] Consultando estado actual...");
        return new HashMap<>(datos);
    }

    public void avanzarTurno() {
        System.out.println("[MockAPI] Avanzando turno...");
        datos.put("turnoActual", datos.get("siguienteTurno"));
        datos.put("siguienteTurno", datos.get("siguienteTurno") + 1);

        Persona persona = obtenerPersonaActual();
        if (persona != null) {
            System.out.println("[MockAPI] Datos del cliente:");
            System.out.println(" " + persona);
        } else {
            System.out.println("[MockAPI] No hay más clientes en la lista.");
        }
    }

    public void reiniciar() {
        System.out.println("[MockAPI] Reiniciando turnos...");
        datos.put("turnoActual", 0);
        datos.put("siguienteTurno", 1);
    }

    // Simula obtener la persona correspondiente al turno actual
    private Persona obtenerPersonaActual() {
        int indice = datos.get("turnoActual") - 1; // -1 porque las listas comienzan en 0
        if (indice >= 0 && indice < personas.size()) {
            return personas.get(indice);
        }
        return null;
    }
}
