/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.general.modelo;

/**
 *
 * @author kimye
 */
public class Edades {
    private int ENTIDAD;
    private int MUN;
    private int LOC;
    private int P_0A4;
    private int P_0A4_F;
    private int P_0A4_M;
    private int P_5A9;
    private int P_5A9_F;
    private int P_5A9_M;
    private int P_10A14;
    private int P_10A14_F;
    private int P_10A14_M;
    private int P_15A19;
    private int P_15A19_F;
    private int P_15A19_M;
    private int P_20A24;
    private int P_20A24_F;
    private int P_20A24_M;
    private int P_25A29;
    private int P_25A29_F;
    private int P_25A29_M;
    private int P_30A34;
    private int P_30A34_F;
    private int P_30A34_M;
    private int P_35A39;
    private int P_35A39_F;
    private int P_35A39_M;
    private int P_40A44;
    private int P_40A44_F;
    private int P_40A44_M;
    private int P_45A49;
    private int P_45A49_F;
    private int P_45A49_M;
    private int P_50A54;
    private int P_50A54_F;
    private int P_50A54_M;
    private int P_55A59;
    private int P_55A59_F;
    private int P_55A59_M;
    private int P_60A64;
    private int P_60A64_F;
    private int P_60A64_M;
    private int P_65A69;
    private int P_65A69_F;
    private int P_65A69_M;
    private int P_70A74;
    private int P_70A74_F;
    private int P_70A74_M;
    private int P_75A79;
    private int P_75A79_F;
    private int P_75A79_M;
    private int P_80A84;
    private int P_80A84_F;
    private int P_80A84_M;
    private int P_85YMAS;
    private int P_85YMAS_F;
    private int P_85YMAS_M;
    
    public Edades(){}

