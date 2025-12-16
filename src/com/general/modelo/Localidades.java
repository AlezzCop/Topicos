/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.modelo;

/**
 *
 * @author kimye
 */
public class Localidades {
    private int IDENTIDAD;
    private int IDMUNICIPIO;
    private int IDLOCALIDAD;
    private String NOM_LOC;
    private String LONGITUD;
    private String LATITUD;
    private int ALTITUD;
    private int POBTOT;
    private int POBFEM;
    private int POBMAS;
    
    
    public Localidades(){}

    public Localidades(int IDENTIDAD, int IDMUNICIPIO, int IDLOCALIDAD, String NOM_LOC, String LONGITUD, String LATITUD, int ALTITUD, int POBTOT, int POBFEM, int POBMAS) {
        this.IDENTIDAD = IDENTIDAD;
        this.IDMUNICIPIO = IDMUNICIPIO;
        this.IDLOCALIDAD = IDLOCALIDAD;
        this.NOM_LOC = NOM_LOC;
        this.LONGITUD = LONGITUD;
        this.LATITUD = LATITUD;
        this.ALTITUD = ALTITUD;
        this.POBTOT = POBTOT;
        this.POBFEM = POBFEM;
        this.POBMAS = POBMAS;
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

    public int getIDLOCALIDAD() {
        return IDLOCALIDAD;
    }

    public void setIDLOCALIDAD(int IDLOCALIDAD) {
        this.IDLOCALIDAD = IDLOCALIDAD;
    }

    public String getNOM_LOC() {
        return NOM_LOC;
    }

    public void setNOM_LOC(String NOM_LOC) {
        this.NOM_LOC = NOM_LOC;
    }

    public String getLONGITUD() {
        return LONGITUD;
    }

    public void setLONGITUD(String LONGITUD) {
        this.LONGITUD = LONGITUD;
    }

    public String getLATITUD() {
        return LATITUD;
    }

    public void setLATITUD(String LATITUD) {
        this.LATITUD = LATITUD;
    }

    public int getALTITUD() {
        return ALTITUD;
    }

    public void setALTITUD(int ALTITUD) {
        this.ALTITUD = ALTITUD;
    }

    public int getPOBTOT() {
        return POBTOT;
    }

    public void setPOBTOT(int POBTOT) {
        this.POBTOT = POBTOT;
    }

    public int getPOBFEM() {
        return POBFEM;
    }

    public void setPOBFEM(int POBFEM) {
        this.POBFEM = POBFEM;
    }

    public int getPOBMAS() {
        return POBMAS;
    }

    public void setPOBMAS(int POBMAS) {
        this.POBMAS = POBMAS;
    }
    
}
