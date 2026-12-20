// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** ekrano(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class ekrano {
    private ekrano() {}
    public static int larĝeco() { int Valoro = 커널.화면너비(); if (Valoro < 0) throw new 상태예외("프레임버퍼 없음"); return Valoro; }
    public static int alteco() { int Valoro = 커널.화면높이(); if (Valoro < 0) throw new 상태예외("프레임버퍼 없음"); return Valoro; }
    public static void ortangulo(int 가로, int 세로, int 폭, int alteco, int koloro) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || alteco < 0 || 가로 > larĝeco() || 세로 > alteco() || 폭 > larĝeco() - 가로 || alteco > alteco() - 세로) throw new 잘못된인수예외("ekrano 범위");
        if (커널.ortangulo(가로, 세로, 폭, alteco, koloro) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void Forigi(int koloro) { ortangulo(0, 0, larĝeco(), alteco(), koloro); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 Enigo 필요"); }
}
