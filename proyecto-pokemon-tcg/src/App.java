import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import javax.swing.SwingUtilities;
import vista.VistaConsola;
import vista.VistaGUI;
import vista.VistaJuego;

public class App {
    public static void main(String[] args) {
        System.out.println("Selecciona el modo de juego:");
        System.out.println("1. Consola");
        System.out.println("2. Interfaz Grafica (GUI)");

        int modo = leerModo();

        if (modo == 1) {
            VistaJuego vista = new VistaConsola();
            vista.iniciar();
        } else {
            SwingUtilities.invokeLater(new Runnable() {
                @Override
                public void run() {
                    VistaJuego vista = new VistaGUI();
                    vista.iniciar();
                }
            });
        }
    }

    private static int leerModo() {
        BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));
        while (true) {
            System.out.print("> ");
            String entrada = leerLinea(lector);
            if ("1".equals(entrada) || "consola".equalsIgnoreCase(entrada)) {
                return 1;
            }
            if ("2".equals(entrada) || "gui".equalsIgnoreCase(entrada)) {
                return 2;
            }
            System.out.println("Opcion invalida. Escribe 1 para Consola o 2 para GUI.");
        }
    }

    private static String leerLinea(BufferedReader lector) {
        if (System.console() != null) {
            String linea = System.console().readLine();
            return linea == null ? "" : linea.trim();
        }
        try {
            String linea = lector.readLine();
            return linea == null ? "" : linea.trim();
        } catch (IOException e) {
            return "";
        }
    }
}