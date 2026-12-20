// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 کوورەک_نرخ RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int پانی() { int نرخ = کوورەک_نرخ.화면너비(); if (نرخ < 0) throw new 상태예외("프레임버퍼 없음"); return نرخ; }
    public static int بەرزی() { int نرخ = کوورەک_نرخ.화면높이(); if (نرخ < 0) throw new 상태예외("프레임버퍼 없음"); return نرخ; }
    public static void 사각형(int 가로, int 세로, int 폭, int بەرزی, int ڕەنگ) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || بەرزی < 0 || 가로 > پانی() || 세로 > بەرزی() || 폭 > پانی() - 가로 || بەرزی > بەرزی() - 세로) throw new 잘못된인수예외("화면 کلیپ");
        if (کوورەک_نرخ.사각형(가로, 세로, 폭, بەرزی, ڕەنگ) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int ڕەنگ) { 사각형(0, 0, پانی(), بەرزی(), ڕەنگ); }
    public static void 기다리기() { if (کوورەک_نرخ.그림대기() < 0) throw new 상태예외("دانوستانی تێخستە 필요"); }
}
