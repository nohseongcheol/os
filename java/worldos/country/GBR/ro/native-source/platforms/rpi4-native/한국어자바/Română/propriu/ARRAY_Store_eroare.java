// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Română.propriu;

/** 한국어로 declarație·던지기·잡기를 할 număr 있는 ARRAY_Store_eroare. */
public class ARRAY_Store_eroare extends java.lang.ArrayStoreException {
    public ARRAY_Store_eroare() { super(); }
    public ARRAY_Store_eroare(String Descriere) { super(Descriere); }
    public String Descriere() { return getMessage(); }
}
