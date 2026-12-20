// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int knlabang() { int brihan_sspug = 커널.화면너비(); if (brihan_sspug < 0) throw new 상태예외("프레임버퍼 없음"); return brihan_sspug; }
    public static int knbragan() { int brihan_sspug = 커널.화면높이(); if (brihan_sspug < 0) throw new 상태예외("프레임버퍼 없음"); return brihan_sspug; }
    public static void 사각형(int 가로, int 세로, int 폭, int knbragan, int 색) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || knbragan < 0 || 가로 > knlabang() || 세로 > knbragan() || 폭 > knlabang() - 가로 || knbragan > knbragan() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.사각형(가로, 세로, 폭, knbragan, 색) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int 색) { 사각형(0, 0, knlabang(), knbragan(), 색); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
