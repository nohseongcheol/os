// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 Deklaro·던지기·잡기를 할 nombro 있는 산술예외. */
public class 산술예외 extends java.lang.ArithmeticException {
    public 산술예외() { super(); }
    public 산술예외(String Priskribo) { super(Priskribo); }
    public String Priskribo() { return getMessage(); }
}
