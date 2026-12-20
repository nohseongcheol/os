// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Latviešu.savs;

/** 한국어로 deklarācija·던지기·잡기를 할 numurs 있는 ARRAY_Store_kļūme. */
public class ARRAY_Store_kļūme extends java.lang.ArrayStoreException {
    public ARRAY_Store_kļūme() { super(); }
    public ARRAY_Store_kļūme(String Apraksts) { super(Apraksts); }
    public String Apraksts() { return getMessage(); }
}
