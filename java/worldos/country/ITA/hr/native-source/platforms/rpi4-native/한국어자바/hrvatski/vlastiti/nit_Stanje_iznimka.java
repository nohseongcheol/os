// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package hrvatski.vlastiti;

/** 한국어로 deklaracija·던지기·잡기를 할 broj 있는 nit_Stanje_iznimka. */
public class nit_Stanje_iznimka extends java.lang.IllegalThreadStateException {
    public nit_Stanje_iznimka() { super(); }
    public nit_Stanje_iznimka(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
