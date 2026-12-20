// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 kjerne_VALUE RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int breidd() { int VALUE = kjerne_VALUE.화면너비(); if (VALUE < 0) throw new status_unntak("프레임버퍼 없음"); return VALUE; }
    public static int høgd() { int VALUE = kjerne_VALUE.화면높이(); if (VALUE < 0) throw new status_unntak("프레임버퍼 없음"); return VALUE; }
    public static void rektangel(int 가로, int vertikalvising_plassere, int 폭, int høgd, int farge) {
        if (가로 < 0 || vertikalvising_plassere < 0 || 폭 < 0 || høgd < 0 || 가로 > breidd() || vertikalvising_plassere > høgd() || 폭 > breidd() - 가로 || høgd > høgd() - vertikalvising_plassere) throw new ugyldig_argument_unntak("화면 klipp");
        if (kjerne_VALUE.rektangel(가로, vertikalvising_plassere, 폭, høgd, farge) < 0) throw new status_unntak("프레임버퍼 없음");
    }
    public static void 지우기(int farge) { rektangel(0, 0, breidd(), høgd(), farge); }
    public static void 기다리기() { if (kjerne_VALUE.그림대기() < 0) throw new status_unntak("interaktiv Inndata 필요"); }
}
