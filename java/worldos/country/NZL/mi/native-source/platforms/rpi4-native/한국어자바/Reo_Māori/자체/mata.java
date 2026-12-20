// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Reo_Māori.자체;
/** mata(畫面): 부팅 때 선택한 크기의 자체 kākano_uara_0611a8a8 RGB32 프레임버퍼. */
public final class mata {
    private mata() {}
    public static int 너비() { int uara = kākano_uara_0611a8a8.화면너비(); if (uara < 0) throw new 상태예외("프레임버퍼 없음"); return uara; }
    public static int tiketike() { int uara = kākano_uara_0611a8a8.화면높이(); if (uara < 0) throw new 상태예외("프레임버퍼 없음"); return uara; }
    public static void tapawhā(int 가로, int Poutū_tūranga, int 폭, int tiketike, int mura) {
        if (가로 < 0 || Poutū_tūranga < 0 || 폭 < 0 || tiketike < 0 || 가로 > 너비() || Poutū_tūranga > tiketike() || 폭 > 너비() - 가로 || tiketike > tiketike() - Poutū_tūranga) throw new 잘못된인수예외("mata topenga");
        if (kākano_uara_0611a8a8.tapawhā(가로, Poutū_tūranga, 폭, tiketike, mura) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int mura) { tapawhā(0, 0, 너비(), tiketike(), mura); }
    public static void 기다리기() { if (kākano_uara_0611a8a8.그림대기() < 0) throw new 상태예외("pāhekoheko kōkuhunga 필요"); }
}
