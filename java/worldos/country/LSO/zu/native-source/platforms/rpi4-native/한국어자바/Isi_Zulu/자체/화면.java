// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Isi_Zulu.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 ikhenela_inani RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int Ububanzi() { int inani = ikhenela_inani.화면너비(); if (inani < 0) throw new 상태예외("프레임버퍼 없음"); return inani; }
    public static int ukuphakama() { int inani = ikhenela_inani.화면높이(); if (inani < 0) throw new 상태예외("프레임버퍼 없음"); return inani; }
    public static void unxande(int 가로, int 세로, int 폭, int ukuphakama, int Umbala) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || ukuphakama < 0 || 가로 > Ububanzi() || 세로 > ukuphakama() || 폭 > Ububanzi() - 가로 || ukuphakama > ukuphakama() - 세로) throw new 잘못된인수예외("화면 isiqeshana");
        if (ikhenela_inani.unxande(가로, 세로, 폭, ukuphakama, Umbala) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int Umbala) { unxande(0, 0, Ububanzi(), ukuphakama(), Umbala); }
    public static void 기다리기() { if (ikhenela_inani.그림대기() < 0) throw new 상태예외("ingxoxo_nekhompiyutha Umfakela 필요"); }
}
