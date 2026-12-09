public class CitaConRecordatorio implements Cita {
    private final Cita cita;

    public CitaConRecordatorio(Cita cita) {
        this.cita = cita;
    }

    @Override
    public String getDescripcion() {
        return cita.getDescripcion() + " [RECORDATORIO 24h antes]";
    }

    @Override
    public double getCosto() {
        return cita.getCosto() + 10.0;
    }
}