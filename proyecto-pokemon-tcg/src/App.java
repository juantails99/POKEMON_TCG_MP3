import controlador.ControladorPartida;
import vista.Gui;
import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new Gui(new ControladorPartida()).setVisible(true));
    }
}