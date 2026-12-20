// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Български.자체;

/** 한국어로 декларация·던지기·잡기를 할 수 있는 빈참조예외. */
public class 빈참조예외 extends java.lang.NullPointerException {
    public 빈참조예외() { super(); }
    public 빈참조예외(String Описание) { super(Описание); }
    public String Описание() { return getMessage(); }
}
