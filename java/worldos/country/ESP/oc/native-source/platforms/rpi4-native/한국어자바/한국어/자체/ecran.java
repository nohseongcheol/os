// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** ecran(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class ecran {
    private ecran() {}
    public static int Largor() { int Valor = 커널.화면너비(); if (Valor < 0) throw new 상태예외("프레임버퍼 없음"); return Valor; }
    public static int auçada() { int Valor = 커널.화면높이(); if (Valor < 0) throw new 상태예외("프레임버퍼 없음"); return Valor; }
    public static void rectangle(int 가로, int 세로, int 폭, int auçada, int color) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || auçada < 0 || 가로 > Largor() || 세로 > auçada() || 폭 > Largor() - 가로 || auçada > auçada() - 세로) throw new 잘못된인수예외("ecran 범위");
        if (커널.rectangle(가로, 세로, 폭, auçada, color) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int color) { rectangle(0, 0, Largor(), auçada(), color); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 Entrada 필요"); }
}
