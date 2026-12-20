// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Galego.자체;
/** 화면(畫面): 부팅 때 선택한 크기의 자체 kernel_VALOR RGB32 프레임버퍼. */
public final class 화면 {
    private 화면() {}
    public static int ancho() { int VALOR = kernel_VALOR.화면너비(); if (VALOR < 0) throw new Estado_excepción("프레임버퍼 없음"); return VALOR; }
    public static int altura() { int VALOR = kernel_VALOR.화면높이(); if (VALOR < 0) throw new Estado_excepción("프레임버퍼 없음"); return VALOR; }
    public static void rectángulo(int 가로, int Vertical_cargo, int 폭, int altura, int cor) {
        if (가로 < 0 || Vertical_cargo < 0 || 폭 < 0 || altura < 0 || 가로 > ancho() || Vertical_cargo > altura() || 폭 > ancho() - 가로 || altura > altura() - Vertical_cargo) throw new non_válido_argumento_excepción("화면 clip");
        if (kernel_VALOR.rectángulo(가로, Vertical_cargo, 폭, altura, cor) < 0) throw new Estado_excepción("프레임버퍼 없음");
    }
    public static void borrar_introdución(int cor) { rectángulo(0, 0, ancho(), altura(), cor); }
    public static void 기다리기() { if (kernel_VALOR.그림대기() < 0) throw new Estado_excepción("interactivo Entrada 필요"); }
}
