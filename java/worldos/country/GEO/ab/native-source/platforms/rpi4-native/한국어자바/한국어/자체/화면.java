// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 агәаҭа RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int аҭбаара() { int Аҵакы = агәаҭа.화면너비(); if (Аҵакы < 0) throw new 상태예외("프레임버퍼 없음"); return Аҵакы; }
    public static int Аҳаракыра() { int Аҵакы = агәаҭа.화면높이(); if (Аҵакы < 0) throw new 상태예외("프레임버퍼 없음"); return Аҵакы; }
    public static void 사각형(int 가로, int 세로, int 폭, int Аҳаракыра, int аԥштәы) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || Аҳаракыра < 0 || 가로 > аҭбаара() || 세로 > Аҳаракыра() || 폭 > аҭбаара() - 가로 || Аҳаракыра > Аҳаракыра() - 세로) throw new 잘못된인수예외("화면 범위");
        if (агәаҭа.사각형(가로, 세로, 폭, Аҳаракыра, аԥштәы) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void Аныхра(int аԥштәы) { 사각형(0, 0, аҭбаара(), Аҳаракыра(), аԥштәы); }
    public static void 기다리기() { if (агәаҭа.그림대기() < 0) throw new 상태예외("대화형 Аҭагалара 필요"); }
}
