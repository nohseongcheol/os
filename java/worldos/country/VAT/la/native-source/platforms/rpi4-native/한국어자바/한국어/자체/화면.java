// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int latitudo() { int 값 = 커널.화면너비(); if (값 < 0) throw new 상태예외("프레임버퍼 없음"); return 값; }
    public static int altitudo() { int 값 = 커널.화면높이(); if (값 < 0) throw new 상태예외("프레임버퍼 없음"); return 값; }
    public static void rēctangulum(int 가로, int 세로, int 폭, int altitudo, int color) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || altitudo < 0 || 가로 > latitudo() || 세로 > altitudo() || 폭 > latitudo() - 가로 || altitudo > altitudo() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.rēctangulum(가로, 세로, 폭, altitudo, color) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int color) { rēctangulum(0, 0, latitudo(), altitudo(), color); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
