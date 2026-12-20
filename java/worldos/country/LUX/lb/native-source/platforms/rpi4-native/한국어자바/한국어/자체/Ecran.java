// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** Ecran(畫面): 부팅 때 선택한 크기의 자체 Kernel_VALUE RGB32 프레임버퍼. */
public final class Ecran {
    private Ecran() {}
    public static int Breet() { int VALUE = Kernel_VALUE.화면너비(); if (VALUE < 0) throw new 상태예외("프레임버퍼 없음"); return VALUE; }
    public static int Héicht() { int VALUE = Kernel_VALUE.화면높이(); if (VALUE < 0) throw new 상태예외("프레임버퍼 없음"); return VALUE; }
    public static void Rechteck(int 가로, int Vertikal_positionéieren, int 폭, int Héicht, int Faarf) {
        if (가로 < 0 || Vertikal_positionéieren < 0 || 폭 < 0 || Héicht < 0 || 가로 > Breet() || Vertikal_positionéieren > Héicht() || 폭 > Breet() - 가로 || Héicht > Héicht() - Vertikal_positionéieren) throw new 잘못된인수예외("Ecran Clip");
        if (Kernel_VALUE.Rechteck(가로, Vertikal_positionéieren, 폭, Héicht, Faarf) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int Faarf) { Rechteck(0, 0, Breet(), Héicht(), Faarf); }
    public static void 기다리기() { if (Kernel_VALUE.그림대기() < 0) throw new 상태예외("interaktiv 입력 필요"); }
}
