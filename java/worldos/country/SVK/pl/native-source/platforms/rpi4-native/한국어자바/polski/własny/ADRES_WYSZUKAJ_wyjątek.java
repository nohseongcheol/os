// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package polski.własny;

/** 한국어로 deklaracja·던지기·잡기를 할 identyfikator 있는 ADRES_WYSZUKAJ_wyjątek. */
public class ADRES_WYSZUKAJ_wyjątek extends We_Wy_wyjątek {
    public ADRES_WYSZUKAJ_wyjątek() { super(); }
    public ADRES_WYSZUKAJ_wyjątek(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
