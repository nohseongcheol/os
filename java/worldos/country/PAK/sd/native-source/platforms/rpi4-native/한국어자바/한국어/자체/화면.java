// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 ڪرنل_قدر RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int ويڪر() { int قدر = ڪرنل_قدر.화면너비(); if (قدر < 0) throw new 상태예외("프레임버퍼 없음"); return قدر; }
    public static int اوچائي() { int قدر = ڪرنل_قدر.화면높이(); if (قدر < 0) throw new 상태예외("프레임버퍼 없음"); return قدر; }
    public static void 사각형(int 가로, int 세로, int 폭, int اوچائي, int رنگ) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || اوچائي < 0 || 가로 > ويڪر() || 세로 > اوچائي() || 폭 > ويڪر() - 가로 || اوچائي > اوچائي() - 세로) throw new 잘못된인수예외("화면 تراشه");
        if (ڪرنل_قدر.사각형(가로, 세로, 폭, اوچائي, رنگ) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int رنگ) { 사각형(0, 0, ويڪر(), اوچائي(), رنگ); }
    public static void 기다리기() { if (ڪرنل_قدر.그림대기() < 0) throw new 상태예외("متعامل اِن_پُٽ 필요"); }
}
