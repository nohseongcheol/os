// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package polski.własny;
/** ekran(畫面): rozruch_maszyny 때 선택한 크기의 własny jądro_WARTOŚĆ RGB32 프레임버퍼. */
public final class ekran {
    private ekran() {}
    public static int szerokość() { int WARTOŚĆ = jądro_WARTOŚĆ.화면너비(); if (WARTOŚĆ < 0) throw new Stan_wyjątek("프레임버퍼 없음"); return WARTOŚĆ; }
    public static int wysokość_WARTOŚĆ() { int WARTOŚĆ = jądro_WARTOŚĆ.화면높이(); if (WARTOŚĆ < 0) throw new Stan_wyjątek("프레임버퍼 없음"); return WARTOŚĆ; }
    public static void prostokąt(int 가로, int gałąź_stanowisko, int 폭, int wysokość_WARTOŚĆ, int barwa) {
        if (가로 < 0 || gałąź_stanowisko < 0 || 폭 < 0 || wysokość_WARTOŚĆ < 0 || 가로 > szerokość() || gałąź_stanowisko > wysokość_WARTOŚĆ() || 폭 > szerokość() - 가로 || wysokość_WARTOŚĆ > wysokość_WARTOŚĆ() - gałąź_stanowisko) throw new nieważny_argument_wyjątek("ekran obcinać");
        if (jądro_WARTOŚĆ.prostokąt(가로, gałąź_stanowisko, 폭, wysokość_WARTOŚĆ, barwa) < 0) throw new Stan_wyjątek("프레임버퍼 없음");
    }
    public static void usunąć_wpis(int barwa) { prostokąt(0, 0, szerokość(), wysokość_WARTOŚĆ(), barwa); }
    public static void 기다리기() { if (jądro_WARTOŚĆ.그림대기() < 0) throw new Stan_wyjątek("interakcyjny wejście_WARTOŚĆ 필요"); }
}
