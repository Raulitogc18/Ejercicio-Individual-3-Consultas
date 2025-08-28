import java.util.ArrayList;

class Mascota {
    private String nombre;
    private String especie;
    private String raza;
    private int edad;
    private Duenio dueno;
    private ArrayList<Consulta> consultas;

    public Mascota(String nombre, String especie, String raza, int edad, Duenio dueno) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.edad = edad;
        this.dueno = dueno;
        this.consultas = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getEspecie() { return especie; }
    public ArrayList<Consulta> getConsultas() { return consultas; }

    public void agregarConsulta(Consulta c) {
        consultas.add(c);
    }

    @Override
    public String toString() {
        return "Mascota: " + nombre + " (" + especie + ", " + raza + ", " + edad + " años) | Dueño: " + dueno.getNombre();
    }
}