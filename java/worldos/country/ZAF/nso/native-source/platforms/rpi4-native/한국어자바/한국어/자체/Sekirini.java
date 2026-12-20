// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** Sekirini(畫面): 부팅 때 선택한 크기의 자체 khenele_boleng RGB32 프레임버퍼. */
public final class Sekirini {
    private Sekirini() {}
    public static int Bophara() { int boleng = khenele_boleng.화면너비(); if (boleng < 0) throw new 상태예외("프레임버퍼 없음"); return boleng; }
    public static int Bophagamo() { int boleng = khenele_boleng.화면높이(); if (boleng < 0) throw new 상태예외("프레임버퍼 없음"); return boleng; }
    public static void 사각형(int 가로, int 세로, int 폭, int Bophagamo, int mmala) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || Bophagamo < 0 || 가로 > Bophara() || 세로 > Bophagamo() || 폭 > Bophara() - 가로 || Bophagamo > Bophagamo() - 세로) throw new 잘못된인수예외("Sekirini setsopolwa");
        if (khenele_boleng.사각형(가로, 세로, 폭, Bophagamo, mmala) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int mmala) { 사각형(0, 0, Bophara(), Bophagamo(), mmala); }
    public static void 기다리기() { if (khenele_boleng.그림대기() < 0) throw new 상태예외("ya_kgokagano Tlaleletšo 필요"); }
}
