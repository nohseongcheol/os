// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package slovenščina.lastno;

/** 한국어로 deklaracija·던지기·잡기를 할 수 있는 통신예외. */
public class 통신예외 extends V_I_izjema {
    public 통신예외() { super(); }
    public 통신예외(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
