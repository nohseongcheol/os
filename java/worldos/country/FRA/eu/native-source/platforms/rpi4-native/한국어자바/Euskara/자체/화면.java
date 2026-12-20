// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Euskara.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 nukleo_balio RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int zabalera() { int balio = nukleo_balio.화면너비(); if (balio < 0) throw new Egoera_salbuespen("프레임버퍼 없음"); return balio; }
    public static int altuera() { int balio = nukleo_balio.화면높이(); if (balio < 0) throw new Egoera_salbuespen("프레임버퍼 없음"); return balio; }
    public static void laukizuzen(int 가로, int Bertikala_kargu, int 폭, int altuera, int kolore) {
        if (가로 < 0 || Bertikala_kargu < 0 || 폭 < 0 || altuera < 0 || 가로 > zabalera() || Bertikala_kargu > altuera() || 폭 > zabalera() - 가로 || altuera > altuera() - Bertikala_kargu) throw new baliogabe_arg_salbuespen("화면 klip");
        if (nukleo_balio.laukizuzen(가로, Bertikala_kargu, 폭, altuera, kolore) < 0) throw new Egoera_salbuespen("프레임버퍼 없음");
    }
    public static void ezabatu_sarrera(int kolore) { laukizuzen(0, 0, zabalera(), altuera(), kolore); }
    public static void 기다리기() { if (nukleo_balio.그림대기() < 0) throw new Egoera_salbuespen("interaktibo Sarrera 필요"); }
}
