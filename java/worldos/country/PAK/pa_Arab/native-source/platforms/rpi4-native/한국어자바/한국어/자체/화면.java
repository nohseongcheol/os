// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 کرنل_قدر RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int 너비() { int قدر = کرنل_قدر.화면너비(); if (قدر < 0) throw new 상태예외("프레임버퍼 없음"); return قدر; }
    public static int بوٹا() { int قدر = کرنل_قدر.화면높이(); if (قدر < 0) throw new 상태예외("프레임버퍼 없음"); return قدر; }
    public static void 사각형(int 가로, int 세로, int 폭, int بوٹا, int 색) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || بوٹا < 0 || 가로 > 너비() || 세로 > بوٹا() || 폭 > 너비() - 가로 || بوٹا > بوٹا() - 세로) throw new 잘못된인수예외("화면 تراشہ");
        if (کرنل_قدر.사각형(가로, 세로, 폭, بوٹا, 색) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int 색) { 사각형(0, 0, 너비(), بوٹا(), 색); }
    public static void 기다리기() { if (کرنل_قدر.그림대기() < 0) throw new 상태예외("متعامل 입력 필요"); }
}
