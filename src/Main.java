import interfaz.VentanaPrincipal;
import javax.swing.SwingUtilities;

// Clase principal: punto de entrada de la aplicacion EcoRecicla.
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                VentanaPrincipal ventana = new VentanaPrincipal();
                ventana.setVisible(true);
            }
        });
    }
}
