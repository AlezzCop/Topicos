/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.modelo;

/**
 *
 * @author kimye
 */
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    conexion conn = new conexion();

    public List<Object[]> ejecutarSelect(String sql) throws SQLException {
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData md = rs.getMetaData();
            int cols = md.getColumnCount();

            List<Object[]> datos = new ArrayList<>();

            while (rs.next()) {
                Object[] fila = new Object[cols];
                for (int i = 0; i < cols; i++) {
                    fila[i] = rs.getObject(i + 1);
                }
                datos.add(fila);
            }
            return datos;
        }
    }

    public String[] obtenerColumnas(String sql) throws SQLException {
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData md = rs.getMetaData();
            int cols = md.getColumnCount();

            String[] columnas = new String[cols];
            for (int i = 0; i < cols; i++) {
                columnas[i] = md.getColumnName(i + 1);
            }
            return columnas;
        }
    }

    public int ejecutarUpdate(String sql) throws SQLException {
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {
            return ps.executeUpdate();
        }
    }
}

