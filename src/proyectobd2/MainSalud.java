/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobd2;

/**
 *
 * @author kimye
 */
import com.general.controlador.SaludController;
import com.general.modelo.SaludDAO;
import com.general.vista.SaludVista;

import javax.swing.*;

public class MainSalud {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SaludVista vista = new SaludVista();
            SaludDAO dao = new SaludDAO();
            new SaludController(vista, dao);
            vista.setVisible(true);
        });
    }
}

