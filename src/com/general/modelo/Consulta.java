/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.modelo;

/**
 *
 * @author kimye
 */
public class Consulta {

    private int id;
    private String descripcion;
    private String sql;

    public Consulta(int id, String descripcion, String sql) {
        this.id = id;
        this.descripcion = descripcion;
        this.sql = sql;
    }

    public int getId() { return id; }
    public String getDescripcion() { return descripcion; }
    public String getSql() { return sql; }
}

