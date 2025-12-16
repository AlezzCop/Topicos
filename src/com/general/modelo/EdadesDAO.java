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

public class EdadesDAO {
    conexion conn = new conexion();

    // INSERT (57 columnas: ENTIDAD,MUN,LOC + 18 grupos * 3)
    public boolean insertar(Edades e) {
        String sql = "INSERT INTO edades VALUES (" + String.join(",", java.util.Collections.nCopies(57, "?")) + ")";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            int i = 1;
            ps.setInt(i++, e.getENTIDAD());
            ps.setInt(i++, e.getMUN());
            ps.setInt(i++, e.getLOC());

            ps.setInt(i++, e.getP_0A4()); ps.setInt(i++, e.getP_0A4_F()); ps.setInt(i++, e.getP_0A4_M());
            ps.setInt(i++, e.getP_5A9()); ps.setInt(i++, e.getP_5A9_F()); ps.setInt(i++, e.getP_5A9_M());
            ps.setInt(i++, e.getP_10A14()); ps.setInt(i++, e.getP_10A14_F()); ps.setInt(i++, e.getP_10A14_M());
            ps.setInt(i++, e.getP_15A19()); ps.setInt(i++, e.getP_15A19_F()); ps.setInt(i++, e.getP_15A19_M());
            ps.setInt(i++, e.getP_20A24()); ps.setInt(i++, e.getP_20A24_F()); ps.setInt(i++, e.getP_20A24_M());
            ps.setInt(i++, e.getP_25A29()); ps.setInt(i++, e.getP_25A29_F()); ps.setInt(i++, e.getP_25A29_M());
            ps.setInt(i++, e.getP_30A34()); ps.setInt(i++, e.getP_30A34_F()); ps.setInt(i++, e.getP_30A34_M());
            ps.setInt(i++, e.getP_35A39()); ps.setInt(i++, e.getP_35A39_F()); ps.setInt(i++, e.getP_35A39_M());
            ps.setInt(i++, e.getP_40A44()); ps.setInt(i++, e.getP_40A44_F()); ps.setInt(i++, e.getP_40A44_M());
            ps.setInt(i++, e.getP_45A49()); ps.setInt(i++, e.getP_45A49_F()); ps.setInt(i++, e.getP_45A49_M());
            ps.setInt(i++, e.getP_50A54()); ps.setInt(i++, e.getP_50A54_F()); ps.setInt(i++, e.getP_50A54_M());
            ps.setInt(i++, e.getP_55A59()); ps.setInt(i++, e.getP_55A59_F()); ps.setInt(i++, e.getP_55A59_M());
            ps.setInt(i++, e.getP_60A64()); ps.setInt(i++, e.getP_60A64_F()); ps.setInt(i++, e.getP_60A64_M());
            ps.setInt(i++, e.getP_65A69()); ps.setInt(i++, e.getP_65A69_F()); ps.setInt(i++, e.getP_65A69_M());
            ps.setInt(i++, e.getP_70A74()); ps.setInt(i++, e.getP_70A74_F()); ps.setInt(i++, e.getP_70A74_M());
            ps.setInt(i++, e.getP_75A79()); ps.setInt(i++, e.getP_75A79_F()); ps.setInt(i++, e.getP_75A79_M());
            ps.setInt(i++, e.getP_80A84()); ps.setInt(i++, e.getP_80A84_F()); ps.setInt(i++, e.getP_80A84_M());
            ps.setInt(i++, e.getP_85YMAS()); ps.setInt(i++, e.getP_85YMAS_F()); ps.setInt(i++, e.getP_85YMAS_M());

            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error insertando edades: " + ex.getMessage());
            return false;
        }
    }

    // UPDATE: actualiza todos los campos excepto la clave compuesta (ENTIDAD,MUN,LOC) — WHERE ENTIDAD=?,MUN=?,LOC=?
    public boolean actualizar(Edades e) {
        StringBuilder sb = new StringBuilder("UPDATE edades SET ");
        // genera los 54 asignamientos (57 columnas menos 3 claves)
        String[] cols = new String[] {
            "P_0A4","P_0A4_F","P_0A4_M",
            "P_5A9","P_5A9_F","P_5A9_M",
            "P_10A14","P_10A14_F","P_10A14_M",
            "P_15A19","P_15A19_F","P_15A19_M",
            "P_20A24","P_20A24_F","P_20A24_M",
            "P_25A29","P_25A29_F","P_25A29_M",
            "P_30A34","P_30A34_F","P_30A34_M",
            "P_35A39","P_35A39_F","P_35A39_M",
            "P_40A44","P_40A44_F","P_40A44_M",
            "P_45A49","P_45A49_F","P_45A49_M",
            "P_50A54","P_50A54_F","P_50A54_M",
            "P_55A59","P_55A59_F","P_55A59_M",
            "P_60A64","P_60A64_F","P_60A64_M",
            "P_65A69","P_65A69_F","P_65A69_M",
            "P_70A74","P_70A74_F","P_70A74_M",
            "P_75A79","P_75A79_F","P_75A79_M",
            "P_80A84","P_80A84_F","P_80A84_M",
            "P_85YMAS","P_85YMAS_F","P_85YMAS_M"
        };
        for (int i = 0; i < cols.length; i++) {
            sb.append(cols[i]).append("=?");
            if (i < cols.length - 1) sb.append(", ");
        }
        sb.append(" WHERE ENTIDAD=? AND MUN=? AND LOC=?");

        String sql = sb.toString();

        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            int i = 1;
            ps.setInt(i++, e.getP_0A4()); ps.setInt(i++, e.getP_0A4_F()); ps.setInt(i++, e.getP_0A4_M());
            ps.setInt(i++, e.getP_5A9()); ps.setInt(i++, e.getP_5A9_F()); ps.setInt(i++, e.getP_5A9_M());
            ps.setInt(i++, e.getP_10A14()); ps.setInt(i++, e.getP_10A14_F()); ps.setInt(i++, e.getP_10A14_M());
            ps.setInt(i++, e.getP_15A19()); ps.setInt(i++, e.getP_15A19_F()); ps.setInt(i++, e.getP_15A19_M());
            ps.setInt(i++, e.getP_20A24()); ps.setInt(i++, e.getP_20A24_F()); ps.setInt(i++, e.getP_20A24_M());
            ps.setInt(i++, e.getP_25A29()); ps.setInt(i++, e.getP_25A29_F()); ps.setInt(i++, e.getP_25A29_M());
            ps.setInt(i++, e.getP_30A34()); ps.setInt(i++, e.getP_30A34_F()); ps.setInt(i++, e.getP_30A34_M());
            ps.setInt(i++, e.getP_35A39()); ps.setInt(i++, e.getP_35A39_F()); ps.setInt(i++, e.getP_35A39_M());
            ps.setInt(i++, e.getP_40A44()); ps.setInt(i++, e.getP_40A44_F()); ps.setInt(i++, e.getP_40A44_M());
            ps.setInt(i++, e.getP_45A49()); ps.setInt(i++, e.getP_45A49_F()); ps.setInt(i++, e.getP_45A49_M());
            ps.setInt(i++, e.getP_50A54()); ps.setInt(i++, e.getP_50A54_F()); ps.setInt(i++, e.getP_50A54_M());
            ps.setInt(i++, e.getP_55A59()); ps.setInt(i++, e.getP_55A59_F()); ps.setInt(i++, e.getP_55A59_M());
            ps.setInt(i++, e.getP_60A64()); ps.setInt(i++, e.getP_60A64_F()); ps.setInt(i++, e.getP_60A64_M());
            ps.setInt(i++, e.getP_65A69()); ps.setInt(i++, e.getP_65A69_F()); ps.setInt(i++, e.getP_65A69_M());
            ps.setInt(i++, e.getP_70A74()); ps.setInt(i++, e.getP_70A74_F()); ps.setInt(i++, e.getP_70A74_M());
            ps.setInt(i++, e.getP_75A79()); ps.setInt(i++, e.getP_75A79_F()); ps.setInt(i++, e.getP_75A79_M());
            ps.setInt(i++, e.getP_80A84()); ps.setInt(i++, e.getP_80A84_F()); ps.setInt(i++, e.getP_80A84_M());
            ps.setInt(i++, e.getP_85YMAS()); ps.setInt(i++, e.getP_85YMAS_F()); ps.setInt(i++, e.getP_85YMAS_M());

            // claves
            ps.setInt(i++, e.getENTIDAD());
            ps.setInt(i++, e.getMUN());
            ps.setInt(i++, e.getLOC());

            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error actualizando edades: " + ex.getMessage());
            return false;
        }
    }

    // DELETE por clave compuesta
    public boolean borrar(int entidad, int mun, int loc) {
        String sql = "DELETE FROM edades WHERE ENTIDAD=? AND MUN=? AND LOC=?";
        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {
            ps.setInt(1, entidad); ps.setInt(2, mun); ps.setInt(3, loc);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.err.println("Error borrando edades: " + ex.getMessage());
            return false;
        }
    }

    // SELECT ALL
    public List<Edades> obtenerTodos() {
        List<Edades> lista = new ArrayList<>();
        String sql = "SELECT * FROM edades LIMIT 200000";

        try (Connection cx = conn.Conectar();
             Statement st = cx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Edades e = new Edades();
                e.setENTIDAD(rs.getInt("ENTIDAD"));
                e.setMUN(rs.getInt("MUN"));
                e.setLOC(rs.getInt("LOC"));

                e.setP_0A4(rs.getInt("P_0A4")); e.setP_0A4_F(rs.getInt("P_0A4_F")); e.setP_0A4_M(rs.getInt("P_0A4_M"));
                e.setP_5A9(rs.getInt("P_5A9")); e.setP_5A9_F(rs.getInt("P_5A9_F")); e.setP_5A9_M(rs.getInt("P_5A9_M"));
                e.setP_10A14(rs.getInt("P_10A14")); e.setP_10A14_F(rs.getInt("P_10A14_F")); e.setP_10A14_M(rs.getInt("P_10A14_M"));
                e.setP_15A19(rs.getInt("P_15A19")); e.setP_15A19_F(rs.getInt("P_15A19_F")); e.setP_15A19_M(rs.getInt("P_15A19_M"));
                e.setP_20A24(rs.getInt("P_20A24")); e.setP_20A24_F(rs.getInt("P_20A24_F")); e.setP_20A24_M(rs.getInt("P_20A24_M"));
                e.setP_25A29(rs.getInt("P_25A29")); e.setP_25A29_F(rs.getInt("P_25A29_F")); e.setP_25A29_M(rs.getInt("P_25A29_M"));
                e.setP_30A34(rs.getInt("P_30A34")); e.setP_30A34_F(rs.getInt("P_30A34_F")); e.setP_30A34_M(rs.getInt("P_30A34_M"));
                e.setP_35A39(rs.getInt("P_35A39")); e.setP_35A39_F(rs.getInt("P_35A39_F")); e.setP_35A39_M(rs.getInt("P_35A39_M"));
                e.setP_40A44(rs.getInt("P_40A44")); e.setP_40A44_F(rs.getInt("P_40A44_F")); e.setP_40A44_M(rs.getInt("P_40A44_M"));
                e.setP_45A49(rs.getInt("P_45A49")); e.setP_45A49_F(rs.getInt("P_45A49_F")); e.setP_45A49_M(rs.getInt("P_45A49_M"));
                e.setP_50A54(rs.getInt("P_50A54")); e.setP_50A54_F(rs.getInt("P_50A54_F")); e.setP_50A54_M(rs.getInt("P_50A54_M"));
                e.setP_55A59(rs.getInt("P_55A59")); e.setP_55A59_F(rs.getInt("P_55A59_F")); e.setP_55A59_M(rs.getInt("P_55A59_M"));
                e.setP_60A64(rs.getInt("P_60A64")); e.setP_60A64_F(rs.getInt("P_60A64_F")); e.setP_60A64_M(rs.getInt("P_60A64_M"));
                e.setP_65A69(rs.getInt("P_65A69")); e.setP_65A69_F(rs.getInt("P_65A69_F")); e.setP_65A69_M(rs.getInt("P_65A69_M"));
                e.setP_70A74(rs.getInt("P_70A74")); e.setP_70A74_F(rs.getInt("P_70A74_F")); e.setP_70A74_M(rs.getInt("P_70A74_M"));
                e.setP_75A79(rs.getInt("P_75A79")); e.setP_75A79_F(rs.getInt("P_75A79_F")); e.setP_75A79_M(rs.getInt("P_75A79_M"));
                e.setP_80A84(rs.getInt("P_80A84")); e.setP_80A84_F(rs.getInt("P_80A84_F")); e.setP_80A84_M(rs.getInt("P_80A84_M"));
                e.setP_85YMAS(rs.getInt("P_85YMAS")); e.setP_85YMAS_F(rs.getInt("P_85YMAS_F")); e.setP_85YMAS_M(rs.getInt("P_85YMAS_M"));

                lista.add(e);
            }

        } catch (SQLException ex) {
            System.err.println("Error consultando edades: " + ex.getMessage());
        }
        return lista;
    }
}
