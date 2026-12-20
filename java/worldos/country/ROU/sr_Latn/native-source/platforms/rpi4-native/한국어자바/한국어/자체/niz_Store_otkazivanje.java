// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package 한국어.자체;

/** 한국어로 deklaracija·던지기·잡기를 할 수 있는 niz_Store_otkazivanje. */
public class niz_Store_otkazivanje extends java.lang.ArrayStoreException {
    public niz_Store_otkazivanje() { super(); }
    public niz_Store_otkazivanje(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
