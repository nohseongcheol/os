// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Português.nativo;
/** nativo JVM이 연결하는 고정 ABI. JNI 또는 임의의 native método_VALOR 로더가 아니다. */
public final class kernel_VALOR {
    private kernel_VALOR() {}
    public static native int milissegundos();
    public static native int aguardarPelaImagem();
    public static native int larguraDoEcrã();
    public static native int tela_altura();
    public static native int retângulo(int posiçãoHorizontal, int Vertical_cargo, int extensãoEmLargura, int altura_VALOR, int valorDaCor);
}
