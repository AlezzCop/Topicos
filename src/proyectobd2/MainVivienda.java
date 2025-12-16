/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobd2;

/**
 *
 * @author kimye
 */
import com.general.controlador.ViviendaController;
import com.general.modelo.ViviendaDAO;
import com.general.vista.ViviendaVista;

import javax.swing.*;
public class MainVivienda {
    public static void main (String [] args){
        SwingUtilities.invokeLater(() -> {
            ViviendaVista vista = new ViviendaVista();
            ViviendaDAO dao = new ViviendaDAO();
            new ViviendaController(vista, dao);
            vista.setVisible(true);
   });
    }
}
