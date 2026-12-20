// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Dansk.eget;

/** 한국어로 erklæring·던지기·잡기를 할 tal 있는 MATRIX_Store_fejl. */
public class MATRIX_Store_fejl extends java.lang.ArrayStoreException {
    public MATRIX_Store_fejl() { super(); }
    public MATRIX_Store_fejl(String Beskrivelse) { super(Beskrivelse); }
    public String Beskrivelse() { return getMessage(); }
}
