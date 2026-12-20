// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package hrvatski.vlastiti;

/** 한국어로 deklaracija·던지기·잡기를 할 broj 있는 통신예외. */
public class 통신예외 extends U_I_iznimka {
    public 통신예외() { super(); }
    public 통신예외(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
