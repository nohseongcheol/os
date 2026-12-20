// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Eesti.oma;

/** 한국어로 deklaratsioon·던지기·잡기를 할 number 있는 I_O_erand. */
public class I_O_erand extends java.io.IOException {
    public I_O_erand() { super(); }
    public I_O_erand(String Kirjeldus) { super(Kirjeldus); }
    public String Kirjeldus() { return getMessage(); }
}
