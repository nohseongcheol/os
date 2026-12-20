// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Português.nativo;
/** tela(畫面): arranque_da_máquina 때 선택한 크기의 nativo kernel_VALOR RGB32 프레임버퍼. */
public final class tela {
    private tela() {}
    public static int valorDaLargura() { int VALOR = kernel_VALOR.larguraDaTela(); if (VALOR < 0) throw new Estado_exceção("프레임버퍼 없음"); return VALOR; }
    public static int altura_VALOR() { int VALOR = kernel_VALOR.tela_altura(); if (VALOR < 0) throw new Estado_exceção("프레임버퍼 없음"); return VALOR; }
    public static void retângulo(int posiçãoHorizontal, int Vertical_cargo, int extensãoEmLargura, int altura_VALOR, int valorDaCor) {
        if (posiçãoHorizontal < 0 || Vertical_cargo < 0 || extensãoEmLargura < 0 || altura_VALOR < 0 || posiçãoHorizontal > valorDaLargura() || Vertical_cargo > altura_VALOR() || extensãoEmLargura > valorDaLargura() - posiçãoHorizontal || altura_VALOR > altura_VALOR() - Vertical_cargo) throw new inválido_argumento_exceção("tela recortar");
        if (kernel_VALOR.retângulo(posiçãoHorizontal, Vertical_cargo, extensãoEmLargura, altura_VALOR, valorDaCor) < 0) throw new Estado_exceção("프레임버퍼 없음");
    }
    public static void apagar_entrada(int valorDaCor) { retângulo(0, 0, valorDaLargura(), altura_VALOR(), valorDaCor); }
    public static void aguardarConclusão() { if (kernel_VALOR.aguardarPelaImagem() < 0) throw new Estado_exceção("interativo entrada_VALOR valorNecessário"); }
}
