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

public class MenuGenerator {

    public static JMenuBar createMenuBar(JFrame currentFrame) {
        JMenuBar menuBar = new JMenuBar();

        JMenu menu = new JMenu("Navegación");

        menu.add(createItem("Analfabetismo", currentFrame, AnalfabetismoFrame::new));
        menu.add(createItem("Diccionario",    currentFrame, DiccionarioFrame::new));
        menu.add(createItem("Discapacidad",   currentFrame, DiscapacidadFrame::new));
        menu.add(createItem("Edades",         currentFrame, EdadesVista::new));
        menu.add(createItem("Entidades",      currentFrame, EntidadesVista::new));
        menu.add(createItem("Lenguas",        currentFrame, LenguasVista::new));
        menu.add(createItem("Localidades",    currentFrame, LocalidadesVista::new));
        menu.add(createItem("Municipios",     currentFrame, MunicipiosVista::new));
        menu.add(createItem("Salud",          currentFrame, SaludVista::new));
        menu.add(createItem("Vivienda",       currentFrame, ViviendaVista::new));
        menu.add(createItem("Consultas SQL",  currentFrame, ConsultaFrame::new));

        menuBar.add(menu);
        return menuBar;
    }

    private static JMenuItem createItem(
        String title,
        JFrame currentFrame,
        java.util.function.Supplier<?> frameSupplier) {

    JMenuItem item = new JMenuItem(title);
    item.addActionListener(e -> {
        try {
            Object win = frameSupplier.get();

            if (win instanceof JFrame nextFrame) {
                nextFrame.setVisible(true);
                nextFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);

                if (nextFrame.getJMenuBar() == null) {
                    nextFrame.setJMenuBar(createMenuBar(nextFrame));
                }

            } else if (win instanceof JDialog dlg) {
                dlg.setLocationRelativeTo(currentFrame);
                dlg.setModal(false);
                dlg.setVisible(true);
            }

            currentFrame.dispose();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(currentFrame,
                    "Error al abrir el formulario: " + ex.getMessage());
        }
    });
    return item;
}

}


