// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 verklaring·던지기·잡기를 할 aantal 있는 숫자형식예외. */
public class 숫자형식예외 extends ongeldig_argument_uitsondering {
    public 숫자형식예외() { super(); }
    public 숫자형식예외(String Beskrywing) { super(Beskrywing); }
    public String Beskrywing() { return getMessage(); }
}
