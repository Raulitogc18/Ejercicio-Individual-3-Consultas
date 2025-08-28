public class Consulta {
    private String fecha;
    private String motivo;
    private String tratamiento;
    private Mascota mascota;

    public Consulta(String fecha, String motivo, String tratamiento, Mascota mascota) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.tratamiento = tratamiento;
        this.mascota = mascota;
    }

    public Mascota getMascota() { return mascota; }
    public String getFecha() { return fecha; }
    public String getMotivo() { return motivo; }
    public String getTratamiento() { return tratamiento; }

    @Override
    public String toString() {
        return "Consulta de " + mascota.getNombre() + " el " + fecha +
            " | Motivo: " + motivo + " | Tratamiento: " + tratamiento;
    }
}