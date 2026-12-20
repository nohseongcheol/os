// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Eesti.oma;

/** 한국어로 deklaratsioon·던지기·잡기를 할 number 있는 NULL_viide_erand. */
public class NULL_viide_erand extends java.lang.NullPointerException {
    public NULL_viide_erand() { super(); }
    public NULL_viide_erand(String Kirjeldus) { super(Kirjeldus); }
    public String Kirjeldus() { return getMessage(); }
}
