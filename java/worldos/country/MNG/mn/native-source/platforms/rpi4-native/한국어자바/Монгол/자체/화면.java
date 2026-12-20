// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Монгол.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 кернел_утга RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int Өргөн() { int утга = кернел_утга.화면너비(); if (утга < 0) throw new 상태예외("프레임버퍼 없음"); return утга; }
    public static int өндөр() { int утга = кернел_утга.화면높이(); if (утга < 0) throw new 상태예외("프레임버퍼 없음"); return утга; }
    public static void тэгш_өнцөгт(int 가로, int 세로, int 폭, int өндөр, int өнгө) {
        if (가로 < 0 || 세로 < 0 || 폭 < 0 || өндөр < 0 || 가로 > Өргөн() || 세로 > өндөр() || 폭 > Өргөн() - 가로 || өндөр > өндөр() - 세로) throw new 잘못된인수예외("화면 клип");
        if (кернел_утга.тэгш_өнцөгт(가로, 세로, 폭, өндөр, өнгө) < 0) throw new 상태예외("프레임버퍼 없음");
    }
    public static void 지우기(int өнгө) { тэгш_өнцөгт(0, 0, Өргөн(), өндөр(), өнгө); }
    public static void 기다리기() { if (кернел_утга.그림대기() < 0) throw new 상태예외("харилцан_хандах Оролт 필요"); }
}
