// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 deklaracija·던지기·잡기를 할 수 있는 U_I_izuzetak. */
public class U_I_izuzetak extends java.io.IOException {
    public U_I_izuzetak() { super(); }
    public U_I_izuzetak(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
