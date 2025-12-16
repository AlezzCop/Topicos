/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectobd2;

/**
 *
 * @author kimye
 */
import com.general.modelo.AnalfabetismoDAO;
import com.general.vista.AnalfabetismoVista;
import com.general.controlador.AnalfabetismoController;
import javax.swing.SwingUtilities;

public class MainAnalfabetismo {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            
            AnalfabetismoVista vista = new AnalfabetismoVista();
            AnalfabetismoDAO dao = new AnalfabetismoDAO();
            AnalfabetismoController controller = new AnalfabetismoController(vista, dao);

            // Crear ventana contenedora
            javax.swing.JFrame frame = new javax.swing.JFrame("Analfabetismo");
            frame.setDefaultCloseOperation(javax.swing.JFrame.EXIT_ON_CLOSE);

            frame.setContentPane(vista);  
            frame.pack();                 
            frame.setLocationRelativeTo(null); 
            frame.setVisible(true);
        });
    }
}
