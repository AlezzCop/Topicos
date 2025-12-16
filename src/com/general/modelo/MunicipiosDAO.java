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

public class MunicipiosDAO {

    private final conexion conn = new conexion();

    // INSERT
    public boolean insertar(Municipio m) {
        String sql = "INSERT INTO municipios (IDENTIDAD, IDMUNICIPIO, NOM_MUNICIPIO) VALUES (?,?,?)";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setInt(1, m.getIDENTIDAD());
            ps.setInt(2, m.getIDMUNICIPIO());
            ps.setString(3, m.getNOM_MUNICIPIO());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error insertando municipios: " + e.getMessage());
            return false;
        }
    }

    // UPDATE (por llave compuesta IDENTIDAD + IDMUNICIPIO)
    public boolean actualizar(Municipio m) {
        String sql = "UPDATE municipios SET NOM_MUNICIPIO=? WHERE IDENTIDAD=? AND IDMUNICIPIO=?";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setString(1, m.getNOM_MUNICIPIO());
            ps.setInt(2, m.getIDENTIDAD());
            ps.setInt(3, m.getIDMUNICIPIO());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error actualizando municipios: " + e.getMessage());
            return false;
        }
    }
    public boolean actualizarConPK(Municipio m, int identidadOriginal, int idMunicipioOriginal) {

    String sql = "UPDATE municipios SET "
            + "IDENTIDAD=?, IDMUNICIPIO=?, NOM_MUNICIPIO=? "
            + "WHERE IDENTIDAD=? AND IDMUNICIPIO=?";

    try (Connection cx = conn.Conectar();
         PreparedStatement ps = cx.prepareStatement(sql)) {

        ps.setInt(1, m.getIDENTIDAD());
        ps.setInt(2, m.getIDMUNICIPIO());
        ps.setString(3, m.getNOM_MUNICIPIO());

        ps.setInt(4, identidadOriginal);
        ps.setInt(5, idMunicipioOriginal);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        System.err.println("Error actualizando municipios con cambio de PK: " + e.getMessage());
        return false;
    }
}

    // DELETE
    public boolean borrar(int identidad, int idMunicipio) {
        String sql = "DELETE FROM municipios WHERE IDENTIDAD=? AND IDMUNICIPIO=?";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setInt(1, identidad);
            ps.setInt(2, idMunicipio);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error borrando municipios: " + e.getMessage());
            return false;
        }
    }

    // SELECT ALL (limit opcional)
    public List<Municipio> obtenerTodos() {
        List<Municipio> lista = new ArrayList<>();
        String sql = "SELECT IDENTIDAD, IDMUNICIPIO, NOM_MUNICIPIO FROM municipios LIMIT 200000";

        try (Connection cx = conn.Conectar();
             Statement st = cx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Municipio m = new Municipio();
                m.setIDENTIDAD(rs.getInt("IDENTIDAD"));
                m.setIDMUNICIPIO(rs.getInt("IDMUNICIPIO"));
                m.setNOM_MUNICIPIO(rs.getString("NOM_MUNICIPIO"));
                lista.add(m);
            }

        } catch (SQLException e) {
            System.err.println("Error consultando municipios: " + e.getMessage());
        }

        return lista;
    }
}

