public class Main {

    public static void main(String[] args) {

        GestorTurnos gestor = new GestorTurnos();

        // =================== INICIO PATRÓN OBSERVER ===================
        PantallaTurnos pantalla1 = new PantallaTurnos("Recepción");
        PantallaTurnos pantalla2 = new PantallaTurnos("Sala de espera");

        gestor.agregarObservador(pantalla1);
        gestor.agregarObservador(pantalla2);
        // =================== FIN PATRÓN OBSERVER ===================

        System.out.println(gestor.mostrarProximoTurno());

        gestor.siguienteTurno();

        System.out.println(gestor.mostrarTurnoActual());
        System.out.println(gestor.mostrarProximoTurno());

        gestor.siguienteTurno();
        gestor.siguienteTurno();
        gestor.siguienteTurno();

        gestor.reiniciar();
        System.out.println(gestor.mostrarTurnoActual());
    }
}
