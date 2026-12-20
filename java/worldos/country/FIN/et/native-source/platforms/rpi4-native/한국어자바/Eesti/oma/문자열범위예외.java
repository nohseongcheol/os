// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Eesti.oma;

/** 한국어로 deklaratsioon·던지기·잡기를 할 number 있는 문자열범위예외. */
public class 문자열범위예외 extends 범위예외 {
    public 문자열범위예외() { super(); }
    public 문자열범위예외(String Kirjeldus) { super(Kirjeldus); }
    public String Kirjeldus() { return getMessage(); }
}
