/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.controlador;

/**
 *
 * @author kimye
 */
import com.general.modelo.Localidades;
import com.general.modelo.LocalidadesDAO;
import com.general.vista.LocalidadesVista;

import javax.swing.*;
import java.util.List;

public class LocalidadesController {

    private final LocalidadesVista view;
    private final LocalidadesDAO dao;

    public LocalidadesController(LocalidadesVista view, LocalidadesDAO dao) {
        this.view = view;
        this.dao = dao;
        initController();
    }

    private void initController() {
        view.btnInsertar.addActionListener(e -> insertarRegistro());
        view.btnActualizar.addActionListener(e -> actualizarRegistro());
        view.btnBorrar.addActionListener(e -> borrarRegistro());

        // carga inicial
        cargarRegistros();
    }

    private void cargarRegistros() {
        new SwingWorker<List<Localidades>, Void>() {
            @Override
            protected List<Localidades> doInBackground() throws Exception {
                return dao.obtenerTodos();
            }

            @Override
            protected void done() {
                try {
                    view.mostrarLocalidades(get());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al cargar registros: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void insertarRegistro() {
        Localidades l = view.getLocalidadFromForm();
         
        if (l == null) return;

        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return dao.insertar(l);
            }

            @Override
            protected void done() {
                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(view, "Registro insertado correctamente.");
                        view.limpiarCampos();
                        cargarRegistros();
                    } else {
                        JOptionPane.showMessageDialog(view, "No se pudo insertar el registro.", "Atención", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al insertar: " + ex.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void actualizarRegistro() {
    Localidades sel = view.getSelectedFromTable();
    if (sel == null) {
        JOptionPane.showMessageDialog(view,
                "Seleccione una fila en la tabla para actualizar.",
                "Atención",
                JOptionPane.WARNING_MESSAGE);
        return;
    }
    Localidades mod = view.getLocalidadFromForm();
    if (mod == null) return;

    new SwingWorker<Boolean, Void>() {
        @Override
        protected Boolean doInBackground() throws Exception {
            // usamos PK ORIGINAL en el WHERE, y los nuevos datos en el SET
            return dao.actualizar(
                    mod,
                    sel.getIDENTIDAD(),
                    sel.getIDMUNICIPIO(),
                    sel.getIDLOCALIDAD()
            );
        }

        @Override
        protected void done() {
            try {
                if (get()) {
                    JOptionPane.showMessageDialog(view, "Registro actualizado correctamente.");
                    view.limpiarCampos();
                    cargarRegistros();
                } else {
                    JOptionPane.showMessageDialog(view,
                            "No se actualizó el registro.",
                            "Atención",
                            JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view,
                        "Error al actualizar: " + ex.getMessage(),
                        "Error BD",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }.execute();
}


    private void borrarRegistro() {
        Localidades sel = view.getSelectedFromTable();
        if (sel == null) {
            JOptionPane.showMessageDialog(view, "Seleccione una fila en la tabla para borrar.");
            return;
        }

        int opt = JOptionPane.showConfirmDialog(view, "¿Desea eliminar el registro seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opt != JOptionPane.YES_OPTION) return;

        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return dao.borrar(sel.getIDENTIDAD(), sel.getIDMUNICIPIO(), sel.getIDLOCALIDAD());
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
