public class NotificadorPaciente implements ObservadorCita {
    private final String nombre;

    public NotificadorPaciente(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void actualizar(String mensaje) {
        System.out.println("[NOTIFICACION a " + nombre + "] " + mensaje);
    }
}