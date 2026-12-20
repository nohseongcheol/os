// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** Екран(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class Екран {
    private Екран() {}
    public static int ширина() { int Вредност = 커널.화면너비(); if (Вредност < 0) throw new 상태예외("프레임버퍼 없음"); return Вредност; }
    public static int висина() { int Вредност = 커널.화면높이(); if (Вредност < 0) throw new 상태예외("프레임버퍼 없음"); return Вредност; }
    public static void 사각형(int 가로, int 세로, int 폭, int висина, int боја) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || висина < 0 || 가로 > ширина() || 세로 > висина() || 폭 > ширина() - 가로 || висина > висина() - 세로) throw new 잘못된인수예외("Екран 범위");
        if (커널.사각형(가로, 세로, 폭, висина, боја) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void Обриши(int боја) { 사각형(0, 0, ширина(), висина(), боја); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 Унос 필요"); }
}
