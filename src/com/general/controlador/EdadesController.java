/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.controlador;

/**
 *
 * @author kimye
 */
import com.general.modelo.Edades;
import com.general.modelo.EdadesDAO;
import com.general.vista.EdadesVista;

import javax.swing.*;

public class EdadesController {
    private final EdadesVista view;
    private final EdadesDAO dao;

    public EdadesController(EdadesVista view, EdadesDAO dao) {
        this.view = view;
        this.dao = dao;
        initController();
        cargarTabla(); // carga inicial
    }

    private void initController(){
        view.btnInsertar.addActionListener(e -> insertarRegistro());
        view.btnActualizar.addActionListener(e -> actualizarRegistro());
        view.btnBorrar.addActionListener(e -> borrarRegistro());
    }

    private void cargarTabla(){
        new SwingWorker<java.util.List<Edades>, Void>() {
            @Override protected java.util.List<Edades> doInBackground() throws Exception {
                return dao.obtenerTodos();
            }
            @Override protected void done() {
                try {
                    view.mostrarEdades(get());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al cargar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void insertarRegistro(){
        Edades e = view.getEdadesFromForm();
        if (e == null) return;
        new SwingWorker<Boolean, Void>() {
            @Override protected Boolean doInBackground() throws Exception {
                return dao.insertar(e);
            }
            @Override protected void done() {
                try {
                    boolean ok = get();
                    if (ok) {
                        JOptionPane.showMessageDialog(view, "Registro insertado.");
                        view.limpiarCampos();
                        cargarTabla();
                    } else {
                        JOptionPane.showMessageDialog(view, "No se insertó el registro.", "Atención", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error insertando: " + ex.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void actualizarRegistro(){
        Edades seleccionado = view.getSelectedFromTable();
        if (seleccionado == null) { JOptionPane.showMessageDialog(view, "Seleccione fila para actualizar."); return; }

        Edades mod = view.getEdadesFromForm();
        if (mod == null) return;

        // mantener clave compuesta (ENTIDAD,MUN,LOC) en caso de edición
        mod.setENTIDAD(seleccionado.getENTIDAD());
        mod.setMUN(seleccionado.getMUN());
        mod.setLOC(seleccionado.getLOC());

        new SwingWorker<Boolean, Void>() {
            @Override protected Boolean doInBackground() throws Exception { return dao.actualizar(mod); }
            @Override protected void done() {
                try {
                    boolean ok = get();
                    if (ok) {
                        JOptionPane.showMessageDialog(view, "Registro actualizado.");
                        view.limpiarCampos();
                        cargarTabla();
                    } else {
                        JOptionPane.showMessageDialog(view, "No se actualizó.", "Atención", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error actualizando: " + ex.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void borrarRegistro(){
        Edades seleccionado = view.getSelectedFromTable();
        if (seleccionado == null) { JOptionPane.showMessageDialog(view, "Seleccione fila para borrar."); return; }
        int opt = JOptionPane.showConfirmDialog(view, "¿Eliminar registro seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opt != JOptionPane.YES_OPTION) return;

        new SwingWorker<Boolean, Void>() {
            @Override protected Boolean doInBackground() throws Exception {
                return dao.borrar(seleccionado.getENTIDAD(), seleccionado.getMUN(), seleccionado.getLOC());
            }
            @Override protected void done() {
                try {
                    boolean ok = get();
                    if (ok) {
                        JOptionPane.showMessageDialog(view, "Registro eliminado.");
                        cargarTabla();
                    } else {
                        JOptionPane.showMessageDialog(view, "No se eliminó.", "Atención", JOptionPane.WARNING_MESSAGE);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(view, "Error al eliminar: " + ex.getMessage(), "Error BD", JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }
}
