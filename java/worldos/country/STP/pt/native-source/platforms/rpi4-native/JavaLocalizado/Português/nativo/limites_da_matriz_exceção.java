// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Português.nativo;

/** 한국어로 declaração·던지기·잡기를 할 número 있는 limites_da_matriz_exceção. */
public class limites_da_matriz_exceção extends ExceçãoDeLimites {
    public limites_da_matriz_exceção() { super(); }
    public limites_da_matriz_exceção(String descrição) { super(descrição); }
    public String descrição() { return getMessage(); }
}
