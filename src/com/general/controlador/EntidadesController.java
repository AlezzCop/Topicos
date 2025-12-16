/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.controlador;

/**
 *
 * @author kimye
 */
import com.general.modelo.Entidades;
import com.general.modelo.EntidadesDAO;
import com.general.vista.EntidadesVista;

import javax.swing.*;
import java.util.List;
public class EntidadesController {
    private final EntidadesVista view;
    private final EntidadesDAO dao;

    public EntidadesController(EntidadesVista view, EntidadesDAO dao) {
        this.view = view;
        this.dao = dao;
        initController();
    }

    private void initController() {
        view.btnInsertar.addActionListener(e -> insertarRegistro());
        view.btnActualizar.addActionListener(e -> actualizarRegistro());
        view.btnBorrar.addActionListener(e -> borrarRegistro());

        // Cargar inicialmente
        cargarRegistros();
    }

    private void cargarRegistros() {
        new SwingWorker<List<Entidades>, Void>() {
            @Override
            protected List<Entidades> doInBackground() throws Exception {
                return dao.obtenerTodos();
            }

            @Override
            protected void done() {
                try {
                    List<Entidades> lista = get();
                    view.mostrarEntidades(lista);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al cargar registros: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                } finally {
                }
            }
        }.execute();
    }

    private void insertarRegistro() {
        Entidades e = view.getEntidadesFromForm();
        if (e == null) return; 

        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return dao.insertar(e);
            }

            @Override
            protected void done() {
                try {
                    boolean ok = get();
                    if (ok) {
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
    if (view.identidadOriginal == -1) {
        JOptionPane.showMessageDialog(view,
                "Selecciona una fila en la tabla antes de actualizar.",
                "Aviso", JOptionPane.WARNING_MESSAGE);
        return;
    }

    // Datos modificados desde el formulario (incluye nueva IDENTIDAD)
    Entidades modificado = view.getEntidadesFromForm();
    if (modificado == null) return;

    int identidadOriginal = view.identidadOriginal;

    new SwingWorker<Boolean, Void>() {
        @Override
        protected Boolean doInBackground() throws Exception {
            return dao.actualizar(modificado, identidadOriginal);
        }

        @Override
        protected void done() {
            try {
                boolean ok = get();
                if (ok) {
                    JOptionPane.showMessageDialog(view, "Registro actualizado.");
                    view.limpiarCampos();
                    cargarRegistros();
                } else {
                    JOptionPane.showMessageDialog(view, "No se actualizó el registro.",
                            "Atención", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view,
                        "Error al actualizar: " + ex.getMessage(),
                        "Error BD", JOptionPane.ERROR_MESSAGE);
            }
        }
    }.execute();
}


    private void borrarRegistro() {
        Entidades seleccionado = view.getSelectedFromTable();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(view, "Seleccione una fila en la tabla para borrar.");
            return;
        }

        int opt = JOptionPane.showConfirmDialog(view, "¿Desea eliminar el registro seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opt != JOptionPane.YES_OPTION) return;

        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return dao.borrar(seleccionado.getIDENTIDAD());
            }

            @Override
            protected void done() {
                try {
                    boolean ok = get();
                    if (ok) {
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

