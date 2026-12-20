// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int অপাকপা() { int ভেল্যু = 커널.화면너비(); if (ভেল্যু < 0) throw new 상태예외("프레임버퍼 없음"); return ভেল্যু; }
    public static int অৱাংবা() { int ভেল্যু = 커널.화면높이(); if (ভেল্যু < 0) throw new 상태예외("프레임버퍼 없음"); return ভেল্যু; }
    public static void 사각형(int 가로, int 세로, int 폭, int অৱাংবা, int মচু) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || অৱাংবা < 0 || 가로 > অপাকপা() || 세로 > অৱাংবা() || 폭 > অপাকপা() - 가로 || অৱাংবা > অৱাংবা() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.사각형(가로, 세로, 폭, অৱাংবা, মচু) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int মচু) { 사각형(0, 0, অপাকপা(), অৱাংবা(), মচু); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 ইনপুত 필요"); }
}
