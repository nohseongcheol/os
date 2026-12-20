// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int Šyrokosć() { int Gódnota = 커널.화면너비(); if (Gódnota < 0) throw new 상태예외("프레임버퍼 없음"); return Gódnota; }
    public static int Wusokosć() { int Gódnota = 커널.화면높이(); if (Gódnota < 0) throw new 상태예외("프레임버퍼 없음"); return Gódnota; }
    public static void pšawokut(int 가로, int 세로, int 폭, int Wusokosć, int barwa) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || Wusokosć < 0 || 가로 > Šyrokosć() || 세로 > Wusokosć() || 폭 > Šyrokosć() - 가로 || Wusokosć > Wusokosć() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.pšawokut(가로, 세로, 폭, Wusokosć, barwa) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void Lašowaś(int barwa) { pšawokut(0, 0, Šyrokosć(), Wusokosć(), barwa); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 Zapódaśe 필요"); }
}
