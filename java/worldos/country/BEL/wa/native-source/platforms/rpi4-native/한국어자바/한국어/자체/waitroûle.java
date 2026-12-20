// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** waitroûle(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class waitroûle {
    private waitroûle() {}
    public static int Lårdjeur() { int Valixhance = 커널.화면너비(); if (Valixhance < 0) throw new 상태예외("프레임버퍼 없음"); return Valixhance; }
    public static int Hôteur() { int Valixhance = 커널.화면높이(); if (Valixhance < 0) throw new 상태예외("프레임버퍼 없음"); return Valixhance; }
    public static void 사각형(int 가로, int 세로, int 폭, int Hôteur, int coleur) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || Hôteur < 0 || 가로 > Lårdjeur() || 세로 > Hôteur() || 폭 > Lårdjeur() - 가로 || Hôteur > Hôteur() - 세로) throw new 잘못된인수예외("waitroûle 범위");
        if (커널.사각형(가로, 세로, 폭, Hôteur, coleur) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int coleur) { 사각형(0, 0, Lårdjeur(), Hôteur(), coleur); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
