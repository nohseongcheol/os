// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** sgàilean(畫面): 부팅 때 선택한 크기의 자체 eitean_VALUE RGB32 프레임버퍼. */
public final class sgàilean {
    private sgàilean() {}
    public static int leud() { int VALUE = eitean_VALUE.화면너비(); if (VALUE < 0) throw new 상태예외("프레임버퍼 없음"); return VALUE; }
    public static int àirde() { int VALUE = eitean_VALUE.화면높이(); if (VALUE < 0) throw new 상태예외("프레임버퍼 없음"); return VALUE; }
    public static void dronn_uileannag(int 가로, int inghearach_suidhich, int 폭, int àirde, int dath) {
        if (가로 < 0 || inghearach_suidhich < 0 || 폭 < 0 || àirde < 0 || 가로 > leud() || inghearach_suidhich > àirde() || 폭 > leud() - 가로 || àirde > àirde() - inghearach_suidhich) throw new 잘못된인수예외("sgàilean cliop");
        if (eitean_VALUE.dronn_uileannag(가로, inghearach_suidhich, 폭, àirde, dath) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int dath) { dronn_uileannag(0, 0, leud(), àirde(), dath); }
    public static void 기다리기() { if (eitean_VALUE.그림대기() < 0) throw new 상태예외("eadar_ghnìomhach Innteart 필요"); }
}
