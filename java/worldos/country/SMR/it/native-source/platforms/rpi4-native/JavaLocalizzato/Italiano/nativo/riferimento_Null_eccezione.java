// Copyright 2020. (노성철, nsch78@nate.com, nsch@naver.com) All right reserved
package Italiano.nativo;

/** 한국어로 dichiarazione·던지기·잡기를 할 numero 있는 riferimento_Null_eccezione. */
public class riferimento_Null_eccezione extends java.lang.NullPointerException {
    public riferimento_Null_eccezione() { super(); }
    public riferimento_Null_eccezione(String Descrizione) { super(Descrizione); }
    public String Descrizione() { return getMessage(); }
}
