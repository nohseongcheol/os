// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** Экран(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class Экран {
    private Экран() {}
    public static int Кенглиги() { int Қиймат = 커널.화면너비(); if (Қиймат < 0) throw new 상태예외("프레임버퍼 없음"); return Қиймат; }
    public static int Баландлиги() { int Қиймат = 커널.화면높이(); if (Қиймат < 0) throw new 상태예외("프레임버퍼 없음"); return Қиймат; }
    public static void 사각형(int 가로, int 세로, int 폭, int Баландлиги, int Ранг) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || Баландлиги < 0 || 가로 > Кенглиги() || 세로 > Баландлиги() || 폭 > Кенглиги() - 가로 || Баландлиги > Баландлиги() - 세로) throw new 잘못된인수예외("Экран 범위");
        if (커널.사각형(가로, 세로, 폭, Баландлиги, Ранг) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int Ранг) { 사각형(0, 0, Кенглиги(), Баландлиги(), Ранг); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 입력 필요"); }
}
