import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorReservas gestor = new GestorReservas();

        System.out.print("Nombre del paciente: ");
        String paciente = sc.nextLine();

        gestor.agregarObservador(new NotificadorPaciente(paciente));

        System.out.print("Fecha (dd/mm/aaaa): ");
        String fecha = sc.nextLine();

        System.out.print("Tipo de cita (general/especialista/domicilio): ");
        String tipo = sc.nextLine();

        Cita cita = CitaFactory.crear(tipo, paciente, fecha);

        System.out.print("¿Desea agregar recordatorio 24h? (s/n): ");
        if (sc.nextLine().equalsIgnoreCase("s")) {
            cita = new CitaConRecordatorio(cita);
        }

        gestor.confirmar(cita);

        sc.close();
    }
}