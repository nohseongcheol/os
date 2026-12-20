// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int 너비() { int ߡߐ߬ߟߐ߲ = 커널.화면너비(); if (ߡߐ߬ߟߐ߲ < 0) throw new 상태예외("프레임버퍼 없음"); return ߡߐ߬ߟߐ߲; }
    public static int ߟߐ߬ߜߊ߲() { int ߡߐ߬ߟߐ߲ = 커널.화면높이(); if (ߡߐ߬ߟߐ߲ < 0) throw new 상태예외("프레임버퍼 없음"); return ߡߐ߬ߟߐ߲; }
    public static void 사각형(int 가로, int 세로, int 폭, int ߟߐ߬ߜߊ߲, int ߞߐ߬ߟߐ) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || ߟߐ߬ߜߊ߲ < 0 || 가로 > 너비() || 세로 > ߟߐ߬ߜߊ߲() || 폭 > 너비() - 가로 || ߟߐ߬ߜߊ߲ > ߟߐ߬ߜߊ߲() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.사각형(가로, 세로, 폭, ߟߐ߬ߜߊ߲, ߞߐ߬ߟߐ) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int ߞߐ߬ߟߐ) { 사각형(0, 0, 너비(), ߟߐ߬ߜߊ߲(), ߞߐ߬ߟߐ); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
