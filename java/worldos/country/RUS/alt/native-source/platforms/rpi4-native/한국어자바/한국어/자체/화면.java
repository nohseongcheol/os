// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int ээн() { int Учуры = 커널.화면너비(); if (Учуры < 0) throw new 상태예외("프레임버퍼 없음"); return Учуры; }
    public static int бийик() { int Учуры = 커널.화면높이(); if (Учуры < 0) throw new 상태예외("프레임버퍼 없음"); return Учуры; }
    public static void тӱс_толукту_булуҥ(int 가로, int 세로, int 폭, int бийик, int ӧҥ) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || бийик < 0 || 가로 > ээн() || 세로 > бийик() || 폭 > ээн() - 가로 || бийик > бийик() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.тӱс_толукту_булуҥ(가로, 세로, 폭, бийик, ӧҥ) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void Јоголтор(int ӧҥ) { тӱс_толукту_булуҥ(0, 0, ээн(), бийик(), ӧҥ); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
