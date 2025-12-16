/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobd2;

import com.general.controlador.EdadesController;
import com.general.modelo.EdadesDAO;
import com.general.vista.EdadesVista;

/**
 *
 * @author kimye
 */

public class MainEdades {
    public static void main (String []args){
        EdadesVista v = new EdadesVista();
        EdadesDAO dao = new EdadesDAO();
        EdadesController c = new EdadesController(v, dao);
        v.setVisible(true);

    }
}
