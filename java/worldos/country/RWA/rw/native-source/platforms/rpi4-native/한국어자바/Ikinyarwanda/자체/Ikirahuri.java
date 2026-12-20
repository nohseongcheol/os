// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ikinyarwanda.자체;
/** Ikirahuri(畫面): 부팅 때 선택한 크기의 자체 intima_agaciro RGB32 프레임버퍼. */
public final class Ikirahuri {
    private Ikirahuri() {}
    public static int Akarambararo() { int agaciro = intima_agaciro.화면너비(); if (agaciro < 0) throw new 상태예외("프레임버퍼 없음"); return agaciro; }
    public static int uburebure() { int agaciro = intima_agaciro.화면높이(); if (agaciro < 0) throw new 상태예외("프레임버퍼 없음"); return agaciro; }
    public static void 사각형(int 가로, int 세로, int 폭, int uburebure, int ibara) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || uburebure < 0 || 가로 > Akarambararo() || 세로 > uburebure() || 폭 > Akarambararo() - 가로 || uburebure > uburebure() - 세로) throw new 잘못된인수예외("Ikirahuri kiripu");
        if (intima_agaciro.사각형(가로, 세로, 폭, uburebure, ibara) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int ibara) { 사각형(0, 0, Akarambararo(), uburebure(), ibara); }
    public static void 기다리기() { if (intima_agaciro.그림대기() < 0) throw new 상태예외("interfacebikorana Iyinjiza 필요"); }
}
