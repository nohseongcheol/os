// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** Sjirm(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class Sjirm {
    private Sjirm() {}
    public static int Breide() { int Waerd = 커널.화면너비(); if (Waerd < 0) throw new 상태예외("프레임버퍼 없음"); return Waerd; }
    public static int Huugde() { int Waerd = 커널.화면높이(); if (Waerd < 0) throw new 상태예외("프레임버퍼 없음"); return Waerd; }
    public static void rechhook(int 가로, int 세로, int 폭, int Huugde, int kluuer) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || Huugde < 0 || 가로 > Breide() || 세로 > Huugde() || 폭 > Breide() - 가로 || Huugde > Huugde() - 세로) throw new 잘못된인수예외("Sjirm 범위");
        if (커널.rechhook(가로, 세로, 폭, Huugde, kluuer) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int kluuer) { rechhook(0, 0, Breide(), Huugde(), kluuer); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
