// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package slovenščina.lastno;
/** ekran(畫面): 부팅 때 선택한 크기의 lastno jedro_VALUE RGB32 프레임버퍼. */
public final class ekran {
    private ekran() {}
    public static int širina() { int VALUE = jedro_VALUE.화면너비(); if (VALUE < 0) throw new stanje_izjema("프레임버퍼 없음"); return VALUE; }
    public static int višina_VALUE() { int VALUE = jedro_VALUE.화면높이(); if (VALUE < 0) throw new stanje_izjema("프레임버퍼 없음"); return VALUE; }
    public static void pravokotnik(int 가로, int Navpično_položaj, int 폭, int višina_VALUE, int barva) {
        if (가로 < 0 || Navpično_položaj < 0 || 폭 < 0 || višina_VALUE < 0 || 가로 > širina() || Navpično_položaj > višina_VALUE() || 폭 > širina() - 가로 || višina_VALUE > višina_VALUE() - Navpično_položaj) throw new neveljaven_argument_izjema("ekran izrezek");
        if (jedro_VALUE.pravokotnik(가로, Navpično_položaj, 폭, višina_VALUE, barva) < 0) throw new stanje_izjema("프레임버퍼 없음");
    }
    public static void izbrisati_vnos(int barva) { pravokotnik(0, 0, širina(), višina_VALUE(), barva); }
    public static void 기다리기() { if (jedro_VALUE.그림대기() < 0) throw new stanje_izjema("interaktiven Vnos 필요"); }
}
