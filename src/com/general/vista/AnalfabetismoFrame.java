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
import com.general.modelo.AnalfabetismoDAO;
import com.general.controlador.AnalfabetismoController;

public class AnalfabetismoFrame extends JFrame {

    private AnalfabetismoVista panelVista;

    public AnalfabetismoFrame() {
        setTitle("Analfabetismo");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // pantalla completa

        // Crear el panel existente
        panelVista = new AnalfabetismoVista();
        
        // Conectar con el controlador
        AnalfabetismoDAO dao = new AnalfabetismoDAO();
        new AnalfabetismoController(panelVista, dao);
        
        setContentPane(panelVista);

        // Menú
        setJMenuBar(MenuGenerator.createMenuBar(this));

        pack();
        setLocationRelativeTo(null);
    }

    public AnalfabetismoVista getPanelVista() {
        return panelVista;
    }
}

