// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package polski.własny;

/** 한국어로 deklaracja·던지기·잡기를 할 identyfikator 있는 We_Wy_wyjątek. */
public class We_Wy_wyjątek extends java.io.IOException {
    public We_Wy_wyjątek() { super(); }
    public We_Wy_wyjątek(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
