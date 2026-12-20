// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package slovenščina.lastno;

/** 한국어로 deklaracija·던지기·잡기를 할 수 있는 ARRAY_Store_napaka. */
public class ARRAY_Store_napaka extends java.lang.ArrayStoreException {
    public ARRAY_Store_napaka() { super(); }
    public ARRAY_Store_napaka(String Opis) { super(Opis); }
    public String Opis() { return getMessage(); }
}
