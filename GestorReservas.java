import java.util.ArrayList;
import java.util.List;

public class GestorReservas {
    private final List<ObservadorCita> observadores = new ArrayList<>();

    public void agregarObservador(ObservadorCita o) {
        observadores.add(o);
    }

    public void confirmar(Cita cita) {
        System.out.println("\n--- Confirmando reserva ---");
        System.out.println(cita.getDescripcion());
        System.out.println("Costo total: $" + cita.getCosto());
        for (ObservadorCita o : observadores) {
            o.actualizar("Su cita ha sido confirmada: " + cita.getDescripcion());
        }
    }
}