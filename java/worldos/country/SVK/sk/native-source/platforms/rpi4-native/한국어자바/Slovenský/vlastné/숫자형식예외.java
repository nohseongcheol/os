// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Slovenský.vlastné;

/** 한국어로 deklarácia·던지기·잡기를 할 číslo 있는 숫자형식예외. */
public class 숫자형식예외 extends neplatné_argument_výnimka {
    public 숫자형식예외() { super(); }
    public 숫자형식예외(String Popis) { super(Popis); }
    public String Popis() { return getMessage(); }
}
