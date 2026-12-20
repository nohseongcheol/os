// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package suomi.oma;

/** 한국어로 esittely·던지기·잡기를 할 numero 있는 MATRIISI_Store_virhe. */
public class MATRIISI_Store_virhe extends java.lang.ArrayStoreException {
    public MATRIISI_Store_virhe() { super(); }
    public MATRIISI_Store_virhe(String Kuvaus) { super(Kuvaus); }
    public String Kuvaus() { return getMessage(); }
}
