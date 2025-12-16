/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobd2;

/**
 *
 * @author kimye
 */
import com.general.vista.LocalidadesVista;
import com.general.controlador.LocalidadesController;
import com.general.modelo.LocalidadesDAO;
public class MainLocalidades {
    public static void main(String[] args) {
        LocalidadesVista v = new LocalidadesVista();
        LocalidadesDAO dao = new LocalidadesDAO();
        new LocalidadesController(v, dao);
        v.setVisible(true);
    }
}

