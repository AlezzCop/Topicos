/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.modelo;

/**
 *
 * @author kimye
 */
public class Analfabetismo {

    private int ENTIDAD;
    private int MUN;
    private int LOC;
    private int P3A5_NOA, P3A5_NOA_F, P3A5_NOA_M;
    private int P6A11_NOA, P6A11_NOAF, P6A11_NOAM;
    private int P12A14NOA, P12A14NOAF, P12A14NOAM;
    private int P8A14AN, P8A14AN_F, P8A14AN_M;
    private int P15YM_AN, P15YM_AN_F, P15YM_AN_M;
    private int P15YM_SE, P15YM_SE_F, P15YM_SE_M;

    public Analfabetismo() {}

    //Constructor
    public Analfabetismo(int ENTIDAD, int MUN, int LOC,int P3A5_NOA, int P3A5_NOA_F, int P3A5_NOA_M,int P6A11_NOA, int P6A11_NOAF, int P6A11_NOAM,int P12A14NOA, int P12A14NOAF, int P12A14NOAM,int P8A14AN, int P8A14AN_F, int P8A14AN_M,int P15YM_AN, int P15YM_AN_F, int P15YM_AN_M,int P15YM_SE, int P15YM_SE_F, int P15YM_SE_M) {
        this.ENTIDAD = ENTIDAD;
        this.MUN = MUN;
        this.LOC = LOC;
        this.P3A5_NOA = P3A5_NOA;
        this.P3A5_NOA_F = P3A5_NOA_F;
        this.P3A5_NOA_M = P3A5_NOA_M;
        this.P6A11_NOA = P6A11_NOA;
        this.P6A11_NOAF = P6A11_NOAF;
        this.P6A11_NOAM = P6A11_NOAM;
        this.P12A14NOA = P12A14NOA;
        this.P12A14NOAF = P12A14NOAF;
        this.P12A14NOAM = P12A14NOAM;
        this.P8A14AN = P8A14AN;
        this.P8A14AN_F = P8A14AN_F;
        this.P8A14AN_M = P8A14AN_M;
        this.P15YM_AN = P15YM_AN;
        this.P15YM_AN_F = P15YM_AN_F;
        this.P15YM_AN_M = P15YM_AN_M;
        this.P15YM_SE = P15YM_SE;
        this.P15YM_SE_F = P15YM_SE_F;
        this.P15YM_SE_M = P15YM_SE_M;
    }

    //GETTERS Y SETTERS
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

    public int getP3A5_NOA() {
        return P3A5_NOA;
    }

    public void setP3A5_NOA(int P3A5_NOA) {
        this.P3A5_NOA = P3A5_NOA;
    }

    public int getP3A5_NOA_F() {
        return P3A5_NOA_F;
    }

    public void setP3A5_NOA_F(int P3A5_NOA_F) {
        this.P3A5_NOA_F = P3A5_NOA_F;
    }

    public int getP3A5_NOA_M() {
        return P3A5_NOA_M;
    }

    public void setP3A5_NOA_M(int P3A5_NOA_M) {
        this.P3A5_NOA_M = P3A5_NOA_M;
    }

    public int getP6A11_NOA() {
        return P6A11_NOA;
    }

    public void setP6A11_NOA(int P6A11_NOA) {
        this.P6A11_NOA = P6A11_NOA;
    }

    public int getP6A11_NOAF() {
        return P6A11_NOAF;
    }

    public void setP6A11_NOAF(int P6A11_NOAF) {
        this.P6A11_NOAF = P6A11_NOAF;
    }

    public int getP6A11_NOAM() {
        return P6A11_NOAM;
    }

    public void setP6A11_NOAM(int P6A11_NOAM) {
        this.P6A11_NOAM = P6A11_NOAM;
    }

    public int getP12A14NOA() {
        return P12A14NOA;
    }

    public void setP12A14NOA(int P12A14NOA) {
        this.P12A14NOA = P12A14NOA;
    }

    public int getP12A14NOAF() {
        return P12A14NOAF;
    }

    public void setP12A14NOAF(int P12A14NOAF) {
        this.P12A14NOAF = P12A14NOAF;
    }

    public int getP12A14NOAM() {
        return P12A14NOAM;
    }

    public void setP12A14NOAM(int P12A14NOAM) {
        this.P12A14NOAM = P12A14NOAM;
    }

    public int getP8A14AN() {
        return P8A14AN;
    }

    public void setP8A14AN(int P8A14AN) {
        this.P8A14AN = P8A14AN;
    }

    public int getP8A14AN_F() {
        return P8A14AN_F;
    }

    public void setP8A14AN_F(int P8A14AN_F) {
        this.P8A14AN_F = P8A14AN_F;
    }

    public int getP8A14AN_M() {
        return P8A14AN_M;
    }

    public void setP8A14AN_M(int P8A14AN_M) {
        this.P8A14AN_M = P8A14AN_M;
    }

    public int getP15YM_AN() {
        return P15YM_AN;
    }

    public void setP15YM_AN(int P15YM_AN) {
        this.P15YM_AN = P15YM_AN;
    }

    public int getP15YM_AN_F() {
        return P15YM_AN_F;
    }

    public void setP15YM_AN_F(int P15YM_AN_F) {
        this.P15YM_AN_F = P15YM_AN_F;
    }

    public int getP15YM_AN_M() {
        return P15YM_AN_M;
    }

    public void setP15YM_AN_M(int P15YM_AN_M) {
        this.P15YM_AN_M = P15YM_AN_M;
    }

    public int getP15YM_SE() {
        return P15YM_SE;
    }

    public void setP15YM_SE(int P15YM_SE) {
        this.P15YM_SE = P15YM_SE;
    }

    public int getP15YM_SE_F() {
        return P15YM_SE_F;
    }

    public void setP15YM_SE_F(int P15YM_SE_F) {
        this.P15YM_SE_F = P15YM_SE_F;
    }

    public int getP15YM_SE_M() {
        return P15YM_SE_M;
    }

    public void setP15YM_SE_M(int P15YM_SE_M) {
        this.P15YM_SE_M = P15YM_SE_M;
    }

    void getP12A14NOA(int aInt) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
