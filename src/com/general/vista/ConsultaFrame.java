/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.vista;

/**
 *
 * @author alexv
 */
import javax.swing.*;
import com.general.modelo.ConsultaDAO;
import com.general.controlador.ConsultaController;

public class ConsultaFrame extends JFrame {

    private final ConsultaVista panelConsultas;

    public ConsultaFrame() {
        setTitle("INEGI - Consultas SQL");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Menú de navegación
        setJMenuBar(MenuGenerator.createMenuBar(this));

        // JPanel original
        panelConsultas = new ConsultaVista();

        // Conectar controlador
        ConsultaDAO dao = new ConsultaDAO();
        new ConsultaController(panelConsultas, dao);

        setContentPane(panelConsultas);

        pack();
        setLocationRelativeTo(null);
    }

    // Getter opcional, por si luego haces un controlador
    public ConsultaVista getPanelConsultas() {
        return panelConsultas;
    }
}
