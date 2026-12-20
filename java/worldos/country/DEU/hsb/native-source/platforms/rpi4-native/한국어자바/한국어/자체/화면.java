// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int šěrokosć() { int Hódnota = 커널.화면너비(); if (Hódnota < 0) throw new 상태예외("프레임버퍼 없음"); return Hódnota; }
    public static int wysokosć() { int Hódnota = 커널.화면높이(); if (Hódnota < 0) throw new 상태예외("프레임버퍼 없음"); return Hódnota; }
    public static void praworóžk(int 가로, int 세로, int 폭, int wysokosć, int barba) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || wysokosć < 0 || 가로 > šěrokosć() || 세로 > wysokosć() || 폭 > šěrokosć() - 가로 || wysokosć > wysokosć() - 세로) throw new 잘못된인수예외("화면 범위");
        if (커널.praworóžk(가로, 세로, 폭, wysokosć, barba) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void Zhašeć(int barba) { praworóžk(0, 0, šěrokosć(), wysokosć(), barba); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 Zapodaće 필요"); }
}
