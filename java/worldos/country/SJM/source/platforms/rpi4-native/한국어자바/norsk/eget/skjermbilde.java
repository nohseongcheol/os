// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package norsk.eget;
/** skjermbilde(畫面): 부팅 때 선택한 크기의 eget kjerne_VERDI RGB32 프레임버퍼. */
public final class skjermbilde {
    private skjermbilde() {}
    public static int bredde() { int VERDI = kjerne_VERDI.화면너비(); if (VERDI < 0) throw new status_unntak("프레임버퍼 없음"); return VERDI; }
    public static int høyde() { int VERDI = kjerne_VERDI.화면높이(); if (VERDI < 0) throw new status_unntak("프레임버퍼 없음"); return VERDI; }
    public static void rektangel(int 가로, int vertikal_plassere, int 폭, int høyde, int farge) {
        if (가로 < 0 || vertikal_plassere < 0 || 폭 < 0 || høyde < 0 || 가로 > bredde() || vertikal_plassere > høyde() || 폭 > bredde() - 가로 || høyde > høyde() - vertikal_plassere) throw new ugyldig_argument_unntak("skjermbilde klippe");
        if (kjerne_VERDI.rektangel(가로, vertikal_plassere, 폭, høyde, farge) < 0) throw new status_unntak("프레임버퍼 없음");
    }
    public static void slette_oppføring(int farge) { rektangel(0, 0, bredde(), høyde(), farge); }
    public static void 기다리기() { if (kjerne_VERDI.그림대기() < 0) throw new status_unntak("interaktiv inndata_VERDI 필요"); }
}
