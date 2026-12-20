// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Gaeilge.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 staid_eisceacht. */
public class staid_eisceacht extends java.lang.IllegalStateException {
    public staid_eisceacht() { super(); }
    public staid_eisceacht(String Tuairisc) { super(Tuairisc); }
    public String Tuairisc() { return getMessage(); }
}
