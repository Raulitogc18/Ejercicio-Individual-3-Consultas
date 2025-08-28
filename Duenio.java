import java.util.ArrayList;

class Duenio {
    private String nombre;
    private String telefono;
    private String direccion;
    private ArrayList<Mascota> mascotas;

    public Duenio(String nombre, String telefono, String direccion) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
        this.mascotas = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public ArrayList<Mascota> getMascotas() { return mascotas; }

    public void agregarMascota(Mascota m) {
        mascotas.add(m);
    }

    @Override
    public String toString() {
        return "Dueño: " + nombre + ", Tel: " + telefono + ", Dirección: " + direccion;
    }
}
