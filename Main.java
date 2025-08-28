import javax.swing.SwingUtilities;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ClinicaController controller = new ClinicaController();
            new ClinicaGUI(controller).setVisible(true);
        });
    }
}
