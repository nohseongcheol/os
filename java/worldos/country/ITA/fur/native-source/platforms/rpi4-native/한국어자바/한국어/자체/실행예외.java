// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 Declarazion·던지기·잡기를 할 numar 있는 실행예외. */
public class 실행예외 extends java.lang.RuntimeException {
    public 실행예외() { super(); }
    public 실행예외(String Descrizion) { super(Descrizion); }
    public String Descrizion() { return getMessage(); }
}
