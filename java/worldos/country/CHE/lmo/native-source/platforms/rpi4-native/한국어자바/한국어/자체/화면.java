// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int larghezza() { int Valor = 커널.화면너비(); if (Valor < 0) throw new 상태예외("프레임버퍼 없음"); return Valor; }
    public static int altezza() { int Valor = 커널.화면높이(); if (Valor < 0) throw new 상태예외("프레임버퍼 없음"); return Valor; }
    public static void retàngol(int 가로, int 세로, int 폭, int altezza, int culur) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || altezza < 0 || 가로 > larghezza() || 세로 > altezza() || 폭 > larghezza() - 가로 || altezza > altezza() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.retàngol(가로, 세로, 폭, altezza, culur) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int culur) { retàngol(0, 0, larghezza(), altezza(), culur); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
