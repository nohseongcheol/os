// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 Declarazion·던지기·잡기를 할 numar 있는 가닥상태예외. */
public class 가닥상태예외 extends java.lang.IllegalThreadStateException {
    public 가닥상태예외() { super(); }
    public 가닥상태예외(String Descrizion) { super(Descrizion); }
    public String Descrizion() { return getMessage(); }
}
