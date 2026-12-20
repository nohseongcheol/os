// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Português.nativo;

/** 한국어로 declaração·던지기·잡기를 할 número 있는 aguarde_TEMPOLIMITE_exceção. */
public class aguarde_TEMPOLIMITE_exceção extends E_S_exceção {
    public aguarde_TEMPOLIMITE_exceção() { super(); }
    public aguarde_TEMPOLIMITE_exceção(String descrição) { super(descrição); }
    public String descrição() { return getMessage(); }
}
