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

public class DiscapacidadDAO {

     conexion conn = new conexion();

    // INSERT
    public boolean insertar(Discapacidad d) {
        String sql = "INSERT INTO discapacidad (" +
                "ENTIDAD, MUN, LOC, PCON_DISC, PCDISC_MOT, PCDISC_VIS, PCDISC_LENG, PCDISC_AUD, PCDISC_MOT2, PCDISC_MEN, " +
                "PCON_LIMI, PCLIM_CSB, PCLIM_VIS, PCLIM_HACO, PCLIM_OAUD, PCLIM_MOT2, PCLIM_RE_CO, PCLIM_PMEN, PSIND_LIM" +
                ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            cargarParametros(ps, d);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error insertando Discapacidad: " + ex.getMessage());
            return false;
        }
    }

    // UPDATE (clave compuesta ENTIDAD,MUN,LOC)
    public boolean actualizar(Discapacidad d) {
        String sql = "UPDATE discapacidad SET " +
                "PCON_DISC=?, PCDISC_MOT=?, PCDISC_VIS=?, PCDISC_LENG=?, PCDISC_AUD=?, PCDISC_MOT2=?, PCDISC_MEN=?, " +
                "PCON_LIMI=?, PCLIM_CSB=?, PCLIM_VIS=?, PCLIM_HACO=?, PCLIM_OAUD=?, PCLIM_MOT2=?, PCLIM_RE_CO=?, PCLIM_PMEN=?, PSIND_LIM=? " +
                "WHERE ENTIDAD=? AND MUN=? AND LOC=?";

        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            // seteo los campos de actualización (1..16)
            ps.setInt(1, d.getPCON_DISC());
            ps.setInt(2, d.getPCDISC_MOT());
            ps.setInt(3, d.getPCDISC_VIS());
            ps.setInt(4, d.getPCDISC_LENG());
            ps.setInt(5, d.getPCDISC_AUD());
            ps.setInt(6, d.getPCDISC_MOT2());
            ps.setInt(7, d.getPCDISC_MEN());
            ps.setInt(8, d.getPCON_LIMI());
            ps.setInt(9, d.getPCLIM_CSB());
            ps.setInt(10, d.getPCLIM_VIS());
            ps.setInt(11, d.getPCLIM_HACO());
            ps.setInt(12, d.getPCLIM_OAUD());
            ps.setInt(13, d.getPCLIM_MOT2());
            ps.setInt(14, d.getPCLIM_RE_CO());
            ps.setInt(15, d.getPCLIM_PMEN());
            ps.setInt(16, d.getPSIND_LIM());

            // claves (17..19)
            ps.setInt(17, d.getENTIDAD());
            ps.setInt(18, d.getMUN());
            ps.setInt(19, d.getLOC());

            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            System.err.println("Error actualizando Discapacidad: " + ex.getMessage());
            return false;
        }
    }

    // DELETE
    public boolean borrar(int entidad, int mun, int loc) {
        String sql = "DELETE FROM discapacidad WHERE ENTIDAD=? AND MUN=? AND LOC=?";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setInt(1, entidad);
            ps.setInt(2, mun);
            ps.setInt(3, loc);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error borrando Discapacidad: " + ex.getMessage());
            return false;
        }
    }

    // SELECT ALL
    public List<Discapacidad> obtenerTodos() {
        List<Discapacidad> lista = new ArrayList<>();
        String sql = "SELECT * FROM discapacidad LIMIT 200000";

        try (Connection cx = conn.Conectar();
             Statement st = cx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Discapacidad d = new Discapacidad();
                
                d.setENTIDAD(rs.getInt("ENTIDAD"));
                d.setMUN(rs.getInt("MUN"));
                d.setLOC(rs.getInt("LOC"));
                d.setPCON_DISC(rs.getInt("PCON_DISC"));
                d.setPCDISC_MOT(rs.getInt("PCDISC_MOT"));
                d.setPCDISC_VIS(rs.getInt("PCDISC_VIS"));
                d.setPCDISC_LENG(rs.getInt("PCDISC_LENG"));
                d.setPCDISC_AUD(rs.getInt("PCDISC_AUD"));
                d.setPCDISC_MOT2(rs.getInt("PCDISC_MOT2"));
                d.setPCDISC_MEN(rs.getInt("PCDISC_MEN"));
                d.setPCON_LIMI(rs.getInt("PCON_LIMI"));
                d.setPCLIM_CSB(rs.getInt("PCLIM_CSB"));
                d.setPCLIM_VIS(rs.getInt("PCLIM_VIS"));
                d.setPCLIM_HACO(rs.getInt("PCLIM_HACO"));
                d.setPCLIM_OAUD(rs.getInt("PCLIM_OAUD"));
                d.setPCLIM_MOT2(rs.getInt("PCLIM_MOT2"));
                d.setPCLIM_RE_CO(rs.getInt("PCLIM_RE_CO"));
                d.setPCLIM_PMEN(rs.getInt("PCLIM_PMEN"));
                d.setPSIND_LIM(rs.getInt("PSIND_LIM"));
                lista.add(d);
            }
        } catch (SQLException ex) {
            System.err.println("Error consultando Discapacidad: " + ex.getMessage());
        }

        return lista;
    }

    // Helper para setear parámetros en INSERT
    private void cargarParametros(PreparedStatement ps, Discapacidad d) throws SQLException {
        ps.setInt(1, d.getENTIDAD());
        ps.setInt(2, d.getMUN());
        ps.setInt(3, d.getLOC());
        ps.setInt(4, d.getPCON_DISC());
        ps.setInt(5, d.getPCDISC_MOT());
        ps.setInt(6, d.getPCDISC_VIS());
        ps.setInt(7, d.getPCDISC_LENG());
        ps.setInt(8, d.getPCDISC_AUD());
        ps.setInt(9, d.getPCDISC_MOT2());
        ps.setInt(10, d.getPCDISC_MEN());
        ps.setInt(11, d.getPCON_LIMI());
        ps.setInt(12, d.getPCLIM_CSB());
        ps.setInt(13, d.getPCLIM_VIS());
        ps.setInt(14, d.getPCLIM_HACO());
        ps.setInt(15, d.getPCLIM_OAUD());
        ps.setInt(16, d.getPCLIM_MOT2());
        ps.setInt(17, d.getPCLIM_RE_CO());
        ps.setInt(18, d.getPCLIM_PMEN());
        ps.setInt(19, d.getPSIND_LIM());
    }
}

