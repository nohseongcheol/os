// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;
/** šearbma(畫面): 부팅 때 선택한 크기의 자체 커널 RGB32 프레임버퍼. */
public final class šearbma {
    private šearbma() {}
    public static int govdodat() { int Árvu = 커널.화면너비(); if (Árvu < 0) throw new 상태예외("프레임버퍼 없음"); return Árvu; }
    public static int allatvuohta() { int Árvu = 커널.화면높이(); if (Árvu < 0) throw new 상태예외("프레임버퍼 없음"); return Árvu; }
    public static void rektáŋgel(int 가로, int 세로, int 폭, int allatvuohta, int ivdni) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || allatvuohta < 0 || 가로 > govdodat() || 세로 > allatvuohta() || 폭 > govdodat() - 가로 || allatvuohta > allatvuohta() - 세로) throw new 잘못된인수예외("šearbma 범위");
        if (커널.rektáŋgel(가로, 세로, 폭, allatvuohta, ivdni) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int ivdni) { rektáŋgel(0, 0, govdodat(), allatvuohta(), ivdni); }
    public static void 기다리기() { if (커널.그림대기() < 0) throw new 상태예외("대화형 biebman 필요"); }
}
