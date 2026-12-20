// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Eesti.oma;

/** 한국어로 deklaratsioon·던지기·잡기를 할 number 있는 음수배열크기예외. */
public class 음수배열크기예외 extends java.lang.NegativeArraySizeException {
    public 음수배열크기예외() { super(); }
    public 음수배열크기예외(String Kirjeldus) { super(Kirjeldus); }
    public String Kirjeldus() { return getMessage(); }
}
