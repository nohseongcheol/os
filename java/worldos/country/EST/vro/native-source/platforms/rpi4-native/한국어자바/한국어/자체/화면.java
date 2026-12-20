// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int 너비() { int Väärtüs = 커널.화면너비(); if (Väärtüs < 0) throw new 상태예외("프레임버퍼 없음"); return Väärtüs; }
    public static int korgus() { int Väärtüs = 커널.화면높이(); if (Väärtüs < 0) throw new 상태예외("프레임버퍼 없음"); return Väärtüs; }
    public static void 사각형(int 가로, int 세로, int 폭, int korgus, int värm) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || korgus < 0 || 가로 > 너비() || 세로 > korgus() || 폭 > 너비() - 가로 || korgus > korgus() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.사각형(가로, 세로, 폭, korgus, värm) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int värm) { 사각형(0, 0, 너비(), korgus(), värm); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
