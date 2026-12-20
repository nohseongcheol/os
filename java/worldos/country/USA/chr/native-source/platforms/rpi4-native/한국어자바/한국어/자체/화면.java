// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 kernel_ᏧᎬᏩᎶᏗᏯ RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int 너비() { int ᏧᎬᏩᎶᏗᏯ = kernel_ᏧᎬᏩᎶᏗᏯ.화면너비(); if (ᏧᎬᏩᎶᏗᏯ < 0) throw new 상태예외("프레임버퍼 없음"); return ᏧᎬᏩᎶᏗᏯ; }
    public static int ᎢᎦᏘ() { int ᏧᎬᏩᎶᏗᏯ = kernel_ᏧᎬᏩᎶᏗᏯ.화면높이(); if (ᏧᎬᏩᎶᏗᏯ < 0) throw new 상태예외("프레임버퍼 없음"); return ᏧᎬᏩᎶᏗᏯ; }
    public static void 사각형(int 가로, int 세로, int 폭, int ᎢᎦᏘ, int ᎠᏑᏫᏍᏗ) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || ᎢᎦᏘ < 0 || 가로 > 너비() || 세로 > ᎢᎦᏘ() || 폭 > 너비() - 가로 || ᎢᎦᏘ > ᎢᎦᏘ() - 세로) throw new 잘못된인수예외("화면 ᎠᎬᎭᎸᏓ_ᏗᏓᏴᎳᏛᏙᏗ");
        if (kernel_ᏧᎬᏩᎶᏗᏯ.사각형(가로, 세로, 폭, ᎢᎦᏘ, ᎠᏑᏫᏍᏗ) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int ᎠᏑᏫᏍᏗ) { 사각형(0, 0, 너비(), ᎢᎦᏘ(), ᎠᏑᏫᏍᏗ); }
    public static void 기다리기() { if (kernel_ᏧᎬᏩᎶᏗᏯ.그림대기() < 0) throw new 상태예외("ᏗᎵᎪᎲᏍᎩ 입력 필요"); }
}
