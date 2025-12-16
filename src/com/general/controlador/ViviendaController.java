/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.controlador;

/**
 *
 * @author kimye
 */
import com.general.modelo.Vivienda;
import com.general.modelo.ViviendaDAO;
import com.general.vista.ViviendaVista;
import javax.swing.*;
import java.util.List;

public class ViviendaController {

    private final ViviendaVista view;
    private final ViviendaDAO dao;

    public ViviendaController(ViviendaVista view, ViviendaDAO dao) {
        this.view = view;
        this.dao = dao;
        initController();
    }

    private void initController() {
        view.btnInsertar.addActionListener(e -> insertarRegistro());
        view.btnActualizar.addActionListener(e -> actualizarRegistro());
        view.btnBorrar.addActionListener(e -> borrarRegistro());

        // Carga inicial
        cargarRegistros();
    }

    private void cargarRegistros() {
        new SwingWorker<List<Vivienda>, Void>() {
            @Override
            protected List<Vivienda> doInBackground() throws Exception {
                return dao.obtenerTodos();
            }
            @Override
            protected void done() {
                try {
                    List<Vivienda> lista = get();
                    view.mostrarViviendas(lista);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al cargar registros: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                } finally {
                }
            }
        }.execute();
    }

    private void insertarRegistro() {
        Vivienda v = view.getViviendaFromForm();
        if (v == null) return;

        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return dao.insertar(v);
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
        Vivienda seleccionado = view.getSelectedFromTable();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(view, "Seleccione una fila en la tabla para actualizar.");
            return;
        }

        Vivienda modificado = view.getViviendaFromForm();
        if (modificado == null) return;

        // asegurar clave compuesta (ENTIDAD,MUN,LOC) permanezca de la fila seleccionada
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
                        JOptionPane.showMessageDialog(view, "Registro actualizado correctamente.");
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
        Vivienda seleccionado = view.getSelectedFromTable();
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

