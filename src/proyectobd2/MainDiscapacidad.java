/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobd2;

/**
 *
 * @author kimye
 */
import com.general.controlador.DiscapacidadController;
import com.general.modelo.DiscapacidadDAO;
import com.general.vista.DiscapacidadVista;
import javax.swing.*;

public class MainDiscapacidad {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("GESTIÓN DE DISCAPACIDADES");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setSize(1250, 720);
            ventana.setLocationRelativeTo(null);

            DiscapacidadVista vista = new DiscapacidadVista();
            DiscapacidadDAO dao = new DiscapacidadDAO();
            new DiscapacidadController(vista, dao);

            ventana.add(vista);
            ventana.setVisible(true);
        });
    }
}
