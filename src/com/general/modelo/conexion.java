/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.modelo;

/**
 *
 * @author kimye
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
public class conexion {
     String bd = "bdinegi2020?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    String url = "jdbc:mysql://127.0.0.1:3306/";   // base
    String user = "Profesora";
    String password = "Profesora05";
    String driver = "com.mysql.cj.jdbc.Driver";
    Connection cx;

    public conexion() {

    }

    public Connection Conectar() {
        try {
            Class.forName(driver);
            // NO cambia la lógica: sigue siendo url + bd
            cx = DriverManager.getConnection(url + bd, user, password);
            System.out.println("Conectado a: " + (url + bd));
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
        return cx;
    }

    public void Desconectar() {
        try {
            if (cx != null && !cx.isClosed()) {
                cx.close();
                System.out.println("Conexión cerrada.");
            }
        } catch (SQLException ex) {
            Logger.getLogger(conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
