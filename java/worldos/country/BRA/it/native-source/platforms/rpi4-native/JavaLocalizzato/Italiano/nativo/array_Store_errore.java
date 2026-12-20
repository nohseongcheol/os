// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;

/** 한국어로 dichiarazione·던지기·잡기를 할 numero 있는 array_Store_errore. */
public class array_Store_errore extends java.lang.ArrayStoreException {
    public array_Store_errore() { super(); }
    public array_Store_errore(String Descrizione) { super(Descrizione); }
    public String Descrizione() { return getMessage(); }
}
