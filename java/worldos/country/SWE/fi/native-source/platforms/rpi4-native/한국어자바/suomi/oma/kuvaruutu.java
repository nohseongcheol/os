// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package suomi.oma;
/** kuvaruutu(畫面): koneen_käynnistys 때 선택한 크기의 oma ydin_ARVO RGB32 프레임버퍼. */
public final class kuvaruutu {
    private kuvaruutu() {}
    public static int leveys() { int ARVO = ydin_ARVO.화면너비(); if (ARVO < 0) throw new Tila_poikkeus("프레임버퍼 없음"); return ARVO; }
    public static int korkeus() { int ARVO = ydin_ARVO.화면높이(); if (ARVO < 0) throw new Tila_poikkeus("프레임버퍼 없음"); return ARVO; }
    public static void suorakulmio(int 가로, int toimiala_toimi, int 폭, int korkeus, int väri) {
        if (가로 < 0 || toimiala_toimi < 0 || 폭 < 0 || korkeus < 0 || 가로 > leveys() || toimiala_toimi > korkeus() || 폭 > leveys() - 가로 || korkeus > korkeus() - toimiala_toimi) throw new pätemätön_argumentti_poikkeus("kuvaruutu leikata");
        if (ydin_ARVO.suorakulmio(가로, toimiala_toimi, 폭, korkeus, väri) < 0) throw new Tila_poikkeus("프레임버퍼 없음");
    }
    public static void poistaa_merkintä_c8dbc399(int väri) { suorakulmio(0, 0, leveys(), korkeus(), väri); }
    public static void 기다리기() { if (ydin_ARVO.그림대기() < 0) throw new Tila_poikkeus("vuorovaikutteinen syöte_ARVO 필요"); }
}
