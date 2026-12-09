public class CitaFactory {
    public static Cita crear(String tipo, String paciente, String fecha) {
        switch (tipo.toLowerCase()) {
            case "general":      return new CitaGeneral(paciente, fecha);
            case "especialista": return new CitaEspecialista(paciente, fecha);
            case "domicilio":    return new CitaDomicilio(paciente, fecha);
            default:
                throw new IllegalArgumentException("Tipo de cita no válido: " + tipo);
        }
    }
}