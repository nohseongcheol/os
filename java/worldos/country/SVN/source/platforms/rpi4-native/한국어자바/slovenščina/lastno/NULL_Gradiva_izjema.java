// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package slovenščina.lastno;

/** 한국어로 deklaracija·던지기·잡기를 할 수 있는 NULL_Gradiva_izjema. */
public class NULL_Gradiva_izjema extends java.lang.NullPointerException {
    public NULL_Gradiva_izjema() { super(); }
    public NULL_Gradiva_izjema(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
