// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Português.nativo;

/** 한국어로 declaração·던지기·잡기를 할 número 있는 número_formato_falha. */
public class número_formato_falha extends inválido_argumento_exceção {
    public número_formato_falha() { super(); }
    public número_formato_falha(String descrição) { super(descrição); }
    public String descrição() { return getMessage(); }
}
