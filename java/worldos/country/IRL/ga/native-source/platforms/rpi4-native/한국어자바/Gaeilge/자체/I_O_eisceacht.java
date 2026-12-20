// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Gaeilge.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 I_O_eisceacht. */
public class I_O_eisceacht extends java.io.IOException {
    public I_O_eisceacht() { super(); }
    public I_O_eisceacht(String Tuairisc) { super(Tuairisc); }
    public String Tuairisc() { return getMessage(); }
}
