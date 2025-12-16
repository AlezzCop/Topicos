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

public class LocalidadesDAO {

    conexion conn = new conexion();

    // INSERTAR
    public boolean insertar(Localidades l) {
        String sql = "INSERT INTO localidades (IDENTIDAD, IDMUNICIPIO, IDLOCALIDAD, NOM_LOC, LONGITUD, LATITUD, ALTITUD, POBTOT, POBFEM, POBMAS) VALUES (?,?,?,?,?,?,?,?,?,?)";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            cargarParametros(ps, l);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error insertando localidades: " + e.getMessage());
            return false;
        }
    }

    // ACTUALIZAR (usa la PK compuesta)
    // ACTUALIZAR (permitiendo cambiar la PK)
public boolean actualizar(Localidades l, int identidadOriginal, int idMunicipioOriginal, int idLocalidadOriginal) {
    String sql = "UPDATE localidades SET " + "IDENTIDAD = ?, " +
            "IDMUNICIPIO = ?, " +
            "IDLOCALIDAD = ?, " +
            "NOM_LOC = ?, " +
            "LONGITUD = ?, " +
            "LATITUD = ?, " +
            "ALTITUD = ?, " +
            "POBTOT = ?, " +
            "POBFEM = ?, " +
            "POBMAS = ? " +
            "WHERE IDENTIDAD = ? AND IDMUNICIPIO = ? AND IDLOCALIDAD = ?";

    try (Connection cx = conn.Conectar();
         PreparedStatement ps = cx.prepareStatement(sql)) {

        int i = 1;
        ps.setInt(i++, l.getIDENTIDAD());
        ps.setInt(i++, l.getIDMUNICIPIO());
        ps.setInt(i++, l.getIDLOCALIDAD());
        ps.setString(i++, l.getNOM_LOC());
        ps.setString(i++, l.getLONGITUD());
        ps.setString(i++, l.getLATITUD());
        ps.setInt(i++, l.getALTITUD());
        ps.setInt(i++, l.getPOBTOT());
        ps.setInt(i++, l.getPOBFEM());
        ps.setInt(i++, l.getPOBMAS());
        ps.setInt(i++, identidadOriginal);
        ps.setInt(i++, idMunicipioOriginal);
        ps.setInt(i++, idLocalidadOriginal);

        return ps.executeUpdate() > 0;

    } catch (SQLException e) {
        System.err.println("Error actualizando localidades: " + e.getMessage());
        return false;
    }
}


    // BORRAR (por pk compuesta)
    public boolean borrar(int IDENTIDAD, int IDMUNICIPIO, int IDLOCALIDAD) {
        String sql = "DELETE FROM localidades WHERE IDENTIDAD=? AND IDMUNICIPIO=? AND IDLOCALIDAD=?";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setInt(1, IDENTIDAD);
            ps.setInt(2, IDMUNICIPIO);
            ps.setInt(3, IDLOCALIDAD);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error borrando localidades: " + e.getMessage());
            return false;
        }
    }

    // OBTENER TODOS
    public List<Localidades> obtenerTodos() {
        List<Localidades> lista = new ArrayList<>();
        String sql = "SELECT IDENTIDAD, IDMUNICIPIO, IDLOCALIDAD, NOM_LOC, LONGITUD, LATITUD, ALTITUD, POBTOT, POBFEM, POBMAS FROM localidades";
        try (Connection cx = conn.Conectar();
             Statement st = cx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Localidades l = new Localidades();
                l.setIDENTIDAD(rs.getInt("IDENTIDAD"));
                l.setIDMUNICIPIO(rs.getInt("IDMUNICIPIO"));
                l.setIDLOCALIDAD(rs.getInt("IDLOCALIDAD"));
                l.setNOM_LOC(rs.getString("NOM_LOC"));
                l.setLONGITUD(rs.getString("LONGITUD"));
                l.setLATITUD(rs.getString("LATITUD"));
                l.setALTITUD(rs.getInt("ALTITUD"));
                l.setPOBTOT(rs.getInt("POBTOT"));
                l.setPOBFEM(rs.getInt("POBFEM"));
                l.setPOBMAS(rs.getInt("POBMAS"));
                lista.add(l);
            }

        } catch (SQLException e) {
            System.err.println("Error consultando localidades: " + e.getMessage());
        }
        return lista;
    }

    // Helper para INSERT
    private void cargarParametros(PreparedStatement ps, Localidades l) throws SQLException {
        ps.setInt(1, l.getIDENTIDAD());
        ps.setInt(2, l.getIDMUNICIPIO());
        ps.setInt(3, l.getIDLOCALIDAD());
        ps.setString(4, l.getNOM_LOC());
        ps.setString(5, l.getLONGITUD());
        ps.setString(6, l.getLATITUD());
        ps.setInt(7, l.getALTITUD());
        ps.setInt(8, l.getPOBTOT());
        ps.setInt(9, l.getPOBFEM());
        ps.setInt(10, l.getPOBMAS());
    }
}
