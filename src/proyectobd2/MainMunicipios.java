/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobd2;

/**
 *
 * @author kimye
 */
import com.general.controlador.MunicipiosController;
import com.general.modelo.MunicipiosDAO;
import com.general.vista.MunicipiosVista;

import javax.swing.SwingUtilities;

public class MainMunicipios {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MunicipiosVista view = new MunicipiosVista();
            MunicipiosDAO dao = new MunicipiosDAO();
            new MunicipiosController(view, dao);
            view.setVisible(true);
        });
    }
}

