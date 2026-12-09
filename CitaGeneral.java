public class CitaGeneral extends CitaBase {
    public CitaGeneral(String paciente, String fecha) {
        super(paciente, fecha);
    }

    @Override
    public String getDescripcion() {
        return "Cita GENERAL -> " + super.getDescripcion();
    }

    @Override
    public double getCosto() {
        return 50.0;
    }
}