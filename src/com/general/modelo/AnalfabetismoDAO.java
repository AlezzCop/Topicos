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

public class AnalfabetismoDAO {

    conexion conn = new conexion();

    //Insert
    public boolean insertar(Analfabetismo a) {
        String sql = "INSERT INTO analfabetismo VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            cargarParametros(ps, a);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error insertando: " + e.getMessage());
            return false;
        }
    }

    //Update
    public boolean actualizar(Analfabetismo a) {
        String sql = """
                UPDATE analfabetismo SET
                P3A5_NOA=?, P3A5_NOA_F=?, P3A5_NOA_M=?,
                P6A11_NOA=?, P6A11_NOAF=?, P6A11_NOAM=?,
                P12A14NOA=?, P12A14NOAF=?, P12A14NOAM=?,
                P8A14AN=?, P8A14AN_F=?, P8A14AN_M=?,
                P15YM_AN=?, P15YM_AN_F=?, P15YM_AN_M=?,
                P15YM_SE=?, P15YM_SE_F=?, P15YM_SE_M=?
                WHERE ENTIDAD=? AND MUN=? AND LOC=?
        """;

        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            // parámetros en orden correcto
            ps.setInt(1, a.getP3A5_NOA());
            ps.setInt(2, a.getP3A5_NOA_F());
            ps.setInt(3, a.getP3A5_NOA_M());

            ps.setInt(4, a.getP6A11_NOA());
            ps.setInt(5, a.getP6A11_NOAF());
            ps.setInt(6, a.getP6A11_NOAM());

            ps.setInt(7, a.getP12A14NOA());
            ps.setInt(8, a.getP12A14NOAF());
            ps.setInt(9, a.getP12A14NOAM());

            ps.setInt(10, a.getP8A14AN());
            ps.setInt(11, a.getP8A14AN_F());
            ps.setInt(12, a.getP8A14AN_M());

            ps.setInt(13, a.getP15YM_AN());
            ps.setInt(14, a.getP15YM_AN_F());
            ps.setInt(15, a.getP15YM_AN_M());

            ps.setInt(16, a.getP15YM_SE());
            ps.setInt(17, a.getP15YM_SE_F());
            ps.setInt(18, a.getP15YM_SE_M());

            ps.setInt(19, a.getENTIDAD());
            ps.setInt(20, a.getMUN());
            ps.setInt(21, a.getLOC());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error actualizando: " + e.getMessage());
            return false;
        }
    }

    //Delete
    public boolean borrar(int entidad, int mun, int loc) {
        String sql = "DELETE FROM analfabetismo WHERE ENTIDAD=? AND MUN=? AND LOC=?";

        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setInt(1, entidad);
            ps.setInt(2, mun);
            ps.setInt(3, loc);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error borrando: " + e.getMessage());
            return false;
        }
    }

    //select
    public List<Analfabetismo> obtenerTodos() {

        List<Analfabetismo> lista = new ArrayList<>();

        String sql = "SELECT * FROM analfabetismo LIMIT 200000";

        try (Connection cx = conn.Conectar();
             Statement st = cx.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Analfabetismo a = new Analfabetismo();

                a.setENTIDAD(rs.getInt("ENTIDAD"));
                a.setMUN(rs.getInt("MUN"));
                a.setLOC(rs.getInt("LOC"));
                a.setP3A5_NOA(rs.getInt("P3A5_NOA"));
                a.setP3A5_NOA_F(rs.getInt("P3A5_NOA_F"));
                a.setP3A5_NOA_M(rs.getInt("P3A5_NOA_M"));
                a.setP6A11_NOA(rs.getInt("P6A11_NOA"));
                a.setP6A11_NOAF(rs.getInt("P6A11_NOAF"));
                a.setP6A11_NOAM(rs.getInt("P6A11_NOAM"));
                a.setP12A14NOA(rs.getInt("P12A14NOA"));
                a.setP12A14NOAF(rs.getInt("P12A14NOAF"));
                a.setP12A14NOAM(rs.getInt("P12A14NOAM"));
                a.setP8A14AN(rs.getInt("P8A14AN"));
                a.setP8A14AN_F(rs.getInt("P8A14AN_F"));
                a.setP8A14AN_M(rs.getInt("P8A14AN_M"));
                a.setP15YM_AN(rs.getInt("P15YM_AN"));
                a.setP15YM_AN_F(rs.getInt("P15YM_AN_F"));
                a.setP15YM_AN_M(rs.getInt("P15YM_AN_M"));
                a.setP15YM_SE(rs.getInt("P15YM_SE"));
                a.setP15YM_SE_F(rs.getInt("P15YM_SE_F"));
                a.setP15YM_SE_M(rs.getInt("P15YM_SE_M"));

                lista.add(a);
            }

        } catch (SQLException e) {
            System.err.println("Error consultando: " + e.getMessage());
        }

        return lista;
    }

    //Un metodo auxiliar jiji
    private void cargarParametros(PreparedStatement ps, Analfabetismo a) throws SQLException {
        ps.setInt(1, a.getENTIDAD());
        ps.setInt(2, a.getMUN());
        ps.setInt(3, a.getLOC());

        ps.setInt(4, a.getP3A5_NOA());
        ps.setInt(5, a.getP3A5_NOA_F());
        ps.setInt(6, a.getP3A5_NOA_M());

        ps.setInt(7, a.getP6A11_NOA());
        ps.setInt(8, a.getP6A11_NOAF());
        ps.setInt(9, a.getP6A11_NOAM());

        ps.setInt(10, a.getP12A14NOA());
        ps.setInt(11, a.getP12A14NOAF());
        ps.setInt(12, a.getP12A14NOAM());

        ps.setInt(13, a.getP8A14AN());
        ps.setInt(14, a.getP8A14AN_F());
        ps.setInt(15, a.getP8A14AN_M());

        ps.setInt(16, a.getP15YM_AN());
        ps.setInt(17, a.getP15YM_AN_F());
        ps.setInt(18, a.getP15YM_AN_M());

        ps.setInt(19, a.getP15YM_SE());
        ps.setInt(20, a.getP15YM_SE_F());
        ps.setInt(21, a.getP15YM_SE_M());
    }
}

