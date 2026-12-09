public class CitaDomicilio extends CitaBase {
    public CitaDomicilio(String paciente, String fecha) {
        super(paciente, fecha);
    }

    @Override
    public String getDescripcion() {
        return "Cita A DOMICILIO -> " + super.getDescripcion();
    }

    @Override
    public double getCosto() {
        return 180.0;
    }
}