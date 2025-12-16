/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobd2;

import com.general.modelo.DiccionarioDAO;
import com.general.vista.DiccionarioVista;
import com.general.controlador.DiccionarioController;

import javax.swing.*;

public class MainDiccionario {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("INEGI - Diccionario");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(950, 600);
            frame.setLocationRelativeTo(null);

            DiccionarioVista vista = new DiccionarioVista();
            DiccionarioDAO dao = new DiccionarioDAO();
            new DiccionarioController(vista, dao);

            frame.setContentPane(vista);
            frame.setVisible(true);
        });
    }
}

