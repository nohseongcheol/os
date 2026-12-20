// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Gaeilge.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 ARRAY_Store_teip. */
public class ARRAY_Store_teip extends java.lang.ArrayStoreException {
    public ARRAY_Store_teip() { super(); }
    public ARRAY_Store_teip(String Tuairisc) { super(Tuairisc); }
    public String Tuairisc() { return getMessage(); }
}