    public Edades(int[] vals) {
        if (vals == null || vals.length < 60) return;
        int i = 0;
        this.ENTIDAD = vals[i++]; 
        this.MUN = vals[i++]; 
        this.LOC = vals[i++];
        this.P_0A4 = vals[i++]; 
        this.P_0A4_F = vals[i++]; 
        this.P_0A4_M = vals[i++];
        this.P_5A9 = vals[i++]; 
        this.P_5A9_F = vals[i++]; 
        this.P_5A9_M = vals[i++];
        this.P_10A14 = vals[i++]; 
        this.P_10A14_F = vals[i++]; 
        this.P_10A14_M = vals[i++];
        this.P_15A19 = vals[i++]; 
        this.P_15A19_F = vals[i++]; 
        this.P_15A19_M = vals[i++];
        this.P_20A24 = vals[i++]; 
        this.P_20A24_F = vals[i++]; 
        this.P_20A24_M = vals[i++];
        this.P_25A29 = vals[i++]; 
        this.P_25A29_F = vals[i++]; 
        this.P_25A29_M = vals[i++];
        this.P_30A34 = vals[i++]; 
        this.P_30A34_F = vals[i++]; 
        this.P_30A34_M = vals[i++];
        this.P_35A39 = vals[i++]; 
        this.P_35A39_F = vals[i++]; 
        this.P_35A39_M = vals[i++];
        this.P_40A44 = vals[i++]; 
        this.P_40A44_F = vals[i++]; 
        this.P_40A44_M = vals[i++];
        this.P_45A49 = vals[i++]; 
        this.P_45A49_F = vals[i++]; 
        this.P_45A49_M = vals[i++];
        this.P_50A54 = vals[i++]; 
        this.P_50A54_F = vals[i++]; 
        this.P_50A54_M = vals[i++];
        this.P_55A59 = vals[i++]; 
        this.P_55A59_F = vals[i++]; 
        this.P_55A59_M = vals[i++];
        this.P_60A64 = vals[i++]; 
        this.P_60A64_F = vals[i++]; 
        this.P_60A64_M = vals[i++];
        this.P_65A69 = vals[i++]; 
        this.P_65A69_F = vals[i++]; 
        this.P_65A69_M = vals[i++];
        this.P_70A74 = vals[i++]; 
        this.P_70A74_F = vals[i++]; 
        this.P_70A74_M = vals[i++];
        this.P_75A79 = vals[i++]; 
        this.P_75A79_F = vals[i++]; 
        this.P_75A79_M = vals[i++];
        this.P_80A84 = vals[i++]; 
        this.P_80A84_F = vals[i++]; 
        this.P_80A84_M = vals[i++];
        this.P_85YMAS = vals[i++]; 
        this.P_85YMAS_F = vals[i++]; 
        this.P_85YMAS_M = vals[i++];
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

    public int getP_0A4() {
        return P_0A4;
    }

    public void setP_0A4(int P_0A4) {
        this.P_0A4 = P_0A4;
    }

    public int getP_0A4_F() {
        return P_0A4_F;
    }

    public void setP_0A4_F(int P_0A4_F) {
        this.P_0A4_F = P_0A4_F;
    }

    public int getP_0A4_M() {
        return P_0A4_M;
    }

    public void setP_0A4_M(int P_0A4_M) {
        this.P_0A4_M = P_0A4_M;
    }

    public int getP_5A9() {
        return P_5A9;
    }

    public void setP_5A9(int P_5A9) {
        this.P_5A9 = P_5A9;
    }

    public int getP_5A9_F() {
        return P_5A9_F;
    }

    public void setP_5A9_F(int P_5A9_F) {
        this.P_5A9_F = P_5A9_F;
    }

    public int getP_5A9_M() {
        return P_5A9_M;
    }

    public void setP_5A9_M(int P_5A9_M) {
        this.P_5A9_M = P_5A9_M;
    }

    public int getP_10A14() {
        return P_10A14;
    }

    public void setP_10A14(int P_10A14) {
        this.P_10A14 = P_10A14;
    }

    public int getP_10A14_F() {
        return P_10A14_F;
    }

    public void setP_10A14_F(int P_10A14_F) {
        this.P_10A14_F = P_10A14_F;
    }

    public int getP_10A14_M() {
        return P_10A14_M;
    }

    public void setP_10A14_M(int P_10A14_M) {
        this.P_10A14_M = P_10A14_M;
    }

    public int getP_15A19() {
        return P_15A19;
    }

    public void setP_15A19(int P_15A19) {
        this.P_15A19 = P_15A19;
    }

    public int getP_15A19_F() {
        return P_15A19_F;
    }

    public void setP_15A19_F(int P_15A19_F) {
        this.P_15A19_F = P_15A19_F;
    }

    public int getP_15A19_M() {
        return P_15A19_M;
    }

    public void setP_15A19_M(int P_15A19_M) {
        this.P_15A19_M = P_15A19_M;
    }

    public int getP_20A24() {
        return P_20A24;
    }

    public void setP_20A24(int P_20A24) {
        this.P_20A24 = P_20A24;
    }

    public int getP_20A24_F() {
        return P_20A24_F;
    }

    public void setP_20A24_F(int P_20A24_F) {
        this.P_20A24_F = P_20A24_F;
    }

    public int getP_20A24_M() {
        return P_20A24_M;
    }

    public void setP_20A24_M(int P_20A24_M) {
        this.P_20A24_M = P_20A24_M;
    }

    public int getP_25A29() {
        return P_25A29;
    }

    public void setP_25A29(int P_25A29) {
        this.P_25A29 = P_25A29;
    }

    public int getP_25A29_F() {
        return P_25A29_F;
    }

    public void setP_25A29_F(int P_25A29_F) {
        this.P_25A29_F = P_25A29_F;
    }

    public int getP_25A29_M() {
        return P_25A29_M;
    }

    public void setP_25A29_M(int P_25A29_M) {
        this.P_25A29_M = P_25A29_M;
    }

    public int getP_30A34() {
        return P_30A34;
    }

    public void setP_30A34(int P_30A34) {
        this.P_30A34 = P_30A34;
    }

    public int getP_30A34_F() {
        return P_30A34_F;
    }

    public void setP_30A34_F(int P_30A34_F) {
        this.P_30A34_F = P_30A34_F;
    }

    public int getP_30A34_M() {
        return P_30A34_M;
    }

    public void setP_30A34_M(int P_30A34_M) {
        this.P_30A34_M = P_30A34_M;
    }

    public int getP_35A39() {
        return P_35A39;
    }

    public void setP_35A39(int P_35A39) {
        this.P_35A39 = P_35A39;
    }

    public int getP_35A39_F() {
        return P_35A39_F;
    }

    public void setP_35A39_F(int P_35A39_F) {
        this.P_35A39_F = P_35A39_F;
    }

    public int getP_35A39_M() {
        return P_35A39_M;
    }

    public void setP_35A39_M(int P_35A39_M) {
        this.P_35A39_M = P_35A39_M;
    }

    public int getP_40A44() {
        return P_40A44;
    }

    public void setP_40A44(int P_40A44) {
        this.P_40A44 = P_40A44;
    }

    public int getP_40A44_F() {
        return P_40A44_F;
    }

    public void setP_40A44_F(int P_40A44_F) {
        this.P_40A44_F = P_40A44_F;
    }

    public int getP_40A44_M() {
        return P_40A44_M;
    }

    public void setP_40A44_M(int P_40A44_M) {
        this.P_40A44_M = P_40A44_M;
    }

    public int getP_45A49() {
        return P_45A49;
    }

    public void setP_45A49(int P_45A49) {
        this.P_45A49 = P_45A49;
    }

    public int getP_45A49_F() {
        return P_45A49_F;
    }

    public void setP_45A49_F(int P_45A49_F) {
        this.P_45A49_F = P_45A49_F;
    }

    public int getP_45A49_M() {
        return P_45A49_M;
    }

    public void setP_45A49_M(int P_45A49_M) {
        this.P_45A49_M = P_45A49_M;
    }

    public int getP_50A54() {
        return P_50A54;
    }

    public void setP_50A54(int P_50A54) {
        this.P_50A54 = P_50A54;
    }

    public int getP_50A54_F() {
        return P_50A54_F;
    }

    public void setP_50A54_F(int P_50A54_F) {
        this.P_50A54_F = P_50A54_F;
    }

    public int getP_50A54_M() {
        return P_50A54_M;
    }

    public void setP_50A54_M(int P_50A54_M) {
        this.P_50A54_M = P_50A54_M;
    }

    public int getP_55A59() {
        return P_55A59;
    }

    public void setP_55A59(int P_55A59) {
        this.P_55A59 = P_55A59;
    }

    public int getP_55A59_F() {
        return P_55A59_F;
    }

    public void setP_55A59_F(int P_55A59_F) {
        this.P_55A59_F = P_55A59_F;
    }

    public int getP_55A59_M() {
        return P_55A59_M;
    }

    public void setP_55A59_M(int P_55A59_M) {
        this.P_55A59_M = P_55A59_M;
    }

    public int getP_60A64() {
        return P_60A64;
    }

    public void setP_60A64(int P_60A64) {
        this.P_60A64 = P_60A64;
    }

    public int getP_60A64_F() {
        return P_60A64_F;
    }

    public void setP_60A64_F(int P_60A64_F) {
        this.P_60A64_F = P_60A64_F;
    }

    public int getP_60A64_M() {
        return P_60A64_M;
    }

    public void setP_60A64_M(int P_60A64_M) {
        this.P_60A64_M = P_60A64_M;
    }

    public int getP_65A69() {
        return P_65A69;
    }

    public void setP_65A69(int P_65A69) {
        this.P_65A69 = P_65A69;
    }

    public int getP_65A69_F() {
        return P_65A69_F;
    }

    public void setP_65A69_F(int P_65A69_F) {
        this.P_65A69_F = P_65A69_F;
    }

    public int getP_65A69_M() {
        return P_65A69_M;
    }

    public void setP_65A69_M(int P_65A69_M) {
        this.P_65A69_M = P_65A69_M;
    }

    public int getP_70A74() {
        return P_70A74;
    }

    public void setP_70A74(int P_70A74) {
        this.P_70A74 = P_70A74;
    }

    public int getP_70A74_F() {
        return P_70A74_F;
    }

    public void setP_70A74_F(int P_70A74_F) {
        this.P_70A74_F = P_70A74_F;
    }

    public int getP_70A74_M() {
        return P_70A74_M;
    }

    public void setP_70A74_M(int P_70A74_M) {
        this.P_70A74_M = P_70A74_M;
    }

    public int getP_75A79() {
        return P_75A79;
    }

    public void setP_75A79(int P_75A79) {
        this.P_75A79 = P_75A79;
    }

    public int getP_75A79_F() {
        return P_75A79_F;
    }

    public void setP_75A79_F(int P_75A79_F) {
        this.P_75A79_F = P_75A79_F;
    }

    public int getP_75A79_M() {
        return P_75A79_M;
    }

    public void setP_75A79_M(int P_75A79_M) {
        this.P_75A79_M = P_75A79_M;
    }

    public int getP_80A84() {
        return P_80A84;
    }

    public void setP_80A84(int P_80A84) {
        this.P_80A84 = P_80A84;
    }

    public int getP_80A84_F() {
        return P_80A84_F;
    }

    public void setP_80A84_F(int P_80A84_F) {
        this.P_80A84_F = P_80A84_F;
    }

    public int getP_80A84_M() {
        return P_80A84_M;
    }

    public void setP_80A84_M(int P_80A84_M) {
        this.P_80A84_M = P_80A84_M;
    }

    public int getP_85YMAS() {
        return P_85YMAS;
    }

    public void setP_85YMAS(int P_85YMAS) {
        this.P_85YMAS = P_85YMAS;
    }

    public int getP_85YMAS_F() {
        return P_85YMAS_F;
    }

    public void setP_85YMAS_F(int P_85YMAS_F) {
        this.P_85YMAS_F = P_85YMAS_F;
    }

    public int getP_85YMAS_M() {
        return P_85YMAS_M;
    }

    public void setP_85YMAS_M(int P_85YMAS_M) {
        this.P_85YMAS_M = P_85YMAS_M;
    }
    public int[] toArray() {
        return new int[] {
            ENTIDAD, MUN, LOC,
            P_0A4, P_0A4_F, P_0A4_M,
            P_5A9, P_5A9_F, P_5A9_M,
            P_10A14, P_10A14_F, P_10A14_M,
            P_15A19, P_15A19_F, P_15A19_M,
            P_20A24, P_20A24_F, P_20A24_M,
            P_25A29, P_25A29_F, P_25A29_M,
            P_30A34, P_30A34_F, P_30A34_M,
            P_35A39, P_35A39_F, P_35A39_M,
            P_40A44, P_40A44_F, P_40A44_M,
            P_45A49, P_45A49_F, P_45A49_M,
            P_50A54, P_50A54_F, P_50A54_M,
            P_55A59, P_55A59_F, P_55A59_M,
            P_60A64, P_60A64_F, P_60A64_M,
            P_65A69, P_65A69_F, P_65A69_M,
            P_70A74, P_70A74_F, P_70A74_M,
            P_75A79, P_75A79_F, P_75A79_M,
            P_80A84, P_80A84_F, P_80A84_M,
            P_85YMAS, P_85YMAS_F, P_85YMAS_M
        };
}
}
