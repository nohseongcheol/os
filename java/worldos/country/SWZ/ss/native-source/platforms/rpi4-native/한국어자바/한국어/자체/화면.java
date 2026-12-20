// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int Bubanti() { int Sisindvo = 커널.화면너비(); if (Sisindvo < 0) throw new 상태예외("프레임버퍼 없음"); return Sisindvo; }
    public static int Kuphakama() { int Sisindvo = 커널.화면높이(); if (Sisindvo < 0) throw new 상태예외("프레임버퍼 없음"); return Sisindvo; }
    public static void 사각형(int 가로, int 세로, int 폭, int Kuphakama, int bâla) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || Kuphakama < 0 || 가로 > Bubanti() || 세로 > Kuphakama() || 폭 > Bubanti() - 가로 || Kuphakama > Kuphakama() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.사각형(가로, 세로, 폭, Kuphakama, bâla) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int bâla) { 사각형(0, 0, Bubanti(), Kuphakama(), bâla); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 Siphakamiso 필요"); }
}
