// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 deklarata·던지기·잡기를 할 수 있는 i_pavlefshëm_argument_përjashtim. */
public class i_pavlefshëm_argument_përjashtim extends java.lang.IllegalArgumentException {
    public i_pavlefshëm_argument_përjashtim() { super(); }
    public i_pavlefshëm_argument_përjashtim(String Përshkrimi) { super(Përshkrimi); }
    public String Përshkrimi() { return getMessage(); }
}
