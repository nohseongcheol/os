// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Lietuvių.savas;
/** 화면(畫面): 부팅 때 선택한 크기의 savas branduolys_VALUE RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int plotis() { int VALUE = branduolys_VALUE.화면너비(); if (VALUE < 0) throw new Būsena_išimtis("프레임버퍼 없음"); return VALUE; }
    public static int aukštis() { int VALUE = branduolys_VALUE.화면높이(); if (VALUE < 0) throw new Būsena_išimtis("프레임버퍼 없음"); return VALUE; }
    public static void stačiakampis(int 가로, int segmentas_padėtis, int 폭, int aukštis, int spalva) {
        if (가로 < 0 || segmentas_padėtis < 0 || 폭 < 0 || aukštis < 0 || 가로 > plotis() || segmentas_padėtis > aukštis() || 폭 > plotis() - 가로 || aukštis > aukštis() - segmentas_padėtis) throw new neleistinas_argumentas_išimtis("화면 klipas");
        if (branduolys_VALUE.stačiakampis(가로, segmentas_padėtis, 폭, aukštis, spalva) < 0) throw new Būsena_išimtis("프레임버퍼 없음");
    }
    public static void ištrinti_įrašas(int spalva) { stačiakampis(0, 0, plotis(), aukštis(), spalva); }
    public static void 기다리기() { if (branduolys_VALUE.그림대기() < 0) throw new Būsena_išimtis("대화형 Įvesti 필요"); }
}
