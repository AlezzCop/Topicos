/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.controlador;

/**
 *
 * @author kimye
 */
import com.general.modelo.Salud;
import com.general.modelo.SaludDAO;
import com.general.vista.SaludVista;
import javax.swing.*;
import java.util.List;

public class SaludController {

    private final SaludVista view;
    private final SaludDAO dao;

    public SaludController(SaludVista view, SaludDAO dao) {
        this.view = view;
        this.dao = dao;
        initController();
    }

    private void initController() {
        view.btnInsertar.addActionListener(e -> insertarRegistro());
        view.btnActualizar.addActionListener(e -> actualizarRegistro());
        view.btnBorrar.addActionListener(e -> borrarRegistro());

        // cargar inicialmente
        cargarRegistros();
    }

    private void cargarRegistros() {
        new SwingWorker<List<Salud>, Void>() {
            @Override
            protected List<Salud> doInBackground() throws Exception {
                return dao.obtenerTodos();
            }
            @Override
            protected void done() {
                try {
                    List<Salud> lista = get();
                    view.mostrarSaluds(lista);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al cargar registros: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                } finally {
                 
                }
            }
        }.execute();
    }

    private void insertarRegistro() {
        Salud s = view.getSaludFromForm();
        if (s == null) return;

        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return dao.insertar(s);
            }
            @Override
            protected void done() {
                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(view, "Registro insertado correctamente.");
                        view.limpiarCampos();
                        cargarRegistros();
                    } else {
                        JOptionPane.showMessageDialog(view, "No se insertó el registro.", "Atención", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al insertar: " + ex.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void actualizarRegistro() {
        Salud seleccionado = view.getSelectedFromTable();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(view, "Seleccione una fila en la tabla para actualizar.");
            return;
        }

        Salud modificado = view.getSaludFromForm();
        if (modificado == null) return;

        // asegurar clave compuesta (no permitimos cambiar clave desde formulario)
        modificado.setENTIDAD(seleccionado.getENTIDAD());
        modificado.setMUN(seleccionado.getMUN());
        modificado.setLOC(seleccionado.getLOC());

        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return dao.actualizar(modificado);
            }
            @Override
            protected void done() {
                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(view, "Registro actualizado.");
                        view.limpiarCampos();
                        cargarRegistros();
                    } else {
                        JOptionPane.showMessageDialog(view, "No se actualizó el registro.", "Atención", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al actualizar: " + ex.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void borrarRegistro() {
        Salud seleccionado = view.getSelectedFromTable();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(view, "Seleccione una fila en la tabla para borrar.");
            return;
        }

        int opt = JOptionPane.showConfirmDialog(view, "¿Desea eliminar el registro seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opt != JOptionPane.YES_OPTION) return;

        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return dao.borrar(seleccionado.getENTIDAD(), seleccionado.getMUN(), seleccionado.getLOC());
            }
            @Override
            protected void done() {
                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(view, "Registro eliminado.");
                        cargarRegistros();
                    } else {
                        JOptionPane.showMessageDialog(view, "No se eliminó el registro.", "Atención", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al eliminar: " + ex.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }
}

