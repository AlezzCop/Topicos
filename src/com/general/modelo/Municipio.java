/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.modelo;

/**
 *
 * @author kimye
 */
public class Municipio {
    private int IDENTIDAD;
    private int IDMUNICIPIO;
    private String NOM_MUNICIPIO;
    
    public Municipio(){}

    public Municipio(int IDENTIDAD, int IDMUNICIPIO, String NOM_MUNICIPIO) {
        this.IDENTIDAD = IDENTIDAD;
        this.IDMUNICIPIO = IDMUNICIPIO;
        this.NOM_MUNICIPIO = NOM_MUNICIPIO;
    }

    public int getIDENTIDAD() {
        return IDENTIDAD;
    }

    public void setIDENTIDAD(int IDENTIDAD) {
        this.IDENTIDAD = IDENTIDAD;
    }

    public int getIDMUNICIPIO() {
        return IDMUNICIPIO;
    }

    public void setIDMUNICIPIO(int IDMUNICIPIO) {
        this.IDMUNICIPIO = IDMUNICIPIO;
    }

    public String getNOM_MUNICIPIO() {
        return NOM_MUNICIPIO;
    }

    public void setNOM_MUNICIPIO(String NOM_MUNICIPIO) {
        this.NOM_MUNICIPIO = NOM_MUNICIPIO;
    }
    
}
