// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Cymraeg.자체;
/** Sgrin(畫面): 부팅 때 선택한 크기의 자체 cnewyllyn_VALUE RGB32 프레임버퍼. */
public final class Sgrin {
    private Sgrin() {}
    public static int lled() { int VALUE = cnewyllyn_VALUE.화면너비(); if (VALUE < 0) throw new cyflwr_eithriad("프레임버퍼 없음"); return VALUE; }
    public static int uchder() { int VALUE = cnewyllyn_VALUE.화면높이(); if (VALUE < 0) throw new cyflwr_eithriad("프레임버퍼 없음"); return VALUE; }
    public static void cyfongl(int 가로, int Ar_i_fyny_safle, int 폭, int uchder, int lliw) {
        if (가로 < 0 || Ar_i_fyny_safle < 0 || 폭 < 0 || uchder < 0 || 가로 > lled() || Ar_i_fyny_safle > uchder() || 폭 > lled() - 가로 || uchder > uchder() - Ar_i_fyny_safle) throw new annilys_arg_eithriad("Sgrin clip");
        if (cnewyllyn_VALUE.cyfongl(가로, Ar_i_fyny_safle, 폭, uchder, lliw) < 0) throw new cyflwr_eithriad("프레임버퍼 없음");
    }
    public static void Dileu(int lliw) { cyfongl(0, 0, lled(), uchder(), lliw); }
    public static void 기다리기() { if (cnewyllyn_VALUE.그림대기() < 0) throw new cyflwr_eithriad("rhyngweithiol mewnbwn 필요"); }
}
