// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Татарча.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 төш_VALUE RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int киңлек() { int VALUE = төш_VALUE.화면너비(); if (VALUE < 0) throw new 상태예외("프레임버퍼 없음"); return VALUE; }
    public static int Биеклек() { int VALUE = төш_VALUE.화면높이(); if (VALUE < 0) throw new 상태예외("프레임버퍼 없음"); return VALUE; }
    public static void турыпочмак(int 가로, int Вертикаль_урнаштыру, int 폭, int Биеклек, int төс) {
        if (가로 < 0 || Вертикаль_урнаштыру < 0 || 폭 < 0 || Биеклек < 0 || 가로 > киңлек() || Вертикаль_урнаштыру > Биеклек() || 폭 > киңлек() - 가로 || Биеклек > Биеклек() - Вертикаль_урнаштыру) throw new 잘못된인수예외("화면 клип");
        if (төш_VALUE.турыпочмак(가로, Вертикаль_урнаштыру, 폭, Биеклек, төс) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void Бетерү(int төс) { турыпочмак(0, 0, киңлек(), Биеклек(), төс); }
    public static void 기다리기() { if (төш_VALUE.그림대기() < 0) throw new 상태예외("интерактив 입력 필요"); }
}
