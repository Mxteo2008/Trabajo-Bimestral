package principal;
// SERVIO DAVID VALVERDE LOPEZ, MATEO SEBASTIAN JIMENEZ ESPARZA
import vista.VentanaPrincipal;

public class Ejecutor {
    public static void main(String[] args) {
        VentanaPrincipal ventana = new VentanaPrincipal();
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}