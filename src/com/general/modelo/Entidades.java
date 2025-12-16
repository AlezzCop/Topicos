/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.modelo;

/**
 *
 * @author kimye
 */
public class Entidades {
    private int IDENTIDAD;
    private String NOM_ENTIDAD;
    private int POBTOT;
    private int POBFEM;
    private int POBMAS;
    
    public Entidades(){
    }
    public Entidades(int IDENTIDAD, String NOM_ENTIDAD, int POBTOT, int POBFEM, int POBMAS) {
        this.IDENTIDAD = IDENTIDAD;
        this.NOM_ENTIDAD = NOM_ENTIDAD;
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

    public String getNOM_ENTIDAD() {
        return NOM_ENTIDAD;
    }

    public void setNOM_ENTIDAD(String NOM_ENTIDAD) {
        this.NOM_ENTIDAD = NOM_ENTIDAD;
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
