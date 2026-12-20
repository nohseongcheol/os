// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 Khenele_Boleng RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int Bophara() { int Boleng = Khenele_Boleng.화면너비(); if (Boleng < 0) throw new 상태예외("프레임버퍼 없음"); return Boleng; }
    public static int Bogodimo() { int Boleng = Khenele_Boleng.화면높이(); if (Boleng < 0) throw new 상태예외("프레임버퍼 없음"); return Boleng; }
    public static void 사각형(int 가로, int 세로, int 폭, int Bogodimo, int mmala) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || Bogodimo < 0 || 가로 > Bophara() || 세로 > Bogodimo() || 폭 > Bophara() - 가로 || Bogodimo > Bogodimo() - 세로) throw new 잘못된인수예외("화면 faelekhutshwe_ya_media");
        if (Khenele_Boleng.사각형(가로, 세로, 폭, Bogodimo, mmala) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int mmala) { 사각형(0, 0, Bophara(), Bogodimo(), mmala); }
    public static void 기다리기() { if (Khenele_Boleng.그림대기() < 0) throw new 상태예외("Tirisano Tsenya 필요"); }
}
