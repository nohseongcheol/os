// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** Ekran(畫面): 부팅 때 선택한 크기의 자체 jezgro_VALUE RGB32 프레임버퍼. */
public final class Ekran {
    private Ekran() {}
    public static int Širina() { int VALUE = jezgro_VALUE.화면너비(); if (VALUE < 0) throw new Status_izuzetak("프레임버퍼 없음"); return VALUE; }
    public static int Visina() { int VALUE = jezgro_VALUE.화면높이(); if (VALUE < 0) throw new Status_izuzetak("프레임버퍼 없음"); return VALUE; }
    public static void 사각형(int 가로, int vertikala_pozicija, int 폭, int Visina, int Boja) {
        if (가로 < 0 || vertikala_pozicija < 0 || 폭 < 0 || Visina < 0 || 가로 > Širina() || vertikala_pozicija > Visina() || 폭 > Širina() - 가로 || Visina > Visina() - vertikala_pozicija) throw new nevažeći_argument_izuzetak("Ekran klip");
        if (jezgro_VALUE.사각형(가로, vertikala_pozicija, 폭, Visina, Boja) < 0) throw new Status_izuzetak("프레임버퍼 없음");
    }
    public static void obrisati_stavka(int Boja) { 사각형(0, 0, Širina(), Visina(), Boja); }
    public static void 기다리기() { if (jezgro_VALUE.그림대기() < 0) throw new Status_izuzetak("대화형 입력 필요"); }
}
