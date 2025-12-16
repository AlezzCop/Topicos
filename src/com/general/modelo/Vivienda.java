/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.modelo;

/**
 *
 * @author kimye
 */
public class Vivienda {
    private int ENTIDAD;
    private int MUN;
    private int LOC;
    private int VIVTOT;
    private int TVIVHAB;
    private int TVIVPAR;
    private int VIVPAR_HAB;
    private int VIVPARH_CV;
    private int TVIVPARHAB;
    private int VIVPAR_DES;
    private int VIVPAR_UT;
    private int OCUPVIVPAR;
    
    public Vivienda(){}

    public Vivienda(int ENTIDAD, int MUN, int LOC, int VIVTOT, int TVIVHAB, int TVIVPAR, int VIVPAR_HAB, int VIVPARH_CV, int TVIVPARHAB, int VIVPAR_DES, int VIVPAR_UT, int OCUPVIVPAR) {
        this.ENTIDAD = ENTIDAD;
        this.MUN = MUN;
        this.LOC = LOC;
        this.VIVTOT = VIVTOT;
        this.TVIVHAB = TVIVHAB;
        this.TVIVPAR = TVIVPAR;
        this.VIVPAR_HAB = VIVPAR_HAB;
        this.VIVPARH_CV = VIVPARH_CV;
        this.TVIVPARHAB = TVIVPARHAB;
        this.VIVPAR_DES = VIVPAR_DES;
        this.VIVPAR_UT = VIVPAR_UT;
        this.OCUPVIVPAR = OCUPVIVPAR;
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

    public int getVIVTOT() {
        return VIVTOT;
    }

    public void setVIVTOT(int VIVTOT) {
        this.VIVTOT = VIVTOT;
    }

    public int getTVIVHAB() {
        return TVIVHAB;
    }

    public void setTVIVHAB(int TVIVHAB) {
        this.TVIVHAB = TVIVHAB;
    }

    public int getTVIVPAR() {
        return TVIVPAR;
    }

    public void setTVIVPAR(int TVIVPAR) {
        this.TVIVPAR = TVIVPAR;
    }

    public int getVIVPAR_HAB() {
        return VIVPAR_HAB;
    }

    public void setVIVPAR_HAB(int VIVPAR_HAB) {
        this.VIVPAR_HAB = VIVPAR_HAB;
    }

    public int getVIVPARH_CV() {
        return VIVPARH_CV;
    }

    public void setVIVPARH_CV(int VIVPARH_CV) {
        this.VIVPARH_CV = VIVPARH_CV;
    }

    public int getTVIVPARHAB() {
        return TVIVPARHAB;
    }

    public void setTVIVPARHAB(int TVIVPARHAB) {
        this.TVIVPARHAB = TVIVPARHAB;
    }

    public int getVIVPAR_DES() {
        return VIVPAR_DES;
    }

    public void setVIVPAR_DES(int VIVPAR_DES) {
        this.VIVPAR_DES = VIVPAR_DES;
    }

    public int getVIVPAR_UT() {
        return VIVPAR_UT;
    }

    public void setVIVPAR_UT(int VIVPAR_UT) {
        this.VIVPAR_UT = VIVPAR_UT;
    }

    public int getOCUPVIVPAR() {
        return OCUPVIVPAR;
    }

    public void setOCUPVIVPAR(int OCUPVIVPAR) {
        this.OCUPVIVPAR = OCUPVIVPAR;
    }
    
}
