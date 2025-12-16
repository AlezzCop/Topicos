/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.controlador;

/**
 *
 * @author kimye
 */
import com.general.modelo.Analfabetismo;
import com.general.modelo.AnalfabetismoDAO;
import com.general.vista.AnalfabetismoVista;

import javax.swing.*;
import java.util.List;

public class AnalfabetismoController {

    private final AnalfabetismoVista view;
    private final AnalfabetismoDAO dao;

    public AnalfabetismoController(AnalfabetismoVista view, AnalfabetismoDAO dao) {
        this.view = view;
        this.dao = dao;
        initController();
    }

    private void initController() {
        view.btnInsertar.addActionListener(e -> insertarRegistro());
        view.btnActualizar.addActionListener(e -> actualizarRegistro());
        view.btnBorrar.addActionListener(e -> borrarRegistro());

        cargarRegistros(); // carga inicial
    }

    /** CARGAR TABLA */
    private void cargarRegistros() {
        new SwingWorker<List<Analfabetismo>, Void>() {
            @Override
            protected List<Analfabetismo> doInBackground() throws Exception {
                return dao.obtenerTodos();
            }

            @Override
            protected void done() {
                try {
                    view.mostrarAnalfabetismos(get());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view,
                            "Error al cargar registros: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    //INSERTAR
    private void insertarRegistro() {
        Analfabetismo a = view.getAnalfabetismoFromForm();
        if (a == null) return;

        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return dao.insertar(a);
            }

            @Override
            protected void done() {
                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(view, "Registro insertado.");
                        view.limpiarCampos();
                        cargarRegistros(); // refresca tabla automático
                    } else {
                        JOptionPane.showMessageDialog(view,
                                "No se insertó el registro.",
                                "Aviso", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view,
                            "Error al insertar: " + ex.getMessage(),
                            "Error BD", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    //ACTUALIZAR
    private void actualizarRegistro() {
        Analfabetismo sel = view.getSelectedFromTable();
        if (sel == null) {
            JOptionPane.showMessageDialog(view, "Seleccione una fila.");
            return;
        }

        Analfabetismo nuevo = view.getAnalfabetismoFromForm();
        if (nuevo == null) return;

        
        nuevo.setENTIDAD(sel.getENTIDAD());
        nuevo.setMUN(sel.getMUN());
        nuevo.setLOC(sel.getLOC());

        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return dao.actualizar(nuevo);
            }

            @Override
            protected void done() {
                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(view, "Registro actualizado.");
                        view.limpiarCampos();
                        cargarRegistros(); // refresco automático
                    } else {
                        JOptionPane.showMessageDialog(view,
                                "No se pudo actualizar.",
                                "Aviso", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view,
                            "Error al actualizar: " + ex.getMessage(),
                            "Error BD", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    //DELETE
    private void borrarRegistro() {
        Analfabetismo sel = view.getSelectedFromTable();
        if (sel == null) {
            JOptionPane.showMessageDialog(view, "Seleccione una fila.");
            return;
        }

        int opt = JOptionPane.showConfirmDialog(view,
                "¿Eliminar el registro?",
                "Confirmar", JOptionPane.YES_NO_OPTION);

        if (opt != JOptionPane.YES_OPTION) return;

        new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return dao.borrar(sel.getENTIDAD(), sel.getMUN(), sel.getLOC());
            }

            @Override
            protected void done() {
                try {
                    if (get()) {
                        JOptionPane.showMessageDialog(view, "Registro eliminado.");
                        cargarRegistros(); // refrescar tabla
                    } else {
                        JOptionPane.showMessageDialog(view,
                                "No se eliminó.",
                                "Aviso", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view,
                            "Error al borrar: " + ex.getMessage(),
                            "Error BD", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }
}
