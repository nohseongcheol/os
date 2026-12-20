// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package hrvatski.vlastiti;

/** 한국어로 deklaracija·던지기·잡기를 할 broj 있는 NULL_Reference_iznimka. */
public class NULL_Reference_iznimka extends java.lang.NullPointerException {
    public NULL_Reference_iznimka() { super(); }
    public NULL_Reference_iznimka(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
