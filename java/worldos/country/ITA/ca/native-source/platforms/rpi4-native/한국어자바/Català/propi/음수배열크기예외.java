// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Català.propi;

/** 한국어로 declaració·던지기·잡기를 할 수 있는 음수배열크기예외. */
public class 음수배열크기예외 extends java.lang.NegativeArraySizeException {
    public 음수배열크기예외() { super(); }
    public 음수배열크기예외(String Descripció) { super(Descripció); }
    public String Descripció() { return getMessage(); }
}
