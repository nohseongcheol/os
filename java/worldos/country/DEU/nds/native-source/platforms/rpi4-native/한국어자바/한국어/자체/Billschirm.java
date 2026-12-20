// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** Billschirm(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class Billschirm {
    private Billschirm() {}
    public static int Brede() { int Wert = 커널.화면너비(); if (Wert < 0) throw new 상태예외("프레임버퍼 없음"); return Wert; }
    public static int Höögd() { int Wert = 커널.화면높이(); if (Wert < 0) throw new 상태예외("프레임버퍼 없음"); return Wert; }
    public static void 사각형(int 가로, int 세로, int 폭, int Höögd, int Klöör) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || Höögd < 0 || 가로 > Brede() || 세로 > Höögd() || 폭 > Brede() - 가로 || Höögd > Höögd() - 세로) throw new 잘못된인수예외("Billschirm 범위");
        if (커널.사각형(가로, 세로, 폭, Höögd, Klöör) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int Klöör) { 사각형(0, 0, Brede(), Höögd(), Klöör); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
