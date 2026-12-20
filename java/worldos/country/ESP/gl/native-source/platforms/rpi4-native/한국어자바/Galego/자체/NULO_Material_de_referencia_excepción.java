// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Galego.자체;

/** 한국어로 declaración·던지기·잡기를 할 수 있는 NULO_Material_de_referencia_excepción. */
public class NULO_Material_de_referencia_excepción extends java.lang.NullPointerException {
    public NULO_Material_de_referencia_excepción() { super(); }
    public NULO_Material_de_referencia_excepción(String Descrición) { super(Descrición); }
    public String Descrición() { return getMessage(); }
}
