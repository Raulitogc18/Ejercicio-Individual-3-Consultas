import java.awt.*;
import javax.swing.*;

public class ClinicaGUI extends JFrame {
    private ClinicaController controller;

    // Campos Dueño
    private JTextField tfNombreDueno, tfTelefonoDueno, tfDireccionDueno;
    private JButton btnAgregarDueno;

    // Campos Mascota
    private JTextField tfNombreMascota, tfEspecieMascota, tfRazaMascota, tfEdadMascota;
    private JComboBox<Duenio> comboDuenosMascota;
    private JButton btnAgregarMascota;

    // Campos Consulta
    private JComboBox<Mascota> comboMascotasConsulta;
    private JTextField tfFechaConsulta, tfMotivoConsulta, tfTratamientoConsulta;
    private JButton btnAgregarConsulta;

    // Reportes
    private JTextArea taReportes;
    private JButton btnActualizarReportes;

    public ClinicaGUI(ClinicaController controller) {
        this.controller = controller;
        setTitle("Clínica Veterinaria");
        setSize(500, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JTabbedPane tabs = new JTabbedPane();

        // Panel Dueños
        JPanel pDueno = new JPanel(new GridLayout(4, 2, 5, 5));
        tfNombreDueno = new JTextField();
        tfTelefonoDueno = new JTextField();
        tfDireccionDueno = new JTextField();
        btnAgregarDueno = new JButton("Agregar Dueño");
        pDueno.add(new JLabel("Nombre:")); pDueno.add(tfNombreDueno);
        pDueno.add(new JLabel("Teléfono:")); pDueno.add(tfTelefonoDueno);
        pDueno.add(new JLabel("Dirección:")); pDueno.add(tfDireccionDueno);
        pDueno.add(new JLabel("")); pDueno.add(btnAgregarDueno);
        tabs.add("Dueños", pDueno);

        // Panel Mascotas
        JPanel pMascota = new JPanel(new GridLayout(6, 2, 5, 5));
        tfNombreMascota = new JTextField();
        tfEspecieMascota = new JTextField();
        tfRazaMascota = new JTextField();
        tfEdadMascota = new JTextField();
        comboDuenosMascota = new JComboBox<>();
        btnAgregarMascota = new JButton("Agregar Mascota");
        pMascota.add(new JLabel("Nombre:")); pMascota.add(tfNombreMascota);
        pMascota.add(new JLabel("Especie:")); pMascota.add(tfEspecieMascota);
        pMascota.add(new JLabel("Raza:")); pMascota.add(tfRazaMascota);
        pMascota.add(new JLabel("Edad:")); pMascota.add(tfEdadMascota);
        pMascota.add(new JLabel("Dueño:")); pMascota.add(comboDuenosMascota);
        pMascota.add(new JLabel("")); pMascota.add(btnAgregarMascota);
        tabs.add("Mascotas", pMascota);

        // Panel Consultas
        JPanel pConsulta = new JPanel(new GridLayout(5, 2, 5, 5));
        comboMascotasConsulta = new JComboBox<>();
        tfFechaConsulta = new JTextField();
        tfMotivoConsulta = new JTextField();
        tfTratamientoConsulta = new JTextField();
        btnAgregarConsulta = new JButton("Agregar Consulta");
        pConsulta.add(new JLabel("Mascota:")); pConsulta.add(comboMascotasConsulta);
        pConsulta.add(new JLabel("Fecha (dd/mm/aaaa):")); pConsulta.add(tfFechaConsulta);
        pConsulta.add(new JLabel("Motivo:")); pConsulta.add(tfMotivoConsulta);
        pConsulta.add(new JLabel("Tratamiento:")); pConsulta.add(tfTratamientoConsulta);
        pConsulta.add(new JLabel("")); pConsulta.add(btnAgregarConsulta);
        tabs.add("Consultas", pConsulta);

        // Panel Reportes
        JPanel pReportes = new JPanel(new BorderLayout());
        taReportes = new JTextArea();
        taReportes.setEditable(false);
        btnActualizarReportes = new JButton("Actualizar Reportes");
        pReportes.add(new JScrollPane(taReportes), BorderLayout.CENTER);
        pReportes.add(btnActualizarReportes, BorderLayout.SOUTH);
        tabs.add("Reportes", pReportes);

        add(tabs, BorderLayout.CENTER);

        // Listeners
        btnAgregarDueno.addActionListener(e -> {
            String n = tfNombreDueno.getText().trim();
            String t = tfTelefonoDueno.getText().trim();
            String d = tfDireccionDueno.getText().trim();
            if (n.isEmpty() || t.isEmpty() || d.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos.");
                return;
            }
            controller.agregarDueno(n, t, d);
            actualizarCombos();
            tfNombreDueno.setText(""); tfTelefonoDueno.setText(""); tfDireccionDueno.setText("");
        });

        btnAgregarMascota.addActionListener(e -> {
            String n = tfNombreMascota.getText().trim();
            String e2 = tfEspecieMascota.getText().trim();
            String r = tfRazaMascota.getText().trim();
            String edStr = tfEdadMascota.getText().trim();
            Duenio dueno = (Duenio) comboDuenosMascota.getSelectedItem();
            if (n.isEmpty() || e2.isEmpty() || r.isEmpty() || edStr.isEmpty() || dueno == null) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos y seleccione dueño.");
                return;
            }
            int ed;
            try { ed = Integer.parseInt(edStr); if (ed < 0) throw new NumberFormatException(); }
            catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Edad inválida.");
                return;
            }
            controller.agregarMascota(n, e2, r, ed, dueno);
            actualizarCombos();
            tfNombreMascota.setText(""); tfEspecieMascota.setText(""); tfRazaMascota.setText(""); tfEdadMascota.setText("");
        });

        btnAgregarConsulta.addActionListener(e -> {
            Mascota m = (Mascota) comboMascotasConsulta.getSelectedItem();
            String f = tfFechaConsulta.getText().trim();
            String mo = tfMotivoConsulta.getText().trim();
            String tr = tfTratamientoConsulta.getText().trim();
            if (m == null || f.isEmpty() || mo.isEmpty() || tr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos y seleccione mascota.");
                return;
            }
            controller.agregarConsulta(f, mo, tr, m);
            tfFechaConsulta.setText(""); tfMotivoConsulta.setText(""); tfTratamientoConsulta.setText("");
        });

        btnActualizarReportes.addActionListener(e -> {
            StringBuilder sb = new StringBuilder();
            sb.append("Especie más atendida: ").append(controller.especieMasAtendida()).append("\n");
            sb.append("Mascota más atendida: ").append(controller.mascotaMasConsultada()).append("\n");
            taReportes.setText(sb.toString());
        });

        actualizarCombos();
    }

    private void actualizarCombos() {
        comboDuenosMascota.removeAllItems();
        comboMascotasConsulta.removeAllItems();
        for (Duenio d : controller.getDuenos()) {
            comboDuenosMascota.addItem(d);
            for (Mascota m : d.getMascotas()) {
                comboMascotasConsulta.addItem(m);
            }
        }
    }
}
