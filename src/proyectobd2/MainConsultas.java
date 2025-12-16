/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyectobd2;

import javax.swing.*;
import java.awt.*;

import com.general.vista.ConsultaVista;
import com.general.controlador.ConsultaController;
import com.general.modelo.ConsultaDAO;

public class MainConsultas {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // Crear un JFrame solo como contenedor temporal para pruebas
            JFrame ventana = new JFrame("CONSULTAS SQL - TEST");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setSize(1100, 700);
            ventana.setLocationRelativeTo(null);

            // Crear vista (ahora es JPanel)
            ConsultaVista vista = new ConsultaVista();

            // Crear DAO y Controller
            ConsultaDAO dao = new ConsultaDAO();
            new ConsultaController(vista, dao);

            // Agregar el panel al JFrame
            ventana.setLayout(new BorderLayout());
            ventana.add(vista, BorderLayout.CENTER);

            ventana.setVisible(true);
        });
    }
}
