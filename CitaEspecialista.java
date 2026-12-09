public class CitaEspecialista extends CitaBase {
    public CitaEspecialista(String paciente, String fecha) {
        super(paciente, fecha);
    }

    @Override
    public String getDescripcion() {
        return "Cita ESPECIALISTA -> " + super.getDescripcion();
    }

    @Override
    public double getCosto() {
        return 120.0;
    }
}