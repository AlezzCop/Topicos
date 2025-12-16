/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobd2;

import com.general.controlador.LenguasController;
import com.general.modelo.LenguasDAO;
import com.general.vista.LenguasVista;
import javax.swing.SwingUtilities;

/**
 *
 * @author kimye
 */
public class MainLenguas {
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> {
            LenguasVista v = new LenguasVista();
            LenguasDAO dao = new LenguasDAO();
            new LenguasController(v, dao);
            v.setVisible(true);
        });
    }
}
