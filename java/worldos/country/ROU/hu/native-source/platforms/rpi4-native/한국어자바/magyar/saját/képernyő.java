// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package magyar.saját;
/** képernyő(畫面): 부팅 때 선택한 크기의 saját kernel_ÉRTÉK RGB32 프레임버퍼. */
public final class képernyő {
    private képernyő() {}
    public static int szélesség() { int ÉRTÉK = kernel_ÉRTÉK.화면너비(); if (ÉRTÉK < 0) throw new Állapot_kivétel("프레임버퍼 없음"); return ÉRTÉK; }
    public static int magasság() { int ÉRTÉK = kernel_ÉRTÉK.화면높이(); if (ÉRTÉK < 0) throw new Állapot_kivétel("프레임버퍼 없음"); return ÉRTÉK; }
    public static void téglalap(int 가로, int szektor_pozíció, int 폭, int magasság, int szín) {
        if (가로 < 0 || szektor_pozíció < 0 || 폭 < 0 || magasság < 0 || 가로 > szélesség() || szektor_pozíció > magasság() || 폭 > szélesség() - 가로 || magasság > magasság() - szektor_pozíció) throw new alaptalan_argumentum_kivétel("képernyő klip");
        if (kernel_ÉRTÉK.téglalap(가로, szektor_pozíció, 폭, magasság, szín) < 0) throw new Állapot_kivétel("프레임버퍼 없음");
    }
    public static void töröl_bejegyzés(int szín) { téglalap(0, 0, szélesség(), magasság(), szín); }
    public static void 기다리기() { if (kernel_ÉRTÉK.그림대기() < 0) throw new Állapot_kivétel("interaktív bevitel_ÉRTÉK 필요"); }
}
