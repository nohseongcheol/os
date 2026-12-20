// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** Monîtor(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class Monîtor {
    private Monîtor() {}
    public static int panî() { int Nirx = 커널.화면너비(); if (Nirx < 0) throw new 상태예외("프레임버퍼 없음"); return Nirx; }
    public static int bilindahî() { int Nirx = 커널.화면높이(); if (Nirx < 0) throw new 상태예외("프레임버퍼 없음"); return Nirx; }
    public static void 사각형(int 가로, int 세로, int 폭, int bilindahî, int reng) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || bilindahî < 0 || 가로 > panî() || 세로 > bilindahî() || 폭 > panî() - 가로 || bilindahî > bilindahî() - 세로) throw new 잘못된인수예외("Monîtor 범위");
        if (커널.사각형(가로, 세로, 폭, bilindahî, reng) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int reng) { 사각형(0, 0, panî(), bilindahî(), reng); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
