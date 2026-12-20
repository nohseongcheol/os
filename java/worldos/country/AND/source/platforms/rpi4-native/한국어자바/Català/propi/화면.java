// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Català.propi;
/** 화면(畫面): 부팅 때 선택한 크기의 propi nucli_VALOR RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int amplada() { int VALOR = nucli_VALOR.화면너비(); if (VALOR < 0) throw new Estat_excepció("프레임버퍼 없음"); return VALOR; }
    public static int alçària() { int VALOR = nucli_VALOR.화면높이(); if (VALOR < 0) throw new Estat_excepció("프레임버퍼 없음"); return VALOR; }
    public static void rectangle(int 가로, int Vertical_càrrec, int 폭, int alçària, int color) {
        if (가로 < 0 || Vertical_càrrec < 0 || 폭 < 0 || alçària < 0 || 가로 > amplada() || Vertical_càrrec > alçària() || 폭 > amplada() - 가로 || alçària > alçària() - Vertical_càrrec) throw new invàlid_arg_excepció("화면 clip");
        if (nucli_VALOR.rectangle(가로, Vertical_càrrec, 폭, alçària, color) < 0) throw new Estat_excepció("프레임버퍼 없음");
    }
    public static void esborrar_introducció(int color) { rectangle(0, 0, amplada(), alçària(), color); }
    public static void 기다리기() { if (nucli_VALOR.그림대기() < 0) throw new Estat_excepció("interactiu Entrada 필요"); }
}
