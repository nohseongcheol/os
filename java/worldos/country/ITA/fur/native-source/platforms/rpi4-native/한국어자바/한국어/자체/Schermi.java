// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** Schermi(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class Schermi {
    private Schermi() {}
    public static int Largjece() { int Valôr = 커널.화면너비(); if (Valôr < 0) throw new 상태예외("프레임버퍼 없음"); return Valôr; }
    public static int altece() { int Valôr = 커널.화면높이(); if (Valôr < 0) throw new 상태예외("프레임버퍼 없음"); return Valôr; }
    public static void 사각형(int 가로, int 세로, int 폭, int altece, int colôr) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || altece < 0 || 가로 > Largjece() || 세로 > altece() || 폭 > Largjece() - 가로 || altece > altece() - 세로) throw new 잘못된인수예외("Schermi 범위");
        if (커널.사각형(가로, 세로, 폭, altece, colôr) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int colôr) { 사각형(0, 0, Largjece(), altece(), colôr); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
