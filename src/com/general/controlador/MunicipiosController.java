/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.controlador;

/**
 *
 * @author kimye
 */
import com.general.modelo.Municipio;
import com.general.modelo.MunicipiosDAO;
import com.general.vista.MunicipiosVista;

import javax.swing.*;
import java.util.List;

public class MunicipiosController {

    private final MunicipiosVista view;
    private final MunicipiosDAO dao;

    public MunicipiosController(MunicipiosVista view, MunicipiosDAO dao) {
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
        
        new SwingWorker<List<Municipio>, Void>() {
            @Override
            protected List<Municipio> doInBackground() throws Exception {
                return dao.obtenerTodos();
            }

            @Override
            protected void done() {
                try {
                    List<Municipio> lista = get();
                    view.mostrarMunicipios(lista);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al cargar municipios: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                } finally {
                    
                }
            }
        }.execute();
    }

    private void insertarRegistro() {
        Municipio m = view.getMunicipioFromForm();
        if (m == null) return;

        new SwingWorker<Boolean, Void>() {
            @Override protected Boolean doInBackground() throws Exception { return dao.insertar(m); }

            @Override protected void done() {
                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(view, "Municipio insertado correctamente.");
                        view.limpiarCampos();
                        cargarRegistros();
                    } else {
                        JOptionPane.showMessageDialog(view, "No se insertó el municipio.", "Atención", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al insertar: " + ex.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void actualizarRegistro() {

    if (view.identidadOriginal == -1 || view.idMunicipioOriginal == -1) {
        JOptionPane.showMessageDialog(view, 
            "Selecciona primero un municipio de la tabla.");
        return;
    }

    Municipio modificado = view.getMunicipioConPKOriginal();
    if (modificado == null) return;

    new SwingWorker<Boolean, Void>() {
        @Override
        protected Boolean doInBackground() throws Exception {
            return dao.actualizarConPK(modificado, 
                    view.identidadOriginal, 
                    view.idMunicipioOriginal);
        }

        @Override
        protected void done() {
            try {
                if (get()) {
                    JOptionPane.showMessageDialog(view, "Municipio actualizado.");
                    view.limpiarCampos();
                    cargarRegistros();

                    // Actualizamos PK original con los nuevos valores
                    view.identidadOriginal = modificado.getIDENTIDAD();
                    view.idMunicipioOriginal = modificado.getIDMUNICIPIO();

                } else {
                    JOptionPane.showMessageDialog(view, 
                        "No se pudo actualizar el municipio.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(view, 
                    "Error al actualizar: " + ex.getMessage());
            }
        }
    }.execute();
}


    private void borrarRegistro() {
        Municipio seleccionado = view.getSelectedFromTable();
        if (seleccionado == null) {
            JOptionPane.showMessageDialog(view, "Seleccione una fila para borrar.");
            return;
        }

        int opt = JOptionPane.showConfirmDialog(view, "¿Desea eliminar el registro seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opt != JOptionPane.YES_OPTION) return;

        new SwingWorker<Boolean, Void>() {
            @Override protected Boolean doInBackground() throws Exception {
                return dao.borrar(seleccionado.getIDENTIDAD(), seleccionado.getIDMUNICIPIO());
            }

            @Override protected void done() {
                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(view, "Municipio eliminado.");
                        cargarRegistros();
                    } else {
                        JOptionPane.showMessageDialog(view, "No se eliminó el municipio.", "Atención", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al eliminar: " + ex.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }
}

