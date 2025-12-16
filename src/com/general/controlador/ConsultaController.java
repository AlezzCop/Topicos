/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.controlador;

/**
 *
 * @author kimye
 */
import com.general.vista.ConsultaVista;
import com.general.modelo.ConsultaDAO;

import javax.swing.*;
import java.util.List;

public class ConsultaController {

    private final ConsultaVista view;
    private final ConsultaDAO dao;

    public ConsultaController(ConsultaVista view, ConsultaDAO dao) {
        this.view = view;
        this.dao = dao;

        initController();
    }

    private void initController() {
        view.btnEjecutar.addActionListener(e -> ejecutarConsultaAsync());
    }

    private void ejecutarConsultaAsync() {

        int index = view.comboConsultas.getSelectedIndex() + 1;
        String sql = obtenerSQL(index);

        view.txtDescripcion.setText(
                view.comboConsultas.getSelectedItem().toString()
        );

        new SwingWorker<Boolean, Void>() {

            String[] columnas;
            List<Object[]> datos;
            Exception error;

            @Override
            protected Boolean doInBackground() {

                try {

                    // Si es DELETE
                    if (sql.trim().toUpperCase().startsWith("DELETE")) {
                        int op = JOptionPane.showConfirmDialog(view,
                                "Esta consulta eliminará datos.\n¿Desea continuar?",
                                "Advertencia",
                                JOptionPane.YES_NO_OPTION);

                        if (op != JOptionPane.YES_OPTION)
                            return false; // se canceló

                        int rows = dao.ejecutarUpdate(sql);
                        JOptionPane.showMessageDialog(view, rows + " registros eliminados.");
                        return true;
                    }

                    // SELECT normal
                    columnas = dao.obtenerColumnas(sql);
                    datos = dao.ejecutarSelect(sql);

                    return true;

                } catch (Exception ex) {
                    error = ex;
                    return false;
                }
            }

            @Override
            protected void done() {
                if (error != null) {
                    JOptionPane.showMessageDialog(view,
                            "Error al ejecutar consulta:\n" + error.getMessage(),
                            "Error BD",
                            JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (sql.trim().toUpperCase().startsWith("DELETE"))
                    return;

                // Pinta resultados
                view.modeloTabla.setRowCount(0);
                view.modeloTabla.setColumnCount(0);

                for (String c : columnas)
                    view.modeloTabla.addColumn(c);

                for (Object[] fila : datos)
                    view.modeloTabla.addRow(fila);
            }
        }.execute();
    }

    private String obtenerSQL(int n) {
        return switch (n) {
            case 1 -> "select count(nom_loc) as total_localidades from localidades where IDENTIDAD = 25 and IDMUNICIPIO = 1;";
            case 2 -> "SELECT IDENTIDAD,IDMUNICIPIO,SUM(POBFEM) FROM localidades WHERE IDENTIDAD = 20 AND IDMUNICIPIO = 4;";
            case 3 -> "select IDENTIDAD,IDMUNICIPIO, NOM_MUNICIPIO from municipios WHERE NOM_MUNICIPIO like '%OCOTLAN%';";
            case 4 -> "select IDENTIDAD,count(IDLOCALIDAD) from localidades where IDENTIDAD in (1,4,5) group by IDENTIDAD;";
            case 5 -> "select IDENTIDAD, count(IDLOCALIDAD) as CantLocalidades from localidades group by IDENTIDAD order by CantLocalidades asc limit 1;";
            case 6 -> "select IDENTIDAD,IDMUNICIPIO,sum(POBFEM) as PoblacionFem from localidades group by IDENTIDAD,IDMUNICIPIO order by PoblacionFem desc limit 1;";
            case 7 -> "select sum(POBFEM) AS PoblacionFemeninaTotal from localidades;";
            case 8 -> "select IDENTIDAD,IDMUNICIPIO,sum(POBMAS) as CantidadH from localidades group by IDENTIDAD,IDMUNICIPIO order by CantidadH asc limit 1;";
            case 9 -> "select IDENTIDAD, count(IDMUNICIPIO) as CantMunicipios from municipios group by IDENTIDAD order by CantMunicipios asc limit 1;";
            case 10 -> "select sum(P_5A9+P_10A14+P_15A19) from edades;";
            case 11 -> "select ENTIDAD, SUM(P_15A19+P_20A24+P_25A29) as P_15A29 FROM edades group by ENTIDAD having P_15A29 > 5000000;";
            case 12 -> "select e.NOM_ENTIDAD, m.NOM_MUNICIPIO, SUM(P_60A64+P_65A69+P_70A74+P_75A79+P_80A84+P_85YMAS) as P_60YMAS from edades ED inner JOin entidades E on ED.ENTIDAD = E.IDENTIDAD inner join municipios m on ed.MUN = m.IDMUNICIPIO group by e.NOM_ENTIDAD, m.NOM_MUNICIPIO order by P_60YMAS desc limit 1;";
            case 13 -> "select e.NOM_ENTIDAD, sum(PDER_IMSS) from salud s inner join entidades e on s.ENTIDAD = e.IDENTIDAD where ENTIDAD = 20 group by e.NOM_ENTIDAD;";
            case 14 -> "select e.NOM_ENTIDAD, sum(PDER_ISTE) as Derechohabientes from salud s inner join entidades e on s.ENTIDAD = e.IDENTIDAD group by e.NOM_ENTIDAD order by Derechohabientes desc limit 3;";
            case 15 -> "select e.NOM_ENTIDAD, sum(POB_AFRO) from lenguas l inner join entidades e on l.ENTIDAD = e.IDENTIDAD group by e.NOM_ENTIDAD;";
            case 16 -> "select e.NOM_ENTIDAD ,sum(P15YM_AN) from analfabetismo a inner join entidades e on e.IDENTIDAD = a.ENTIDAD WHERE ENTIDAD = 30;";
            case 17 -> "select e.NOM_ENTIDAD, count(DISTINCT l.IDMUNICIPIO) as CantidadMunicipios from localidades l inner join entidades e on l.IDENTIDAD = e.IDENTIDAD where NOM_LOC like 'atzompa%' group by e.NOM_ENTIDAD;";
            case 18 -> "delete from localidades where NOM_LOC like 'atzompa%';";
            default -> "select 1;";
        };
    }
}