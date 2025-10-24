// =================== INICIO PATRÓN OBSERVER ===================

public class PantallaTurnos implements Observer {

    private String nombrePantalla;

    public PantallaTurnos(String nombrePantalla) {
        this.nombrePantalla = nombrePantalla;
    }

    @Override
    public void actualizar(int turnoActual, int siguienteTurno) {
        System.out.println("[" + nombrePantalla + "] Actualización:");
        System.out.println("  Turno actual: " + (turnoActual == 0 ? "Ninguno" : turnoActual));
        System.out.println("  Próximo turno: " + siguienteTurno);
    }
}

// =================== FIN PATRÓN OBSERVER ===================
