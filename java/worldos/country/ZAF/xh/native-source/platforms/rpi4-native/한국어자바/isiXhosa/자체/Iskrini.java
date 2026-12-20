// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package isiXhosa.자체;
/** Iskrini(畫面): 부팅 때 선택한 크기의 자체 ikheneli_ixabiso RGB32 프레임버퍼. */
public final class Iskrini {
    private Iskrini() {}
    public static int Ububanzi() { int ixabiso = ikheneli_ixabiso.화면너비(); if (ixabiso < 0) throw new 상태예외("프레임버퍼 없음"); return ixabiso; }
    public static int Umphakamo() { int ixabiso = ikheneli_ixabiso.화면높이(); if (ixabiso < 0) throw new 상태예외("프레임버퍼 없음"); return ixabiso; }
    public static void uxande(int 가로, int 세로, int 폭, int Umphakamo, int umbala) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || Umphakamo < 0 || 가로 > Ububanzi() || 세로 > Umphakamo() || 폭 > Ububanzi() - 가로 || Umphakamo > Umphakamo() - 세로) throw new 잘못된인수예외("Iskrini ikliphu");
        if (ikheneli_ixabiso.uxande(가로, 세로, 폭, Umphakamo, umbala) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int umbala) { uxande(0, 0, Ububanzi(), Umphakamo(), umbala); }
    public static void 기다리기() { if (ikheneli_ixabiso.그림대기() < 0) throw new 상태예외("esebenzisana_nomsebenzi Igalelo 필요"); }
}
