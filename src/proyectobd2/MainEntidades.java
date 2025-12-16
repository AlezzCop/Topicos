/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobd2;

/**
 *
 * @author kimye
 */
import com.general.controlador.EntidadesController;
import com.general.modelo.EntidadesDAO;
import com.general.vista.EntidadesVista;

import javax.swing.SwingUtilities;
public class MainEntidades {
  public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EntidadesVista vista = new EntidadesVista();
            EntidadesDAO dao = new EntidadesDAO();
            new EntidadesController(vista, dao);
            vista.setVisible(true);
        });
    }
}
