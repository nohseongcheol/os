// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 deklarata·던지기·잡기를 할 수 있는 숫자형식예외. */
public class 숫자형식예외 extends i_pavlefshëm_argument_përjashtim {
    public 숫자형식예외() { super(); }
    public 숫자형식예외(String Përshkrimi) { super(Përshkrimi); }
    public String Përshkrimi() { return getMessage(); }
}
