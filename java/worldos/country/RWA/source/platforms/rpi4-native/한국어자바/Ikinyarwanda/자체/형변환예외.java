// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ikinyarwanda.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 형변환예외. */
public class 형변환예외 extends java.lang.ClassCastException {
    public 형변환예외() { super(); }
    public 형변환예외(String Isobanuramiterere) { super(Isobanuramiterere); }
    public String Isobanuramiterere() { return getMessage(); }
}
