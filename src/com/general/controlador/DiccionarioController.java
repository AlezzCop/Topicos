/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.controlador;

/**
 *
 * @author kimye
 */

import com.general.modelo.Diccionario;
import com.general.modelo.DiccionarioDAO;
import com.general.vista.DiccionarioVista;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class DiccionarioController implements ActionListener {

    private DiccionarioVista vista;
    private DiccionarioDAO dao;

    public DiccionarioController(DiccionarioVista vista, DiccionarioDAO dao) {
        this.vista = vista;
        this.dao = dao;

        this.vista.btnInsertar.addActionListener(this);
        this.vista.btnActualizar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);

        cargarTabla();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnInsertar) insertar();
        if (e.getSource() == vista.btnActualizar) actualizar();
        if (e.getSource() == vista.btnEliminar) eliminar();
    }

    private void insertar() {
        try {
            Diccionario d = new Diccionario(
                vista.txtMnemonico.getText(),
                vista.txtIndicador.getText(),
                vista.txtDescripcion.getText(),
                vista.txtRangos.getText(),
                Integer.parseInt(vista.txtLongitud.getText())
            );

            if (dao.insertar(d)) {
                JOptionPane.showMessageDialog(null, "Guardado correctamente");
                cargarTabla();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(null, "Error al guardar");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Datos inválidos: " + ex.getMessage());
        }
    }

    private void actualizar() {

        try {
            Diccionario d = new Diccionario(
                vista.txtMnemonico.getText(),
                vista.txtIndicador.getText(),
                vista.txtDescripcion.getText(),
                vista.txtRangos.getText(),
                Integer.parseInt(vista.txtLongitud.getText())
            );

            if (dao.actualizar(d)) {
                JOptionPane.showMessageDialog(null, "Actualizado correctamente");
                cargarTabla();
                limpiarCampos();
            } else {
                JOptionPane.showMessageDialog(null, "Error al actualizar");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
    }

    private void eliminar() {

        String mnemonico = vista.txtMnemonico.getText();

        if (mnemonico.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingresa un MNEMONICO para eliminar");
            return;
        }

        if (dao.borrar(mnemonico)) {
            JOptionPane.showMessageDialog(null, "Eliminado correctamente");
            cargarTabla();
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(null, "Error al eliminar");
        }
    }

    private void limpiarCampos() {
        vista.txtMnemonico.setText("");
        vista.txtIndicador.setText("");
        vista.txtDescripcion.setText("");
        vista.txtRangos.setText("");
        vista.txtLongitud.setText("");
    }

    private void cargarTabla() {
        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("MNEMONICO");
        modelo.addColumn("INDICADOR");
        modelo.addColumn("DESCRIPCION");
        modelo.addColumn("RANGOS");
        modelo.addColumn("LONGITUD");

        for (Diccionario d : dao.obtenerTodos()) {
            modelo.addRow(new Object[]{
                d.getMnemonico(),
                d.getIndicador(),
                d.getDescripcion(),
                d.getRangos(),
                d.getLongitud()
            });
        }

        vista.tablaDiccionario.setModel(modelo);
    }
}
