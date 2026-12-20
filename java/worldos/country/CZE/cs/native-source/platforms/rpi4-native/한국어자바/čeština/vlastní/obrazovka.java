// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package čeština.vlastní;
/** obrazovka(畫面): spuštění_stroje 때 선택한 크기의 vlastní jádro_HODNOTA RGB32 프레임버퍼. */
public final class obrazovka {
    private obrazovka() {}
    public static int šířka() { int HODNOTA = jádro_HODNOTA.화면너비(); if (HODNOTA < 0) throw new Stav_výjimka("프레임버퍼 없음"); return HODNOTA; }
    public static int výška_HODNOTA() { int HODNOTA = jádro_HODNOTA.화면높이(); if (HODNOTA < 0) throw new Stav_výjimka("프레임버퍼 없음"); return HODNOTA; }
    public static void obdélník(int 가로, int Svislá_pozice, int 폭, int výška_HODNOTA, int barva) {
        if (가로 < 0 || Svislá_pozice < 0 || 폭 < 0 || výška_HODNOTA < 0 || 가로 > šířka() || Svislá_pozice > výška_HODNOTA() || 폭 > šířka() - 가로 || výška_HODNOTA > výška_HODNOTA() - Svislá_pozice) throw new neplatný_argument_výjimka("obrazovka oříznout");
        if (jádro_HODNOTA.obdélník(가로, Svislá_pozice, 폭, výška_HODNOTA, barva) < 0) throw new Stav_výjimka("프레임버퍼 없음");
    }
    public static void vymazat_položka(int barva) { obdélník(0, 0, šířka(), výška_HODNOTA(), barva); }
    public static void 기다리기() { if (jádro_HODNOTA.그림대기() < 0) throw new Stav_výjimka("interaktivní vstup_HODNOTA 필요"); }
}
