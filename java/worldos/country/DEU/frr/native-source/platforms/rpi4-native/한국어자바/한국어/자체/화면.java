// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int breetje() { int Käänang_of_dateinööm = 커널.화면너비(); if (Käänang_of_dateinööm < 0) throw new 상태예외("프레임버퍼 없음"); return Käänang_of_dateinööm; }
    public static int hööchde() { int Käänang_of_dateinööm = 커널.화면높이(); if (Käänang_of_dateinööm < 0) throw new 상태예외("프레임버퍼 없음"); return Käänang_of_dateinööm; }
    public static void Rochthuk(int 가로, int 세로, int 폭, int hööchde, int 색) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || hööchde < 0 || 가로 > breetje() || 세로 > hööchde() || 폭 > breetje() - 가로 || hööchde > hööchde() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.Rochthuk(가로, 세로, 폭, hööchde, 색) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int 색) { Rochthuk(0, 0, breetje(), hööchde(), 색); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
