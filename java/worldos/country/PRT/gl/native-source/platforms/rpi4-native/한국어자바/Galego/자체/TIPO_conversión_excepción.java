// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Galego.자체;

/** 한국어로 declaración·던지기·잡기를 할 수 있는 TIPO_conversión_excepción. */
public class TIPO_conversión_excepción extends java.lang.ClassCastException {
    public TIPO_conversión_excepción() { super(); }
    public TIPO_conversión_excepción(String Descrición) { super(Descrición); }
    public String Descrición() { return getMessage(); }
}
