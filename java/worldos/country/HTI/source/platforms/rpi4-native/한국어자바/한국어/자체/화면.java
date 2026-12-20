// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int lajè() { int Valè = 커널.화면너비(); if (Valè < 0) throw new 상태예외("프레임버퍼 없음"); return Valè; }
    public static int wotè() { int Valè = 커널.화면높이(); if (Valè < 0) throw new 상태예외("프레임버퍼 없음"); return Valè; }
    public static void rektang(int 가로, int 세로, int 폭, int wotè, int koulè) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || wotè < 0 || 가로 > lajè() || 세로 > wotè() || 폭 > lajè() - 가로 || wotè > wotè() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.rektang(가로, 세로, 폭, wotè, koulè) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int koulè) { rektang(0, 0, lajè(), wotè(), koulè); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
