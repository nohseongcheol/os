// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Ikinyarwanda.자체;

/** 한국어로 선언·던지기·잡기를 할 수 있는 잘못된인수예외. */
public class 잘못된인수예외 extends java.lang.IllegalArgumentException {
    public 잘못된인수예외() { super(); }
    public 잘못된인수예외(String Isobanuramiterere) { super(Isobanuramiterere); }
    public String Isobanuramiterere() { return getMessage(); }
}
