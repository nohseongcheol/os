// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** Agdil(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class Agdil {
    private Agdil() {}
    public static int Tehri() { int Azal = 커널.화면너비(); if (Azal < 0) throw new 상태예외("프레임버퍼 없음"); return Azal; }
    public static int 높이() { int Azal = 커널.화면높이(); if (Azal < 0) throw new 상태예외("프레임버퍼 없음"); return Azal; }
    public static void 사각형(int 가로, int 세로, int 폭, int 높이, int llun) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || 높이 < 0 || 가로 > Tehri() || 세로 > 높이() || 폭 > Tehri() - 가로 || 높이 > 높이() - 세로) throw new 잘못된인수예외("Agdil 범위");
        if (커널.사각형(가로, 세로, 폭, 높이, llun) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void Kkes(int llun) { 사각형(0, 0, Tehri(), 높이(), llun); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 Anekcam 필요"); }
}
