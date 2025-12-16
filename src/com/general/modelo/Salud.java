/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.modelo;

/**
 *
 * @author kimye
 */
public class Salud {
    private int ENTIDAD;
    private int MUN;
    private int LOC;
    private int PSINDER;
    private int PDER_SS;
    private int PDER_IMSS;
    private int PDER_ISTE;
    private int PDER_ISTEE;
    private int PAFIL_PDOM;
    private int PDER_SEGP;
    private int PDER_IMSSB;
    private int PAFIL_IPRIV;
    private int PAFIL_OTRAI;
    
    public Salud(){}

    public Salud(int ENTIDAD, int MUN, int LOC, int PSINDER, int PDER_SS, int PDER_IMSS, int PDER_ISTE, int PDER_ISTEE, int PAFIL_PDOM, int PDER_SEGP, int PDER_IMSSB, int PAFIL_IPRIV, int PAFIL_OTRAI) {
        this.ENTIDAD = ENTIDAD;
        this.MUN = MUN;
        this.LOC = LOC;
        this.PSINDER = PSINDER;
        this.PDER_SS = PDER_SS;
        this.PDER_IMSS = PDER_IMSS;
        this.PDER_ISTE = PDER_ISTE;
        this.PDER_ISTEE = PDER_ISTEE;
        this.PAFIL_PDOM = PAFIL_PDOM;
        this.PDER_SEGP = PDER_SEGP;
        this.PDER_IMSSB = PDER_IMSSB;
        this.PAFIL_IPRIV = PAFIL_IPRIV;
        this.PAFIL_OTRAI = PAFIL_OTRAI;
    }

    public int getENTIDAD() {
        return ENTIDAD;
    }

    public void setENTIDAD(int ENTIDAD) {
        this.ENTIDAD = ENTIDAD;
    }

    public int getMUN() {
        return MUN;
    }

    public void setMUN(int MUN) {
        this.MUN = MUN;
    }

    public int getLOC() {
        return LOC;
    }

    public void setLOC(int LOC) {
        this.LOC = LOC;
    }

    public int getPSINDER() {
        return PSINDER;
    }

    public void setPSINDER(int PSINDER) {
        this.PSINDER = PSINDER;
    }

    public int getPDER_SS() {
        return PDER_SS;
    }

    public void setPDER_SS(int PDER_SS) {
        this.PDER_SS = PDER_SS;
    }

    public int getPDER_IMSS() {
        return PDER_IMSS;
    }

    public void setPDER_IMSS(int PDER_IMSS) {
        this.PDER_IMSS = PDER_IMSS;
    }

    public int getPDER_ISTE() {
        return PDER_ISTE;
    }

    public void setPDER_ISTE(int PDER_ISTE) {
        this.PDER_ISTE = PDER_ISTE;
    }

    public int getPDER_ISTEE() {
        return PDER_ISTEE;
    }

    public void setPDER_ISTEE(int PDER_ISTEE) {
        this.PDER_ISTEE = PDER_ISTEE;
    }

    public int getPAFIL_PDOM() {
        return PAFIL_PDOM;
    }

    public void setPAFIL_PDOM(int PAFIL_PDOM) {
        this.PAFIL_PDOM = PAFIL_PDOM;
    }

    public int getPDER_SEGP() {
        return PDER_SEGP;
    }

    public void setPDER_SEGP(int PDER_SEGP) {
        this.PDER_SEGP = PDER_SEGP;
    }

    public int getPDER_IMSSB() {
        return PDER_IMSSB;
    }

    public void setPDER_IMSSB(int PDER_IMSSB) {
        this.PDER_IMSSB = PDER_IMSSB;
    }

    public int getPAFIL_IPRIV() {
        return PAFIL_IPRIV;
    }

    public void setPAFIL_IPRIV(int PAFIL_IPRIV) {
        this.PAFIL_IPRIV = PAFIL_IPRIV;
    }

    public int getPAFIL_OTRAI() {
        return PAFIL_OTRAI;
    }

    public void setPAFIL_OTRAI(int PAFIL_OTRAI) {
        this.PAFIL_OTRAI = PAFIL_OTRAI;
    }
    
}
