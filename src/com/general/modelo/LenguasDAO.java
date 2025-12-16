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

public class LenguasDAO {

    conexion conn = new conexion();

    // INSERT
    public boolean insertar(Lenguas l) {
        String sql = "INSERT INTO lenguas (" +
                "ENTIDAD,MUN,LOC," +
                "P3YM_HLI,P3YM_HLI_F,P3YM_HLI_M," +
                "P3HLINHE,P3HLINHE_F,P3HLINHE_M," +
                "P3HLI_HE,P3HLI_HE_F,P3HLI_HE_M," +
                "P5_HLI,P5_HLI_NHE,P5_HLI_HE," +
                "PHOG_IND," +
                "POB_AFRO,POB_AFRO_F,POB_AFRO_M" +
                ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try(Connection cx = conn.Conectar();
            PreparedStatement ps = cx.prepareStatement(sql)){

            cargarParametros(ps,l);
            return ps.executeUpdate() > 0;

        }catch(SQLException ex){
            System.err.println("Error insertando lenguas: " + ex.getMessage());
            return false;
        }
    }

    // UPDATE por clave compuesta
    public boolean actualizar(Lenguas l) {
        String sql = "UPDATE lenguas SET " +
                "P3YM_HLI=?,P3YM_HLI_F=?,P3YM_HLI_M=?, " +
                "P3HLINHE=?,P3HLINHE_F=?,P3HLINHE_M=?, " +
                "P3HLI_HE=?,P3HLI_HE_F=?,P3HLI_HE_M=?, " +
                "P5_HLI=?,P5_HLI_NHE=?,P5_HLI_HE=?, " +
                "PHOG_IND=?, " +
                "POB_AFRO=?,POB_AFRO_F=?,POB_AFRO_M=? " +
                "WHERE ENTIDAD=? AND MUN=? AND LOC=?";

        try(Connection cx = conn.Conectar();
            PreparedStatement ps = cx.prepareStatement(sql)){

            // Campos que SÍ se actualizan:
            ps.setInt(1, l.getP3YM_HLI());
            ps.setInt(2, l.getP3YM_HLI_F());
            ps.setInt(3, l.getP3YM_HLI_M());
            ps.setInt(4, l.getP3HLINHE());
            ps.setInt(5, l.getP3HLINHE_F());
            ps.setInt(6, l.getP3HLINHE_M());
            ps.setInt(7, l.getP3HLI_HE());
            ps.setInt(8, l.getP3HLI_HE_F());
            ps.setInt(9, l.getP3HLI_HE_M());
            ps.setInt(10, l.getP5_HLI());
            ps.setInt(11, l.getP5_HLI_NHE());
            ps.setInt(12, l.getP5_HLI_HE());
            ps.setInt(13, l.getPHOG_IND());
            ps.setInt(14,l.getPOB_AFRO());
            ps.setInt(15,l.getPOB_AFRO_F());
            ps.setInt(16,l.getPOB_AFRO_M());

            // 👇 Clave compuesta (NO se actualiza)
            ps.setInt(17, l.getENTIDAD());
            ps.setInt(18, l.getMUN());
            ps.setInt(19, l.getLOC());

            return ps.executeUpdate() > 0;

        }catch(SQLException ex){
            System.err.println("Error actualizando lenguas: " + ex.getMessage());
            return false;
        }
    }

    // DELETE clave compuesta
    public boolean borrar(int entidad, int mun, int loc){
        String sql = "DELETE FROM lenguas WHERE ENTIDAD=? AND MUN=? AND LOC=?";
        try(Connection cx = conn.Conectar();
            PreparedStatement ps = cx.prepareStatement(sql)){

            ps.setInt(1,entidad);
            ps.setInt(2,mun);
            ps.setInt(3,loc);

            return ps.executeUpdate() > 0;

        }catch(SQLException ex){
            System.err.println("Error borrando lenguas: " + ex.getMessage());
            return false;
        }
    }

    // SELECT ALL
    public List<Lenguas> obtenerTodos(){
        List<Lenguas> lista = new ArrayList<>();
        String sql = "SELECT * FROM lenguas";

        try(Connection cx = conn.Conectar();
            Statement st = cx.createStatement();
            ResultSet rs = st.executeQuery(sql)){

            while(rs.next()){
                Lenguas l = new Lenguas();

                l.setENTIDAD(rs.getInt("ENTIDAD"));
                l.setMUN(rs.getInt("MUN"));
                l.setLOC(rs.getInt("LOC"));

                l.setP3YM_HLI(rs.getInt("P3YM_HLI"));
                l.setP3YM_HLI_F(rs.getInt("P3YM_HLI_F"));
                l.setP3YM_HLI_M(rs.getInt("P3YM_HLI_M"));

                l.setP3HLINHE(rs.getInt("P3HLINHE"));
                l.setP3HLINHE_F(rs.getInt("P3HLINHE_F"));
                l.setP3HLINHE_M(rs.getInt("P3HLINHE_M"));

                l.setP3HLI_HE(rs.getInt("P3HLI_HE"));
                l.setP3HLI_HE_F(rs.getInt("P3HLI_HE_F"));
                l.setP3HLI_HE_M(rs.getInt("P3HLI_HE_M"));

                l.setP5_HLI(rs.getInt("P5_HLI"));
                l.setP5_HLI_NHE(rs.getInt("P5_HLI_NHE"));
                l.setP5_HLI_HE(rs.getInt("P5_HLI_HE"));

                l.setPHOG_IND(rs.getInt("PHOG_IND"));

                l.setPOB_AFRO(rs.getInt("POB_AFRO"));
                l.setPOB_AFRO_F(rs.getInt("POB_AFRO_F"));
                l.setPOB_AFRO_M(rs.getInt("POB_AFRO_M"));

                lista.add(l);
            }

        }catch(SQLException ex){
            System.err.println("Error consultando lenguas: " + ex.getMessage());
        }

        return lista;
    }

    // Helper para INSERT
    private void cargarParametros(PreparedStatement ps, Lenguas l) throws SQLException {
        ps.setInt(1, l.getENTIDAD());
        ps.setInt(2, l.getMUN());
        ps.setInt(3, l.getLOC());

        ps.setInt(4, l.getP3YM_HLI());
        ps.setInt(5, l.getP3YM_HLI_F());
        ps.setInt(6, l.getP3YM_HLI_M());

        ps.setInt(7, l.getP3HLINHE());
        ps.setInt(8, l.getP3HLINHE_F());
        ps.setInt(9, l.getP3HLINHE_M());

        ps.setInt(10, l.getP3HLI_HE());
        ps.setInt(11, l.getP3HLI_HE_F());
        ps.setInt(12, l.getP3HLI_HE_M());

        ps.setInt(13, l.getP5_HLI());
        ps.setInt(14, l.getP5_HLI_NHE());
        ps.setInt(15, l.getP5_HLI_HE());

        ps.setInt(16, l.getPHOG_IND());

        ps.setInt(17, l.getPOB_AFRO());
        ps.setInt(18, l.getPOB_AFRO_F());
        ps.setInt(19, l.getPOB_AFRO_M());
    }
}

