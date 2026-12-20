// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Galego.자체;

/** 한국어로 declaración·던지기·잡기를 할 수 있는 E_S_excepción. */
public class E_S_excepción extends java.io.IOException {
    public E_S_excepción() { super(); }
    public E_S_excepción(String Descrición) { super(Descrición); }
    public String Descrición() { return getMessage(); }
}
