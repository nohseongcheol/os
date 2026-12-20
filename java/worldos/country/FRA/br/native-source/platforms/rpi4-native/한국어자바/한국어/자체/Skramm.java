// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** Skramm(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class Skramm {
    private Skramm() {}
    public static int led() { int Talvoud = 커널.화면너비(); if (Talvoud < 0) throw new 상태예외("프레임버퍼 없음"); return Talvoud; }
    public static int uhelded() { int Talvoud = 커널.화면높이(); if (Talvoud < 0) throw new 상태예외("프레임버퍼 없음"); return Talvoud; }
    public static void skouergorneg(int 가로, int 세로, int 폭, int uhelded, int liv) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || uhelded < 0 || 가로 > led() || 세로 > uhelded() || 폭 > led() - 가로 || uhelded > uhelded() - 세로) throw new 잘못된인수예외("Skramm 범위");
        if (커널.skouergorneg(가로, 세로, 폭, uhelded, liv) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void Dilemel(int liv) { skouergorneg(0, 0, led(), uhelded(), liv); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 Enankañ 필요"); }
}
