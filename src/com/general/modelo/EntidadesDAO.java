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

public class EntidadesDAO {

    conexion conn = new conexion();

    // INSERT
    public boolean insertar(Entidades e) {
        String sql = "INSERT INTO entidades (" +
                "IDENTIDAD, NOM_ENTIDAD, POBTOT, POBFEM, POBMAS" +
                ") VALUES (?, ?, ?, ?, ?)";

        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            cargarParametros(ps, e);
            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println("Error insertando entidades: " + ex.getMessage());
            return false;
        }
    }

    // UPDATE — NO modifica la PK
    public boolean actualizar(Entidades e, int identidadOriginal) {

    String sql = "UPDATE entidades SET " +
            "IDENTIDAD=?, NOM_ENTIDAD=?, POBTOT=?, POBFEM=?, POBMAS=? " +
            "WHERE IDENTIDAD=?";

    try (Connection cx = conn.Conectar();
         PreparedStatement ps = cx.prepareStatement(sql)) {

        int i = 1;

        // valores NUEVOS (incluyendo nueva IDENTIDAD)
        ps.setInt(i++, e.getIDENTIDAD());
        ps.setString(i++, e.getNOM_ENTIDAD());
        ps.setInt(i++, e.getPOBTOT());
        ps.setInt(i++, e.getPOBFEM());
        ps.setInt(i++, e.getPOBMAS());

        // PK original en el WHERE
        ps.setInt(i++, identidadOriginal);

        return ps.executeUpdate() > 0;

    } catch (SQLException ex) {
        System.err.println("Error actualizando entidades: " + ex.getMessage());
        return false;
    }
}


    // DELETE
    public boolean borrar(int identidad) {
        String sql = "DELETE FROM entidades WHERE IDENTIDAD=?";

        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setInt(1, identidad);
            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println("Error borrando entidades: " + ex.getMessage());
            return false;
        }
    }

    // SELECT ALL
    public List<Entidades> obtenerTodos() {
        List<Entidades> lista = new ArrayList<>();
        String sql = "SELECT IDENTIDAD, NOM_ENTIDAD, POBTOT, POBFEM, POBMAS FROM entidades";

        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Entidades e = new Entidades();

                e.setIDENTIDAD(rs.getInt("IDENTIDAD"));
                e.setNOM_ENTIDAD(rs.getString("NOM_ENTIDAD"));  // ✔ CORREGIDO
                e.setPOBTOT(rs.getInt("POBTOT"));
                e.setPOBFEM(rs.getInt("POBFEM"));
                e.setPOBMAS(rs.getInt("POBMAS"));

                lista.add(e);
            }

        } catch (SQLException ex) {
            System.err.println("Error consultando entidades: " + ex.getMessage());
        }

        return lista;
    }

    // Helper
    private void cargarParametros(PreparedStatement ps, Entidades e) throws SQLException {
        ps.setInt(1, e.getIDENTIDAD());
        ps.setString(2, e.getNOM_ENTIDAD());
        ps.setInt(3, e.getPOBTOT());
        ps.setInt(4, e.getPOBFEM());
        ps.setInt(5, e.getPOBMAS());
    }
}
