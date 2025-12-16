/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.controlador;

/**
 *
 * @author kimye
 */
import com.general.modelo.Discapacidad;
import com.general.modelo.DiscapacidadDAO;
import com.general.vista.DiscapacidadVista;

import javax.swing.*;
import java.util.List;

    public class DiscapacidadController {

    private final DiscapacidadVista view;
    private final DiscapacidadDAO dao;

    public DiscapacidadController(DiscapacidadVista view, DiscapacidadDAO dao) {
        this.view = view;
        this.dao = dao;

        initController();
        cargarTabla(); // Cargar al inicio
    }

    private void initController() {
        view.btnInsertar.addActionListener(e -> insertarRegistro());
        view.btnActualizar.addActionListener(e -> actualizarRegistro());
        view.btnBorrar.addActionListener(e -> borrarRegistro());
    }

    private void cargarTabla() {
        view.mostrarDiscapacidades(dao.obtenerTodos());
    }

    private void insertarRegistro() {
        Discapacidad d = view.getDiscapacidadesFromForm();
        if (d == null) return;

        new SwingWorker<Boolean, Void>() {
            @Override protected Boolean doInBackground() throws Exception {
                return dao.insertar(d);
            }

            @Override protected void done() {
                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(view, "Registro insertado correctamente.");
                        view.limpiarCampos();
                        cargarTabla();
                    } else {
                        JOptionPane.showMessageDialog(view, "No se pudo insertar el registro.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al insertar: " + ex.getMessage());
                }
            }
        }.execute();
    }

    private void actualizarRegistro() {
        Discapacidad seleccionado = view.getSelectedFromTable();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(view, "Seleccione un registro.");
            return;
        }

        Discapacidad modificado = view.getDiscapacidadesFromForm();
        if (modificado == null) return;

        // mantener la clave primaria
        modificado.setENTIDAD(seleccionado.getENTIDAD());
        modificado.setMUN(seleccionado.getMUN());
        modificado.setLOC(seleccionado.getLOC());

        new SwingWorker<Boolean, Void>() {
            @Override protected Boolean doInBackground() throws Exception {
                return dao.actualizar(modificado);
            }

            @Override protected void done() {
                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(view, "Registro actualizado.");
                        view.limpiarCampos();
                        cargarTabla();
                    } else {
                        JOptionPane.showMessageDialog(view, "No se pudo actualizar.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al actualizar: " + ex.getMessage());
                }
            }
        }.execute();
    }

    private void borrarRegistro() {
        Discapacidad seleccionado = view.getSelectedFromTable();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(view, "Seleccione un registro para borrar.");
            return;
        }

        int opt = JOptionPane.showConfirmDialog(
                view,
                "¿Deseas eliminar este registro?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (opt != JOptionPane.YES_OPTION) return;

        new SwingWorker<Boolean, Void>() {
            @Override protected Boolean doInBackground() throws Exception {
                return dao.borrar(seleccionado.getENTIDAD(), seleccionado.getMUN(), seleccionado.getLOC());
            }

            @Override protected void done() {
                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(view, "Registro eliminado.");
                        cargarTabla();
                    } else {
                        JOptionPane.showMessageDialog(view, "No se pudo eliminar.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al borrar: " + ex.getMessage());
                }
            }
        }.execute();
    }
}
