// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Română.propriu;
/** ecran(畫面): 부팅 때 선택한 크기의 propriu nucleu_VALUE RGB32 프레임버퍼. */
public final class ecran {
    private ecran() {}
    public static int lățime() { int VALUE = nucleu_VALUE.화면너비(); if (VALUE < 0) throw new Stare_excepție("프레임버퍼 없음"); return VALUE; }
    public static int înălțime() { int VALUE = nucleu_VALUE.화면높이(); if (VALUE < 0) throw new Stare_excepție("프레임버퍼 없음"); return VALUE; }
    public static void dreptunghi(int 가로, int Verticală_poziție, int 폭, int înălțime, int culoare) {
        if (가로 < 0 || Verticală_poziție < 0 || 폭 < 0 || înălțime < 0 || 가로 > lățime() || Verticală_poziție > înălțime() || 폭 > lățime() - 가로 || înălțime > înălțime() - Verticală_poziție) throw new nul_argument_excepție("ecran clip");
        if (nucleu_VALUE.dreptunghi(가로, Verticală_poziție, 폭, înălțime, culoare) < 0) throw new Stare_excepție("프레임버퍼 없음");
    }
    public static void șterge_intrare(int culoare) { dreptunghi(0, 0, lățime(), înălțime(), culoare); }
    public static void 기다리기() { if (nucleu_VALUE.그림대기() < 0) throw new Stare_excepție("대화형 intrare 필요"); }
}
