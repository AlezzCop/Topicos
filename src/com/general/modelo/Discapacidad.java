/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.modelo;

/**
 *
 * @author kimye
 */
public class Discapacidad {
        private int ENTIDAD;
        private int MUN;
        private int LOC;
        private int PCON_DISC;
        private int PCDISC_MOT;
        private int PCDISC_VIS;
        private int PCDISC_LENG;
        private int PCDISC_AUD;
        private int PCDISC_MOT2;
        private int PCDISC_MEN;
        private int PCON_LIMI;
        private int PCLIM_CSB;
        private int PCLIM_VIS;
        private int PCLIM_HACO;
        private int PCLIM_OAUD;
        private int PCLIM_MOT2;
        private int PCLIM_RE_CO;
        private int PCLIM_PMEN;
        private int PSIND_LIM;
    
    public Discapacidad(){}

    public Discapacidad(int ENTIDAD, int MUN, int LOC, int PCON_DISC, int PCDISC_MOT, int PCDISC_VIS, int PCDISC_LENG, int PCDISC_AUD, int PCDISC_MOT2, int PCDISC_MEN, int PCON_LIMI, int PCLIM_CSB, int PCLIM_VIS, int PCLIM_HACO, int PCLIM_OAUD, int PCLIM_MOT2, int PCLIM_RE_CO, int PCLIM_PMEN, int PSIND_LIM) {
        this.ENTIDAD = ENTIDAD;
        this.MUN = MUN;
        this.LOC = LOC;
        this.PCON_DISC = PCON_DISC;
        this.PCDISC_MOT = PCDISC_MOT;
        this.PCDISC_VIS = PCDISC_VIS;
        this.PCDISC_LENG = PCDISC_LENG;
        this.PCDISC_AUD = PCDISC_AUD;
        this.PCDISC_MOT2 = PCDISC_MOT2;
        this.PCDISC_MEN = PCDISC_MEN;
        this.PCON_LIMI = PCON_LIMI;
        this.PCLIM_CSB = PCLIM_CSB;
        this.PCLIM_VIS = PCLIM_VIS;
        this.PCLIM_HACO = PCLIM_HACO;
        this.PCLIM_OAUD = PCLIM_OAUD;
        this.PCLIM_MOT2 = PCLIM_MOT2;
        this.PCLIM_RE_CO = PCLIM_RE_CO;
        this.PCLIM_PMEN = PCLIM_PMEN;
        this.PSIND_LIM = PSIND_LIM;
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

    public int getPCON_DISC() {
        return PCON_DISC;
    }

    public void setPCON_DISC(int PCON_DISC) {
        this.PCON_DISC = PCON_DISC;
    }

    public int getPCDISC_MOT() {
        return PCDISC_MOT;
    }

    public void setPCDISC_MOT(int PCDISC_MOT) {
        this.PCDISC_MOT = PCDISC_MOT;
    }

    public int getPCDISC_VIS() {
        return PCDISC_VIS;
    }

    public void setPCDISC_VIS(int PCDISC_VIS) {
        this.PCDISC_VIS = PCDISC_VIS;
    }

    public int getPCDISC_LENG() {
        return PCDISC_LENG;
    }

    public void setPCDISC_LENG(int PCDISC_LENG) {
        this.PCDISC_LENG = PCDISC_LENG;
    }

    public int getPCDISC_AUD() {
        return PCDISC_AUD;
    }

    public void setPCDISC_AUD(int PCDISC_AUD) {
        this.PCDISC_AUD = PCDISC_AUD;
    }

    public int getPCDISC_MOT2() {
        return PCDISC_MOT2;
    }

    public void setPCDISC_MOT2(int PCDISC_MOT2) {
        this.PCDISC_MOT2 = PCDISC_MOT2;
    }

    public int getPCDISC_MEN() {
        return PCDISC_MEN;
    }

    public void setPCDISC_MEN(int PCDISC_MEN) {
        this.PCDISC_MEN = PCDISC_MEN;
    }

    public int getPCON_LIMI() {
        return PCON_LIMI;
    }

    public void setPCON_LIMI(int PCON_LIMI) {
        this.PCON_LIMI = PCON_LIMI;
    }

    public int getPCLIM_CSB() {
        return PCLIM_CSB;
    }

    public void setPCLIM_CSB(int PCLIM_CSB) {
        this.PCLIM_CSB = PCLIM_CSB;
    }

    public int getPCLIM_VIS() {
        return PCLIM_VIS;
    }

    public void setPCLIM_VIS(int PCLIM_VIS) {
        this.PCLIM_VIS = PCLIM_VIS;
    }

    public int getPCLIM_HACO() {
        return PCLIM_HACO;
    }

    public void setPCLIM_HACO(int PCLIM_HACO) {
        this.PCLIM_HACO = PCLIM_HACO;
    }

    public int getPCLIM_OAUD() {
        return PCLIM_OAUD;
    }

    public void setPCLIM_OAUD(int PCLIM_OAUD) {
        this.PCLIM_OAUD = PCLIM_OAUD;
    }

    public int getPCLIM_MOT2() {
        return PCLIM_MOT2;
    }

    public void setPCLIM_MOT2(int PCLIM_MOT2) {
        this.PCLIM_MOT2 = PCLIM_MOT2;
    }

    public int getPCLIM_RE_CO() {
        return PCLIM_RE_CO;
    }

    public void setPCLIM_RE_CO(int PCLIM_RE_CO) {
        this.PCLIM_RE_CO = PCLIM_RE_CO;
    }

    public int getPCLIM_PMEN() {
        return PCLIM_PMEN;
    }

    public void setPCLIM_PMEN(int PCLIM_PMEN) {
        this.PCLIM_PMEN = PCLIM_PMEN;
    }

    public int getPSIND_LIM() {
        return PSIND_LIM;
    }

    public void setPSIND_LIM(int PSIND_LIM) {
        this.PSIND_LIM = PSIND_LIM;
    }
}
