// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Gaeilge.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 snáithe_staid_eisceacht. */
public class snáithe_staid_eisceacht extends java.lang.IllegalThreadStateException {
    public snáithe_staid_eisceacht() { super(); }
    public snáithe_staid_eisceacht(String Tuairisc) { super(Tuairisc); }
    public String Tuairisc() { return getMessage(); }
}
