import java.util.ArrayList;

// Controlador que maneja la lógica y datos de la clínica
public class ClinicaController {
    private ArrayList<Duenio> duenos;

    public ClinicaController() {
        duenos = new ArrayList<>();
    }

    // Agregar dueño
    public void agregarDueno(String nombre, String telefono, String direccion) {
        Duenio d = new Duenio(nombre, telefono, direccion);
        duenos.add(d);
    }

    // Obtener lista de dueños
    public ArrayList<Duenio> getDuenos() {
        return duenos;
    }

    // Agregar mascota a un dueño
    public boolean agregarMascota(String nombre, String especie, String raza, int edad, Duenio dueno) {
        if (dueno == null) return false;
        Mascota m = new Mascota(nombre, especie, raza, edad, dueno);
        dueno.agregarMascota(m);
        return true;
    }

    // Agregar consulta a una mascota
    public boolean agregarConsulta(String fecha, String motivo, String tratamiento, Mascota mascota) {
        if (mascota == null) return false;
        Consulta c = new Consulta(fecha, motivo, tratamiento, mascota);
        mascota.agregarConsulta(c);
        return true;
    }

    // Reportes

    // Especie más atendida
    public String especieMasAtendida() {
        ArrayList<String> especies = new ArrayList<>();
        ArrayList<Integer> conteo = new ArrayList<>();
        for (Duenio d : duenos) {
            for (Mascota m : d.getMascotas()) {
                String esp = m.getEspecie();
                int consultas = m.getConsultas().size();
                if (especies.contains(esp)) {
                    int pos = especies.indexOf(esp);
                    conteo.set(pos, conteo.get(pos) + consultas);
                } else {
                    especies.add(esp);
                    conteo.add(consultas);
                }
            }
        }
        if (!especies.isEmpty()) {
            int maxIdx = 0;
            for (int i = 1; i < conteo.size(); i++) {
                if (conteo.get(i) > conteo.get(maxIdx)) maxIdx = i;
            }
            return especies.get(maxIdx);
        }
        return "No hay datos";
    }

    // Mascota con más consultas
    public String mascotaMasConsultada() {
        Mascota masConsultas = null;
        int maxConsultas = 0;
        for (Duenio d : duenos) {
            for (Mascota m : d.getMascotas()) {
                if (m.getConsultas().size() > maxConsultas) {
                    maxConsultas = m.getConsultas().size();
                    masConsultas = m;
                }
            }
        }
        if (masConsultas != null) {
            return masConsultas.getNombre() + " (" + maxConsultas + " consultas)";
        }
        return "No hay consultas registradas";
    }
}
