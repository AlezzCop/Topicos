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
import com.general.modelo.DiscapacidadDAO;
import com.general.controlador.DiscapacidadController;

public class DiscapacidadFrame extends JFrame {

    private DiscapacidadVista panelVista;

    public DiscapacidadFrame() {
        setTitle("INEGI - Discapacidad");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(1200, 700); // ajusta si quieres
        setLocationRelativeTo(null);
        setLayout(new java.awt.BorderLayout());

        // JPanel original
        panelVista = new DiscapacidadVista();

        // Conectar controlador
        DiscapacidadDAO dao = new DiscapacidadDAO();
        new DiscapacidadController(panelVista, dao);

        add(panelVista, java.awt.BorderLayout.CENTER);

        // Menú de navegación
        setJMenuBar(MenuGenerator.createMenuBar(this));
    }

    public DiscapacidadVista getPanelVista() {
        return panelVista;
    }
}
