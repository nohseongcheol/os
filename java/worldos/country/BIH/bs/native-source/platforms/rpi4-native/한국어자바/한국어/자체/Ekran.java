// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** Ekran(畫面): 부팅 때 선택한 크기의 자체 jezgro_VALUE RGB32 프레임버퍼. */
public final class Ekran {
    private Ekran() {}
    public static int širina() { int VALUE = jezgro_VALUE.화면너비(); if (VALUE < 0) throw new stanje_izuzetak("프레임버퍼 없음"); return VALUE; }
    public static int visina() { int VALUE = jezgro_VALUE.화면높이(); if (VALUE < 0) throw new stanje_izuzetak("프레임버퍼 없음"); return VALUE; }
    public static void pravougaonik(int 가로, int Vertikalno_položaj, int 폭, int visina, int boja) {
        if (가로 < 0 || Vertikalno_položaj < 0 || 폭 < 0 || visina < 0 || 가로 > širina() || Vertikalno_položaj > visina() || 폭 > širina() - 가로 || visina > visina() - Vertikalno_položaj) throw new nevažeće_argument_izuzetak("Ekran isječak");
        if (jezgro_VALUE.pravougaonik(가로, Vertikalno_položaj, 폭, visina, boja) < 0) throw new stanje_izuzetak("프레임버퍼 없음");
    }
    public static void 지우기(int boja) { pravougaonik(0, 0, širina(), visina(), boja); }
    public static void 기다리기() { if (jezgro_VALUE.그림대기() < 0) throw new stanje_izuzetak("interaktivno Ulaz 필요"); }
}
