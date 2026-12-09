public class CitaBase implements Cita {
    private String paciente;
    private String fecha;

    public CitaBase(String paciente, String fecha) {
        this.paciente = paciente;
        this.fecha = fecha;
    }

    public String getPaciente() { return paciente; }
    public String getFecha() { return fecha; }

    @Override
    public String getDescripcion() {
        return "Cita de " + paciente + " el " + fecha;
    }

    @Override
    public double getCosto() {
        return 50.0;
    }
}