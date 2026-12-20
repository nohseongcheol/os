// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int 너비() { int 값 = 커널.화면너비(); if (값 < 0) throw new 상태예외("프레임버퍼 없음"); return 값; }
    public static int tas() { int 값 = 커널.화면높이(); if (값 < 0) throw new 상태예외("프레임버퍼 없음"); return 값; }
    public static void mustatil(int 가로, int 세로, int 폭, int tas, int walna) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || tas < 0 || 가로 > 너비() || 세로 > tas() || 폭 > 너비() - 가로 || tas > tas() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.mustatil(가로, 세로, 폭, tas, walna) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int walna) { mustatil(0, 0, 너비(), tas(), walna); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
