/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.modelo;

/**
 *
 * @author kimye
 */
public class Diccionario {

    private String mnemonico;
    private String indicador;
    private String descripcion;
    private String rangos;
    private int longitud;

    public Diccionario() {
    }

    public Diccionario(String mnemonico, String indicador, String descripcion, String rangos, int longitud) {
        this.mnemonico = mnemonico;
        this.indicador = indicador;
        this.descripcion = descripcion;
        this.rangos = rangos;
        this.longitud = longitud;
    }

    public String getMnemonico() { 
        return mnemonico; 
    }
    public void setMnemonico(String mnemonico) { 
        this.mnemonico = mnemonico; 
    }
    public String getIndicador() { 
        return indicador; 
    }
    public void setIndicador(String indicador) { 
        this.indicador = indicador; 
    }

    public String getDescripcion() { 
        return descripcion; 
    }
    public void setDescripcion(String descripcion) { 
        this.descripcion = descripcion; 
    }
    public String getRangos() { 
        return rangos; 
    }
    public void setRangos(String rangos) { 
        this.rangos = rangos; 
    }
    public int getLongitud() { 
        return longitud; 
    }
    public void setLongitud(int longitud) { 
        this.longitud = longitud; 
    }
}
