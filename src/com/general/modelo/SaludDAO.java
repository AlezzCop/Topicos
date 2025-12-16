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

public class SaludDAO {

    private final conexion conn = new conexion();

    // INSERT
    public boolean insertar(Salud s) {
        String sql = "INSERT INTO salud (ENTIDAD, MUN, LOC, PSINDER, PDER_SS, PDER_IMSS, PDER_ISTE, PDER_ISTEE, PAFIL_PDOM, PDER_SEGP, PDER_IMSSB, PAFIL_IPRIV, PAFIL_OTRAI) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setInt(1, s.getENTIDAD());
            ps.setInt(2, s.getMUN());
            ps.setInt(3, s.getLOC());
            ps.setInt(4, s.getPSINDER());
            ps.setInt(5, s.getPDER_SS());
            ps.setInt(6, s.getPDER_IMSS());
            ps.setInt(7, s.getPDER_ISTE());
            ps.setInt(8, s.getPDER_ISTEE());
            ps.setInt(9, s.getPAFIL_PDOM());
            ps.setInt(10, s.getPDER_SEGP());
            ps.setInt(11, s.getPDER_IMSSB());
            ps.setInt(12, s.getPAFIL_IPRIV());
            ps.setInt(13, s.getPAFIL_OTRAI());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error insertando salud: " + e.getMessage());
            return false;
        }
    }

    // UPDATE (los campos no-clave)
    public boolean actualizar(Salud s) {
        String sql = "UPDATE salud SET PSINDER=?, PDER_SS=?, PDER_IMSS=?, PDER_ISTE=?, PDER_ISTEE=?, PAFIL_PDOM=?, PDER_SEGP=?, PDER_IMSSB=?, PAFIL_IPRIV=?, PAFIL_OTRAI=? WHERE ENTIDAD=? AND MUN=? AND LOC=?";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setInt(1, s.getPSINDER());
            ps.setInt(2, s.getPDER_SS());
            ps.setInt(3, s.getPDER_IMSS());
            ps.setInt(4, s.getPDER_ISTE());
            ps.setInt(5, s.getPDER_ISTEE());
            ps.setInt(6, s.getPAFIL_PDOM());
            ps.setInt(7, s.getPDER_SEGP());
            ps.setInt(8, s.getPDER_IMSSB());
            ps.setInt(9, s.getPAFIL_IPRIV());
            ps.setInt(10, s.getPAFIL_OTRAI());

            ps.setInt(11, s.getENTIDAD());
            ps.setInt(12, s.getMUN());
            ps.setInt(13, s.getLOC());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error actualizando salud: " + e.getMessage());
            return false;
        }
    }

    // DELETE by composite key
    public boolean borrar(int entidad, int mun, int loc) {
        String sql = "DELETE FROM salud WHERE ENTIDAD=? AND MUN=? AND LOC=?";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setInt(1, entidad);
            ps.setInt(2, mun);
            ps.setInt(3, loc);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error borrando salud: " + e.getMessage());
            return false;
        }
    }

    // SELECT ALL (puedes agregar filtros luego)
    public List<Salud> obtenerTodos() {
        List<Salud> lista = new ArrayList<>();
        String sql = "SELECT ENTIDAD, MUN, LOC, PSINDER, PDER_SS, PDER_IMSS, PDER_ISTE, PDER_ISTEE, PAFIL_PDOM, PDER_SEGP, PDER_IMSSB, PAFIL_IPRIV, PAFIL_OTRAI FROM salud LIMIT 200000";

        try (Connection cx = conn.Conectar();
             Statement st = cx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Salud s = new Salud();
                s.setENTIDAD(rs.getInt("ENTIDAD"));
                s.setMUN(rs.getInt("MUN"));
                s.setLOC(rs.getInt("LOC"));
                s.setPSINDER(rs.getInt("PSINDER"));
                s.setPDER_SS(rs.getInt("PDER_SS"));
                s.setPDER_IMSS(rs.getInt("PDER_IMSS"));
                s.setPDER_ISTE(rs.getInt("PDER_ISTE"));
                s.setPDER_ISTEE(rs.getInt("PDER_ISTEE"));
                s.setPAFIL_PDOM(rs.getInt("PAFIL_PDOM"));
                s.setPDER_SEGP(rs.getInt("PDER_SEGP"));
                s.setPDER_IMSSB(rs.getInt("PDER_IMSSB"));
                s.setPAFIL_IPRIV(rs.getInt("PAFIL_IPRIV"));
                s.setPAFIL_OTRAI(rs.getInt("PAFIL_OTRAI"));

                lista.add(s);
            }
        } catch (SQLException e) {
            System.err.println("Error consultando salud: " + e.getMessage());
        }
        return lista;
    }
}

