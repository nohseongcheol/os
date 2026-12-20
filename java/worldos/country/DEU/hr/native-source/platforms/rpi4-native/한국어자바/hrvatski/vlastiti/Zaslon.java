// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package hrvatski.vlastiti;
/** Zaslon(畫面): 부팅 때 선택한 크기의 vlastiti jezgra_sustava_VALUE RGB32 프레임버퍼. */
public final class Zaslon {
    private Zaslon() {}
    public static int širina() { int VALUE = jezgra_sustava_VALUE.화면너비(); if (VALUE < 0) throw new Stanje_iznimka("프레임버퍼 없음"); return VALUE; }
    public static int visina() { int VALUE = jezgra_sustava_VALUE.화면높이(); if (VALUE < 0) throw new Stanje_iznimka("프레임버퍼 없음"); return VALUE; }
    public static void pravokutnik(int 가로, int Okomito_položaj, int 폭, int visina, int boja) {
        if (가로 < 0 || Okomito_položaj < 0 || 폭 < 0 || visina < 0 || 가로 > širina() || Okomito_položaj > visina() || 폭 > širina() - 가로 || visina > visina() - Okomito_položaj) throw new nevaljan_argument_iznimka("Zaslon isječak");
        if (jezgra_sustava_VALUE.pravokutnik(가로, Okomito_položaj, 폭, visina, boja) < 0) throw new Stanje_iznimka("프레임버퍼 없음");
    }
    public static void izbrisati_unos(int boja) { pravokutnik(0, 0, širina(), visina(), boja); }
    public static void 기다리기() { if (jezgra_sustava_VALUE.그림대기() < 0) throw new Stanje_iznimka("대화형 Unos 필요"); }
}
