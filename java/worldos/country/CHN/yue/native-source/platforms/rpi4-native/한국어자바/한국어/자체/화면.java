// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int 闊度() { int 值 = 커널.화면너비(); if (值 < 0) throw new 상태예외("프레임버퍼 없음"); return 值; }
    public static int 高度() { int 值 = 커널.화면높이(); if (值 < 0) throw new 상태예외("프레임버퍼 없음"); return 值; }
    public static void 사각형(int 가로, int 세로, int 폭, int 高度, int 色) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || 高度 < 0 || 가로 > 闊度() || 세로 > 高度() || 폭 > 闊度() - 가로 || 高度 > 高度() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.사각형(가로, 세로, 폭, 高度, 色) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int 色) { 사각형(0, 0, 闊度(), 高度(), 色); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
