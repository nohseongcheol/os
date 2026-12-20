// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package polski.własny;

/** 한국어로 deklaracja·던지기·잡기를 할 identyfikator 있는 wyjątek. */
public class wyjątek extends java.lang.Exception {
    public wyjątek() { super(); }
    public wyjątek(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
