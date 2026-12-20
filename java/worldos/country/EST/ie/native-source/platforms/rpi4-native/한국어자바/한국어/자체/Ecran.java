// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** Ecran(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class Ecran {
    private Ecran() {}
    public static int Largore() { int Valore = 커널.화면너비(); if (Valore < 0) throw new 상태예외("프레임버퍼 없음"); return Valore; }
    public static int 높이() { int Valore = 커널.화면높이(); if (Valore < 0) throw new 상태예외("프레임버퍼 없음"); return Valore; }
    public static void 사각형(int 가로, int 세로, int 폭, int 높이, int color) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || 높이 < 0 || 가로 > Largore() || 세로 > 높이() || 폭 > Largore() - 가로 || 높이 > 높이() - 세로) throw new 잘못된인수예외("Ecran 범위");
        if (커널.사각형(가로, 세로, 폭, 높이, color) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int color) { 사각형(0, 0, Largore(), 높이(), color); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
