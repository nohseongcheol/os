// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Latviešu.savs;

/** 한국어로 deklarācija·던지기·잡기를 할 numurs 있는 실행예외. */
public class 실행예외 extends java.lang.RuntimeException {
    public 실행예외() { super(); }
    public 실행예외(String Apraksts) { super(Apraksts); }
    public String Apraksts() { return getMessage(); }
}
