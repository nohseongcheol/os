// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Gaeilge.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 숫자형식예외. */
public class 숫자형식예외 extends neamhbhailí_argóint_eisceacht {
    public 숫자형식예외() { super(); }
    public 숫자형식예외(String Tuairisc) { super(Tuairisc); }
    public String Tuairisc() { return getMessage(); }
}
