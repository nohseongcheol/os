// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Slovenský.vlastné;

/** 한국어로 deklarácia·던지기·잡기를 할 číslo 있는 výnimka. */
public class výnimka extends java.lang.Exception {
    public výnimka() { super(); }
    public výnimka(String Popis) { super(Popis); }
    public String Popis() { return getMessage(); }
}
