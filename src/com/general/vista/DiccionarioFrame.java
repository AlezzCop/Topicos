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
import com.general.modelo.DiccionarioDAO;
import com.general.controlador.DiccionarioController;

public class DiccionarioFrame extends JFrame {

    private DiccionarioVista panel;

    public DiccionarioFrame() {
        setTitle("Diccionario de datos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Crear el panel original
        panel = new DiccionarioVista();
        
        // Conectar controlador
        DiccionarioDAO dao = new DiccionarioDAO();
        new DiccionarioController(panel, dao);

        // Poner el panel como contenido
        setContentPane(panel);

        // Agregar el menú de navegación
        setJMenuBar(MenuGenerator.createMenuBar(this));

        pack();
        setLocationRelativeTo(null);
    }

    // Getters para que el controlador pueda acceder al panel si lo necesita
    public DiccionarioVista getPanel() {
        return panel;
    }
}

