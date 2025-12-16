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

public class DiccionarioDAO {

    conexion conn = new conexion();

    // INSERTAR
    public boolean insertar(Diccionario d) {
        String sql = "INSERT INTO diccionario (MNEMONICO, INDICADOR, DESCRIPCION, RANGOS, LONGITUD) VALUES (?,?,?,?,?)";

        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            cargarParametros(ps, d);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error insertando: " + e.getMessage());
            return false;
        }
    }

    // ACTUALIZAR
    public boolean actualizar(Diccionario d) {

        String sql = """
                UPDATE diccionario SET
                INDICADOR=?, DESCRIPCION=?, RANGOS=?, LONGITUD=?
                WHERE MNEMONICO=?;
                """;

        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setString(1, d.getIndicador());
            ps.setString(2, d.getDescripcion());
            ps.setString(3, d.getRangos());
            ps.setInt(4, d.getLongitud());
            ps.setString(5, d.getMnemonico());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error actualizando: " + e.getMessage());
            return false;
        }
    }

    // BORRAR
    public boolean borrar(String mnemonico) {

        String sql = "DELETE FROM diccionario WHERE MNEMONICO=?";

        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql)) {

            ps.setString(1, mnemonico);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error borrando: " + e.getMessage());
            return false;
        }
    }

    // CONSULTAR TODO
    public List<Diccionario> obtenerTodos() {

        List<Diccionario> lista = new ArrayList<>();

        String sql = "SELECT * FROM diccionario";

        try (Connection cx = conn.Conectar();
             PreparedStatement ps = cx.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Diccionario d = new Diccionario();

                d.setMnemonico(rs.getString("MNEMONICO"));
                d.setIndicador(rs.getString("INDICADOR"));
                d.setDescripcion(rs.getString("DESCRIPCION"));
                d.setRangos(rs.getString("RANGOS"));
                d.setLongitud(rs.getInt("LONGITUD"));

                lista.add(d);
            }

        } catch (SQLException e) {
            System.out.println("Error consultando: " + e.getMessage());
        }

        return lista;
    }
    private void cargarParametros(PreparedStatement ps, Diccionario d) throws SQLException {
        ps.setString(1, d.getMnemonico());
            ps.setString(2, d.getIndicador());
            ps.setString(3, d.getDescripcion());
            ps.setString(4, d.getRangos());
            ps.setInt(5, d.getLongitud());
    
    }
}
