// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Gaeilge.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 NULL_Leabhair_thagartha_eisceacht. */
public class NULL_Leabhair_thagartha_eisceacht extends java.lang.NullPointerException {
    public NULL_Leabhair_thagartha_eisceacht() { super(); }
    public NULL_Leabhair_thagartha_eisceacht(String Tuairisc) { super(Tuairisc); }
    public String Tuairisc() { return getMessage(); }
}
