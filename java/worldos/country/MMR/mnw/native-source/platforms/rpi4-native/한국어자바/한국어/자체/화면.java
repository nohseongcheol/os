// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int အနာံ() { int င္ၚုဟ်မး = 커널.화면너비(); if (င္ၚုဟ်မး < 0) throw new 상태예외("프레임버퍼 없음"); return င္ၚုဟ်မး; }
    public static int 높이() { int င္ၚုဟ်မး = 커널.화면높이(); if (င္ၚုဟ်မး < 0) throw new 상태예외("프레임버퍼 없음"); return င္ၚုဟ်မး; }
    public static void 사각형(int 가로, int 세로, int 폭, int 높이, int အရံၚ်) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || 높이 < 0 || 가로 > အနာံ() || 세로 > 높이() || 폭 > အနာံ() - 가로 || 높이 > 높이() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.사각형(가로, 세로, 폭, 높이, အရံၚ်) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void ဇိုတ်(int အရံၚ်) { 사각형(0, 0, အနာံ(), 높이(), အရံၚ်); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
