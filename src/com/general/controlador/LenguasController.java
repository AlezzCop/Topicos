/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.controlador;

/**
 *
 * @author kimye
 */
import com.general.modelo.Lenguas;
import com.general.modelo.LenguasDAO;
import com.general.vista.LenguasVista;

import javax.swing.*;
import java.util.List;

public class LenguasController {

    private final LenguasVista view;
    private final LenguasDAO dao;

    public LenguasController(LenguasVista view, LenguasDAO dao){
        this.view = view;
        this.dao = dao;
        initController();
    }

    private void initController(){
        view.btnInsertar.addActionListener(e -> insertarRegistro());
        view.btnActualizar.addActionListener(e -> actualizarRegistro());
        view.btnBorrar.addActionListener(e -> borrarRegistro());

        cargarRegistros(); // carga inicial
    }

    private void cargarRegistros(){
        new SwingWorker<List<Lenguas>,Void>(){
            @Override protected List<Lenguas> doInBackground() throws Exception {
                return dao.obtenerTodos();
            }
            @Override protected void done(){
                try{
                    view.mostrarLenguas(get());
                } catch(Exception ex){
                    JOptionPane.showMessageDialog(view,"Error cargando: " + ex.getMessage(),"Error",JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void insertarRegistro(){
        Lenguas l = view.getLenguasFromForm();
        if(l==null) return;

        new SwingWorker<Boolean,Void>(){
            @Override protected Boolean doInBackground() throws Exception { return dao.insertar(l); }
            @Override protected void done(){
                try{
                    if(get()){
                        JOptionPane.showMessageDialog(view,"Insertado correctamente.");
                        view.limpiarCampos();
                        cargarRegistros(); // refresco automático
                    } else {
                        JOptionPane.showMessageDialog(view,"No se insertó el registro.","Atención",JOptionPane.WARNING_MESSAGE);
                    }
                } catch(Exception ex){
                    JOptionPane.showMessageDialog(view,"Error al insertar: " + ex.getMessage(),"Error BD",JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void actualizarRegistro(){
        Lenguas sel = view.getSelectedFromTable();
        if(sel==null){
            JOptionPane.showMessageDialog(view,"Seleccione una fila para actualizar.");
            return;
        }
        Lenguas mod = view.getLenguasFromForm();
        if(mod==null) return;

        // preserve keys
        mod.setENTIDAD(sel.getENTIDAD());
        mod.setMUN(sel.getMUN());
        mod.setLOC(sel.getLOC());

        new SwingWorker<Boolean,Void>(){
            @Override protected Boolean doInBackground() throws Exception { return dao.actualizar(mod); }
            @Override protected void done(){
                try{
                    if(get()){
                        JOptionPane.showMessageDialog(view,"Actualizado correctamente.");
                        view.limpiarCampos();
                        cargarRegistros(); // refresco automático
                    } else {
                        JOptionPane.showMessageDialog(view,"No se actualizó el registro.","Atención",JOptionPane.WARNING_MESSAGE);
                    }
                } catch(Exception ex){
                    JOptionPane.showMessageDialog(view,"Error al actualizar: " + ex.getMessage(),"Error BD",JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }

    private void borrarRegistro(){
        Lenguas sel = view.getSelectedFromTable();
        if(sel==null){
            JOptionPane.showMessageDialog(view,"Seleccione una fila para borrar.");
            return;
        }
        int opt = JOptionPane.showConfirmDialog(view,"¿Eliminar registro seleccionado?","Confirmar",JOptionPane.YES_NO_OPTION);
        if(opt != JOptionPane.YES_OPTION) return;

        new SwingWorker<Boolean,Void>(){
            @Override protected Boolean doInBackground() throws Exception { return dao.borrar(sel.getENTIDAD(), sel.getMUN(), sel.getLOC()); }
            @Override protected void done(){
                try{
                    if(get()){
                        JOptionPane.showMessageDialog(view,"Registro eliminado.");
                        cargarRegistros(); // refresco automático
                    } else {
                        JOptionPane.showMessageDialog(view,"No se eliminó el registro.","Atención",JOptionPane.WARNING_MESSAGE);
                    }
                } catch(Exception ex){
                    JOptionPane.showMessageDialog(view,"Error al eliminar: " + ex.getMessage(),"Error BD",JOptionPane.ERROR_MESSAGE);
                }
            }
        }.execute();
    }
}
