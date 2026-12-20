// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int Szyrokość() { int Werta = 커널.화면너비(); if (Werta < 0) throw new 상태예외("프레임버퍼 없음"); return Werta; }
    public static int wysokość() { int Werta = 커널.화면높이(); if (Werta < 0) throw new 상태예외("프레임버퍼 없음"); return Werta; }
    public static void prostokůnt(int 가로, int 세로, int 폭, int wysokość, int Farba) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || wysokość < 0 || 가로 > Szyrokość() || 세로 > wysokość() || 폭 > Szyrokość() - 가로 || wysokość > wysokość() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.prostokůnt(가로, 세로, 폭, wysokość, Farba) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int Farba) { prostokůnt(0, 0, Szyrokość(), wysokość(), Farba); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 Wkludzanie 필요"); }
}
