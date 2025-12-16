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

public class ViviendaDAO {
    private final conexion conn = new conexion();

    // INSERT
    public boolean insertar(Vivienda v) {
        String sql = "INSERT INTO vivienda (ENTIDAD, MUN, LOC, VIVTOT, TVIVHAB, TVIVPAR, " +
                     "VIVPAR_HAB, VIVPARH_CV, TVIVPARHAB, VIVPAR_DES, VIVPAR_UT, OCUPVIVPAR) " +
                     "VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            setStatementFromVivienda(ps, v, 1);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error insertando vivienda: " + ex.getMessage());
            return false;
        }
    }

    // UPDATE (clave compuesta ENTIDAD,MUN,LOC)
    public boolean actualizar(Vivienda v) {
        String sql = "UPDATE vivienda SET VIVTOT=?, TVIVHAB=?, TVIVPAR=?, " +
                     "VIVPAR_HAB=?, VIVPARH_CV=?, TVIVPARHAB=?, VIVPAR_DES=?, VIVPAR_UT=?, OCUPVIVPAR=? " +
                     "WHERE ENTIDAD=? AND MUN=? AND LOC=?";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            // seteo campos nuevos
            ps.setInt(1, v.getVIVTOT());
            ps.setInt(2, v.getTVIVHAB());
            ps.setInt(3, v.getTVIVPAR());
            ps.setInt(4, v.getVIVPAR_HAB());
            ps.setInt(5, v.getVIVPARH_CV());
            ps.setInt(6, v.getTVIVPARHAB());
            ps.setInt(7, v.getVIVPAR_DES());
            ps.setInt(8, v.getVIVPAR_UT());
            ps.setInt(9, v.getOCUPVIVPAR());

            // clave compuesta al final
            ps.setInt(10, v.getENTIDAD());
            ps.setInt(11, v.getMUN());
            ps.setInt(12, v.getLOC());

            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error actualizando vivienda: " + ex.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean borrar(int entidad, int mun, int loc) {
        String sql = "DELETE FROM vivienda WHERE ENTIDAD=? AND MUN=? AND LOC=?";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {
            ps.setInt(1, entidad);
            ps.setInt(2, mun);
            ps.setInt(3, loc);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error borrando vivienda: " + ex.getMessage());
            return false;
        }
    }

    // SELECT ALL
    public List<Vivienda> obtenerTodos() {
        List<Vivienda> lista = new ArrayList<>();
        String sql = "SELECT * FROM vivienda LIMIT 200000";
        try (Connection cx = conn.Conectar();
             Statement st = cx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Vivienda v = new Vivienda();
                v.setENTIDAD(rs.getInt("ENTIDAD"));
                v.setMUN(rs.getInt("MUN"));
                v.setLOC(rs.getInt("LOC"));
                v.setVIVTOT(rs.getInt("VIVTOT"));
                v.setTVIVHAB(rs.getInt("TVIVHAB"));
                v.setTVIVPAR(rs.getInt("TVIVPAR"));
                v.setVIVPAR_HAB(rs.getInt("VIVPAR_HAB"));
                v.setVIVPARH_CV(rs.getInt("VIVPARH_CV"));
                v.setTVIVPARHAB(rs.getInt("TVIVPARHAB"));
                v.setVIVPAR_DES(rs.getInt("VIVPAR_DES"));
                v.setVIVPAR_UT(rs.getInt("VIVPAR_UT"));
                v.setOCUPVIVPAR(rs.getInt("OCUPVIVPAR"));
                lista.add(v);
            }
        } catch (SQLException ex) {
            System.err.println("Error consultando vivienda: " + ex.getMessage());
        }
        return lista;
    }

    // Helper: set statement params from Vivienda for INSERT (startIndex allow reuse)
    private void setStatementFromVivienda(PreparedStatement ps, Vivienda v, int startIndex) throws SQLException {
        ps.setInt(startIndex + 0, v.getENTIDAD());
        ps.setInt(startIndex + 1, v.getMUN());
        ps.setInt(startIndex + 2, v.getLOC());
        ps.setInt(startIndex + 3, v.getVIVTOT());
        ps.setInt(startIndex + 4, v.getTVIVHAB());
        ps.setInt(startIndex + 5, v.getTVIVPAR());
        ps.setInt(startIndex + 6, v.getVIVPAR_HAB());
        ps.setInt(startIndex + 7, v.getVIVPARH_CV());
        ps.setInt(startIndex + 8, v.getTVIVPARHAB());
        ps.setInt(startIndex + 9, v.getVIVPAR_DES());
        ps.setInt(startIndex + 10, v.getVIVPAR_UT());
        ps.setInt(startIndex + 11, v.getOCUPVIVPAR());
    }
}

