// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
import Português.Java.Caracteres;

/** 다른 언어가 표준 출력으로 결과를 받을 número 있는 작은 Java ponto_de_entrada. */
public final class ComandosDeTexto {
    public static void main(String[] argumentos) {
        if (argumentos.length != 1) {
            System.err.println("사용법: ComandosDeTexto cadeia_VALOR");
            System.exit(2);
        }
        System.out.println(Caracteres.ponto_de_código_CONT_NÚM(argumentos[0]));
    }
}
