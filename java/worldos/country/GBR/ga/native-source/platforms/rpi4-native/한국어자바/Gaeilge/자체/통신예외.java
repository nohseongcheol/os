// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Gaeilge.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 통신예외. */
public class 통신예외 extends I_O_eisceacht {
    public 통신예외() { super(); }
    public 통신예외(String Tuairisc) { super(Tuairisc); }
    public String Tuairisc() { return getMessage(); }
}
